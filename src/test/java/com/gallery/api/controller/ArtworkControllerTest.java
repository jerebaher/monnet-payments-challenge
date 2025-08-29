package com.gallery.api.controller;

import com.gallery.api.artwork.api.ArtworkController;
import com.gallery.api.artwork.model.ArtworkDTO;
import com.gallery.api.artwork.service.ArtworkService;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ArtworkController.class)
class ArtworkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ArtworkService artworkService;

    @Autowired
    private ObjectMapper objectMapper;

    private ArtworkDTO testArtworkDTO;

    @BeforeEach
    void setUp() {
        testArtworkDTO = new ArtworkDTO();
        testArtworkDTO.setId(1L);
        testArtworkDTO.setTitle("Guernica");
        testArtworkDTO.setDescription("Famous anti-war painting");
        testArtworkDTO.setMedium("Oil on canvas");
        testArtworkDTO.setImageUrl("http://example.com/guernica.jpg");
        testArtworkDTO.setPrice(new BigDecimal("1000000.00"));
        testArtworkDTO.setDimensions("349.3 × 776.6 cm");
        testArtworkDTO.setCategory("Cubism");
        testArtworkDTO.setYearCreated(1937);
        testArtworkDTO.setIsAvailable(true);
        testArtworkDTO.setArtistId(1L);
        testArtworkDTO.setArtistName("Pablo Picasso");
        testArtworkDTO.setCreatedAt(LocalDateTime.now());
        testArtworkDTO.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void getAllArtworks_ShouldReturnAllArtworks() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getAllArtworks()).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Guernica"))
                .andExpect(jsonPath("$[0].artistName").value("Pablo Picasso"));

        verify(artworkService, times(1)).getAllArtworks();
    }

    @Test
    void getArtworkById_WithValidId_ShouldReturnArtwork() throws Exception {
        when(artworkService.getArtworkById(1L)).thenReturn(testArtworkDTO);

        mockMvc.perform(get("/api/artworks/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Guernica"))
                .andExpect(jsonPath("$.price").value(1000000.00));

        verify(artworkService, times(1)).getArtworkById(1L);
    }

    @Test
    void getArtworkById_WithInvalidId_ShouldReturn404() throws Exception {
        when(artworkService.getArtworkById(anyLong()))
                .thenThrow(new ResourceNotFoundException("Artwork not found with id: 999"));

        mockMvc.perform(get("/api/artworks/999"))
                .andExpect(status().isNotFound());

        verify(artworkService, times(1)).getArtworkById(999L);
    }

    @Test
    void createArtwork_WithValidData_ShouldReturnCreatedArtwork() throws Exception {
        ArtworkDTO newArtwork = new ArtworkDTO();
        newArtwork.setTitle("The Starry Night");
        newArtwork.setDescription("Famous post-impressionist painting");
        newArtwork.setMedium("Oil on canvas");
        newArtwork.setPrice(new BigDecimal("500000.00"));
        newArtwork.setCategory("Post-Impressionism");
        newArtwork.setYearCreated(1889);
        newArtwork.setArtistId(2L);

        ArtworkDTO createdArtwork = new ArtworkDTO();
        createdArtwork.setId(2L);
        createdArtwork.setTitle(newArtwork.getTitle());
        createdArtwork.setDescription(newArtwork.getDescription());
        createdArtwork.setMedium(newArtwork.getMedium());
        createdArtwork.setPrice(newArtwork.getPrice());
        createdArtwork.setCategory(newArtwork.getCategory());
        createdArtwork.setYearCreated(newArtwork.getYearCreated());
        createdArtwork.setArtistId(newArtwork.getArtistId());

        when(artworkService.createArtwork(any(ArtworkDTO.class))).thenReturn(createdArtwork);

        mockMvc.perform(post("/api/artworks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newArtwork)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.title").value("The Starry Night"))
                .andExpect(jsonPath("$.price").value(500000.00));

        verify(artworkService, times(1)).createArtwork(any(ArtworkDTO.class));
    }

    @Test
    void createArtwork_WithInvalidData_ShouldReturn400() throws Exception {
        ArtworkDTO invalidArtwork = new ArtworkDTO();
        // Missing required title and medium fields

        mockMvc.perform(post("/api/artworks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidArtwork)))
                .andExpect(status().isBadRequest());

        verify(artworkService, never()).createArtwork(any(ArtworkDTO.class));
    }

    @Test
    void updateArtwork_WithValidData_ShouldReturnUpdatedArtwork() throws Exception {
        ArtworkDTO updateData = new ArtworkDTO();
        updateData.setTitle("Guernica (Updated)");
        updateData.setDescription("Updated description");
        updateData.setMedium("Oil on canvas");
        updateData.setPrice(new BigDecimal("1200000.00"));
        updateData.setArtistId(1L);

        ArtworkDTO updatedArtwork = new ArtworkDTO();
        updatedArtwork.setId(1L);
        updatedArtwork.setTitle(updateData.getTitle());
        updatedArtwork.setDescription(updateData.getDescription());
        updatedArtwork.setMedium(updateData.getMedium());
        updatedArtwork.setPrice(updateData.getPrice());
        updatedArtwork.setArtistId(updateData.getArtistId());

        when(artworkService.updateArtwork(eq(1L), any(ArtworkDTO.class))).thenReturn(updatedArtwork);

        mockMvc.perform(put("/api/artworks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateData)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Guernica (Updated)"))
                .andExpect(jsonPath("$.price").value(1200000.00));

        verify(artworkService, times(1)).updateArtwork(eq(1L), any(ArtworkDTO.class));
    }

    @Test
    void updateArtwork_WithInvalidId_ShouldReturn404() throws Exception {
        when(artworkService.updateArtwork(anyLong(), any(ArtworkDTO.class)))
                .thenThrow(new ResourceNotFoundException("Artwork not found with id: 999"));

        mockMvc.perform(put("/api/artworks/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testArtworkDTO)))
                .andExpect(status().isNotFound());

        verify(artworkService, times(1)).updateArtwork(eq(999L), any(ArtworkDTO.class));
    }

    @Test
    void deleteArtwork_WithValidId_ShouldReturn204() throws Exception {
        doNothing().when(artworkService).deleteArtwork(1L);

        mockMvc.perform(delete("/api/artworks/1"))
                .andExpect(status().isNoContent());

        verify(artworkService, times(1)).deleteArtwork(1L);
    }

    @Test
    void deleteArtwork_WithInvalidId_ShouldReturn404() throws Exception {
        doThrow(new ResourceNotFoundException("Artwork not found with id: 999"))
                .when(artworkService).deleteArtwork(999L);

        mockMvc.perform(delete("/api/artworks/999"))
                .andExpect(status().isNotFound());

        verify(artworkService, times(1)).deleteArtwork(999L);
    }

    @Test
    void getArtworksByArtistId_ShouldReturnArtworksByArtist() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getArtworksByArtistId(1L)).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/artist/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].artistId").value(1));

        verify(artworkService, times(1)).getArtworksByArtistId(1L);
    }

    @Test
    void searchArtworks_ShouldReturnMatchingArtworks() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.searchArtworksByKeyword("painting")).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/search")
                        .param("keyword", "painting"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].title").value("Guernica"));

        verify(artworkService, times(1)).searchArtworksByKeyword("painting");
    }

    @Test
    void searchArtworksByTitle_ShouldReturnMatchingArtworks() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.searchArtworksByTitle("Guernica")).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/search/title")
                        .param("title", "Guernica"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].title").value("Guernica"));

        verify(artworkService, times(1)).searchArtworksByTitle("Guernica");
    }

    @Test
    void getArtworksByCategory_ShouldReturnArtworksByCategory() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getArtworksByCategory("Cubism")).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/category/Cubism"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].category").value("Cubism"));

        verify(artworkService, times(1)).getArtworksByCategory("Cubism");
    }

    @Test
    void getArtworksByMedium_ShouldReturnArtworksByMedium() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getArtworksByMedium("Oil on canvas")).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/medium/Oil on canvas"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].medium").value("Oil on canvas"));

        verify(artworkService, times(1)).getArtworksByMedium("Oil on canvas");
    }

    @Test
    void getAvailableArtworks_ShouldReturnOnlyAvailableArtworks() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getAvailableArtworks()).thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/available"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].isAvailable").value(true));

        verify(artworkService, times(1)).getAvailableArtworks();
    }

    @Test
    void getArtworksByPriceRange_ShouldReturnArtworksInRange() throws Exception {
        List<ArtworkDTO> artworks = Arrays.asList(testArtworkDTO);
        when(artworkService.getArtworksByPriceRange(any(BigDecimal.class), any(BigDecimal.class)))
                .thenReturn(artworks);

        mockMvc.perform(get("/api/artworks/price-range")
                        .param("minPrice", "500000.00")
                        .param("maxPrice", "2000000.00"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].price").value(1000000.00));

        verify(artworkService, times(1)).getArtworksByPriceRange(
                new BigDecimal("500000.00"), new BigDecimal("2000000.00"));
    }

    @Test
    void getAllCategories_ShouldReturnAllCategories() throws Exception {
        List<String> categories = Arrays.asList("Cubism", "Impressionism", "Abstract");
        when(artworkService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/api/artworks/categories"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0]").value("Cubism"))
                .andExpect(jsonPath("$[1]").value("Impressionism"))
                .andExpect(jsonPath("$[2]").value("Abstract"));

        verify(artworkService, times(1)).getAllCategories();
    }

    @Test
    void getAllMediums_ShouldReturnAllMediums() throws Exception {
        List<String> mediums = Arrays.asList("Oil on canvas", "Watercolor", "Sculpture");
        when(artworkService.getAllMediums()).thenReturn(mediums);

        mockMvc.perform(get("/api/artworks/mediums"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0]").value("Oil on canvas"))
                .andExpect(jsonPath("$[1]").value("Watercolor"))
                .andExpect(jsonPath("$[2]").value("Sculpture"));

        verify(artworkService, times(1)).getAllMediums();
    }
}