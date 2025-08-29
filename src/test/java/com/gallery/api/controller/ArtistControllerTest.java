package com.gallery.api.controller;

import com.gallery.api.artist.api.ArtistController;
import com.gallery.api.artist.model.ArtistDTO;
import com.gallery.api.artist.service.ArtistService;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ArtistController.class)
class ArtistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ArtistService artistService;

    @Autowired
    private ObjectMapper objectMapper;

    private ArtistDTO testArtistDTO;

    @BeforeEach
    void setUp() {
        testArtistDTO = new ArtistDTO();
        testArtistDTO.setId(1L);
        testArtistDTO.setName("Pablo Picasso");
        testArtistDTO.setEmail("pablo@example.com");
        testArtistDTO.setBiography("Spanish painter and sculptor");
        testArtistDTO.setBirthDate(LocalDate.of(1881, 10, 25));
        testArtistDTO.setNationality("Spanish");
    }

    @Test
    void getAllArtists_ShouldReturnAllArtists() throws Exception {
        List<ArtistDTO> artists = Arrays.asList(testArtistDTO);
        when(artistService.getAllArtists()).thenReturn(artists);

        mockMvc.perform(get("/api/artists"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Pablo Picasso"))
                .andExpect(jsonPath("$[0].email").value("pablo@example.com"));

        verify(artistService, times(1)).getAllArtists();
    }

    @Test
    void getArtistById_WithValidId_ShouldReturnArtist() throws Exception {
        when(artistService.getArtistById(1L)).thenReturn(testArtistDTO);

        mockMvc.perform(get("/api/artists/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Pablo Picasso"))
                .andExpect(jsonPath("$.email").value("pablo@example.com"));

        verify(artistService, times(1)).getArtistById(1L);
    }

    @Test
    void getArtistById_WithInvalidId_ShouldReturn404() throws Exception {
        when(artistService.getArtistById(anyLong()))
                .thenThrow(new ResourceNotFoundException("Artist not found with id: 999"));

        mockMvc.perform(get("/api/artists/999"))
                .andExpect(status().isNotFound());

        verify(artistService, times(1)).getArtistById(999L);
    }

    @Test
    void createArtist_WithValidData_ShouldReturnCreatedArtist() throws Exception {
        ArtistDTO newArtist = new ArtistDTO();
        newArtist.setName("Vincent van Gogh");
        newArtist.setEmail("vincent@example.com");
        newArtist.setBiography("Dutch post-impressionist painter");
        newArtist.setBirthDate(LocalDate.of(1853, 3, 30));
        newArtist.setNationality("Dutch");

        ArtistDTO createdArtist = new ArtistDTO();
        createdArtist.setId(2L);
        createdArtist.setName(newArtist.getName());
        createdArtist.setEmail(newArtist.getEmail());
        createdArtist.setBiography(newArtist.getBiography());
        createdArtist.setBirthDate(newArtist.getBirthDate());
        createdArtist.setNationality(newArtist.getNationality());

        when(artistService.createArtist(any(ArtistDTO.class))).thenReturn(createdArtist);

        mockMvc.perform(post("/api/artists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newArtist)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Vincent van Gogh"))
                .andExpect(jsonPath("$.email").value("vincent@example.com"));

        verify(artistService, times(1)).createArtist(any(ArtistDTO.class));
    }

    @Test
    void createArtist_WithInvalidData_ShouldReturn400() throws Exception {
        ArtistDTO invalidArtist = new ArtistDTO();
        // Missing required name field

        mockMvc.perform(post("/api/artists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidArtist)))
                .andExpect(status().isBadRequest());

        verify(artistService, never()).createArtist(any(ArtistDTO.class));
    }

    @Test
    void updateArtist_WithValidData_ShouldReturnUpdatedArtist() throws Exception {
        ArtistDTO updateData = new ArtistDTO();
        updateData.setName("Pablo Ruiz Picasso");
        updateData.setEmail("pablo.updated@example.com");
        updateData.setBiography("Updated biography");
        updateData.setBirthDate(LocalDate.of(1881, 10, 25));
        updateData.setNationality("Spanish");

        ArtistDTO updatedArtist = new ArtistDTO();
        updatedArtist.setId(1L);
        updatedArtist.setName(updateData.getName());
        updatedArtist.setEmail(updateData.getEmail());
        updatedArtist.setBiography(updateData.getBiography());
        updatedArtist.setBirthDate(updateData.getBirthDate());
        updatedArtist.setNationality(updateData.getNationality());

        when(artistService.updateArtist(eq(1L), any(ArtistDTO.class))).thenReturn(updatedArtist);

        mockMvc.perform(put("/api/artists/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateData)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Pablo Ruiz Picasso"))
                .andExpect(jsonPath("$.email").value("pablo.updated@example.com"));

        verify(artistService, times(1)).updateArtist(eq(1L), any(ArtistDTO.class));
    }

    @Test
    void updateArtist_WithInvalidId_ShouldReturn404() throws Exception {
        when(artistService.updateArtist(anyLong(), any(ArtistDTO.class)))
                .thenThrow(new ResourceNotFoundException("Artist not found with id: 999"));

        mockMvc.perform(put("/api/artists/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testArtistDTO)))
                .andExpect(status().isNotFound());

        verify(artistService, times(1)).updateArtist(eq(999L), any(ArtistDTO.class));
    }

    @Test
    void deleteArtist_WithValidId_ShouldReturn204() throws Exception {
        doNothing().when(artistService).deleteArtist(1L);

        mockMvc.perform(delete("/api/artists/1"))
                .andExpect(status().isNoContent());

        verify(artistService, times(1)).deleteArtist(1L);
    }

    @Test
    void deleteArtist_WithInvalidId_ShouldReturn404() throws Exception {
        doThrow(new ResourceNotFoundException("Artist not found with id: 999"))
                .when(artistService).deleteArtist(999L);

        mockMvc.perform(delete("/api/artists/999"))
                .andExpect(status().isNotFound());

        verify(artistService, times(1)).deleteArtist(999L);
    }

    @Test
    void searchArtists_ShouldReturnMatchingArtists() throws Exception {
        List<ArtistDTO> artists = Arrays.asList(testArtistDTO);
        when(artistService.searchArtistsByKeyword("painter")).thenReturn(artists);

        mockMvc.perform(get("/api/artists/search")
                        .param("keyword", "painter"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Pablo Picasso"));

        verify(artistService, times(1)).searchArtistsByKeyword("painter");
    }

    @Test
    void searchArtistsByName_ShouldReturnMatchingArtists() throws Exception {
        List<ArtistDTO> artists = Arrays.asList(testArtistDTO);
        when(artistService.searchArtistsByName("Pablo")).thenReturn(artists);

        mockMvc.perform(get("/api/artists/search/name")
                        .param("name", "Pablo"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Pablo Picasso"));

        verify(artistService, times(1)).searchArtistsByName("Pablo");
    }

    @Test
    void getArtistsByNationality_ShouldReturnArtistsByNationality() throws Exception {
        List<ArtistDTO> artists = Arrays.asList(testArtistDTO);
        when(artistService.getArtistsByNationality("Spanish")).thenReturn(artists);

        mockMvc.perform(get("/api/artists/nationality/Spanish"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nationality").value("Spanish"));

        verify(artistService, times(1)).getArtistsByNationality("Spanish");
    }
}