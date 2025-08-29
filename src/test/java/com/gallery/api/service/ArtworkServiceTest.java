package com.gallery.api.service;

import com.gallery.api.artist.entity.Artist;
import com.gallery.api.artist.repository.ArtistRepository;
import com.gallery.api.artwork.model.ArtworkDTO;
import com.gallery.api.artwork.service.ArtworkService;
import com.gallery.api.artwork.entity.Artwork;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.gallery.api.artwork.repository.ArtworkRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArtworkServiceTest {

    @Mock
    private ArtworkRepository artworkRepository;

    @Mock
    private ArtistRepository artistRepository;

    @InjectMocks
    private ArtworkService artworkService;

    private Artist testArtist;
    private Artwork testArtwork;
    private ArtworkDTO testArtworkDTO;

    @BeforeEach
    void setUp() {
        testArtist = new Artist();
        testArtist.setId(1L);
        testArtist.setName("Pablo Picasso");
        testArtist.setEmail("pablo@example.com");
        testArtist.setBiography("Spanish painter and sculptor");
        testArtist.setBirthDate(LocalDate.of(1881, 10, 25));
        testArtist.setNationality("Spanish");

        testArtwork = new Artwork();
        testArtwork.setId(1L);
        testArtwork.setTitle("Guernica");
        testArtwork.setDescription("Famous anti-war painting");
        testArtwork.setMedium("Oil on canvas");
        testArtwork.setImageUrl("http://example.com/guernica.jpg");
        testArtwork.setPrice(new BigDecimal("1000000.00"));
        testArtwork.setDimensions("349.3 × 776.6 cm");
        testArtwork.setCategory("Cubism");
        testArtwork.setYearCreated(1937);
        testArtwork.setIsAvailable(true);
        testArtwork.setArtist(testArtist);
        testArtwork.setCreatedAt(LocalDateTime.now());
        testArtwork.setUpdatedAt(LocalDateTime.now());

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
    }

    @Test
    void getAllArtworks_ShouldReturnAllArtworks() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findAll()).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getAllArtworks();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getTitle(), result.get(0).getTitle());
        assertEquals(testArtwork.getPrice(), result.get(0).getPrice());
        verify(artworkRepository, times(1)).findAll();
    }

    @Test
    void getArtworkById_WithValidId_ShouldReturnArtwork() {
        when(artworkRepository.findById(1L)).thenReturn(Optional.of(testArtwork));

        ArtworkDTO result = artworkService.getArtworkById(1L);

        assertNotNull(result);
        assertEquals(testArtwork.getId(), result.getId());
        assertEquals(testArtwork.getTitle(), result.getTitle());
        assertEquals(testArtwork.getArtist().getId(), result.getArtistId());
        verify(artworkRepository, times(1)).findById(1L);
    }

    @Test
    void getArtworkById_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artworkRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            artworkService.getArtworkById(999L);
        });

        verify(artworkRepository, times(1)).findById(999L);
    }

    @Test
    void createArtwork_WithValidData_ShouldReturnCreatedArtwork() {
        when(artistRepository.findById(1L)).thenReturn(Optional.of(testArtist));
        when(artworkRepository.save(any(Artwork.class))).thenReturn(testArtwork);

        ArtworkDTO result = artworkService.createArtwork(testArtworkDTO);

        assertNotNull(result);
        assertEquals(testArtworkDTO.getTitle(), result.getTitle());
        assertEquals(testArtworkDTO.getPrice(), result.getPrice());
        verify(artistRepository, times(1)).findById(1L);
        verify(artworkRepository, times(1)).save(any(Artwork.class));
    }

    @Test
    void createArtwork_WithInvalidArtistId_ShouldThrowResourceNotFoundException() {
        when(artistRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            artworkService.createArtwork(testArtworkDTO);
        });

        verify(artistRepository, times(1)).findById(1L);
        verify(artworkRepository, never()).save(any(Artwork.class));
    }

    @Test
    void updateArtwork_WithValidId_ShouldReturnUpdatedArtwork() {
        ArtworkDTO updateDTO = new ArtworkDTO();
        updateDTO.setTitle("Updated Title");
        updateDTO.setDescription("Updated description");
        updateDTO.setMedium("Updated medium");
        updateDTO.setPrice(new BigDecimal("2000000.00"));
        updateDTO.setArtistId(1L);

        when(artworkRepository.findById(1L)).thenReturn(Optional.of(testArtwork));
        when(artworkRepository.save(any(Artwork.class))).thenReturn(testArtwork);

        ArtworkDTO result = artworkService.updateArtwork(1L, updateDTO);

        assertNotNull(result);
        assertEquals(updateDTO.getTitle(), result.getTitle());
        verify(artworkRepository, times(1)).findById(1L);
        verify(artworkRepository, times(1)).save(any(Artwork.class));
    }

    @Test
    void updateArtwork_WithDifferentArtist_ShouldUpdateArtist() {
        Artist newArtist = new Artist();
        newArtist.setId(2L);
        newArtist.setName("Vincent van Gogh");

        ArtworkDTO updateDTO = new ArtworkDTO();
        updateDTO.setTitle("Updated Title");
        updateDTO.setArtistId(2L);

        when(artworkRepository.findById(1L)).thenReturn(Optional.of(testArtwork));
        when(artistRepository.findById(2L)).thenReturn(Optional.of(newArtist));
        when(artworkRepository.save(any(Artwork.class))).thenReturn(testArtwork);

        ArtworkDTO result = artworkService.updateArtwork(1L, updateDTO);

        assertNotNull(result);
        verify(artworkRepository, times(1)).findById(1L);
        verify(artistRepository, times(1)).findById(2L);
        verify(artworkRepository, times(1)).save(any(Artwork.class));
    }

    @Test
    void updateArtwork_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artworkRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            artworkService.updateArtwork(999L, testArtworkDTO);
        });

        verify(artworkRepository, times(1)).findById(999L);
        verify(artworkRepository, never()).save(any(Artwork.class));
    }

    @Test
    void deleteArtwork_WithValidId_ShouldDeleteArtwork() {
        when(artworkRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> {
            artworkService.deleteArtwork(1L);
        });

        verify(artworkRepository, times(1)).existsById(1L);
        verify(artworkRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteArtwork_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artworkRepository.existsById(anyLong())).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            artworkService.deleteArtwork(999L);
        });

        verify(artworkRepository, times(1)).existsById(999L);
        verify(artworkRepository, never()).deleteById(anyLong());
    }

    @Test
    void getArtworksByArtistId_ShouldReturnArtworksByArtist() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findByArtistId(1L)).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getArtworksByArtistId(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getTitle(), result.get(0).getTitle());
        verify(artworkRepository, times(1)).findByArtistId(1L);
    }

    @Test
    void searchArtworksByTitle_ShouldReturnMatchingArtworks() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findByTitleContainingIgnoreCase("Guernica")).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.searchArtworksByTitle("Guernica");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getTitle(), result.get(0).getTitle());
        verify(artworkRepository, times(1)).findByTitleContainingIgnoreCase("Guernica");
    }

    @Test
    void searchArtworksByKeyword_ShouldReturnMatchingArtworks() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.searchByKeyword("painting")).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.searchArtworksByKeyword("painting");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getTitle(), result.get(0).getTitle());
        verify(artworkRepository, times(1)).searchByKeyword("painting");
    }

    @Test
    void getArtworksByCategory_ShouldReturnArtworksByCategory() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findByCategoryIgnoreCase("Cubism")).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getArtworksByCategory("Cubism");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getCategory(), result.get(0).getCategory());
        verify(artworkRepository, times(1)).findByCategoryIgnoreCase("Cubism");
    }

    @Test
    void getArtworksByMedium_ShouldReturnArtworksByMedium() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findByMediumIgnoreCase("Oil on canvas")).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getArtworksByMedium("Oil on canvas");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getMedium(), result.get(0).getMedium());
        verify(artworkRepository, times(1)).findByMediumIgnoreCase("Oil on canvas");
    }

    @Test
    void getArtworksByPriceRange_ShouldReturnArtworksInRange() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        BigDecimal minPrice = new BigDecimal("500000.00");
        BigDecimal maxPrice = new BigDecimal("2000000.00");
        when(artworkRepository.findByPriceBetween(minPrice, maxPrice)).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getArtworksByPriceRange(minPrice, maxPrice);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtwork.getPrice(), result.get(0).getPrice());
        verify(artworkRepository, times(1)).findByPriceBetween(minPrice, maxPrice);
    }

    @Test
    void getAvailableArtworks_ShouldReturnOnlyAvailableArtworks() {
        List<Artwork> artworks = Arrays.asList(testArtwork);
        when(artworkRepository.findByIsAvailable(true)).thenReturn(artworks);

        List<ArtworkDTO> result = artworkService.getAvailableArtworks();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getIsAvailable());
        verify(artworkRepository, times(1)).findByIsAvailable(true);
    }

    @Test
    void getAllCategories_ShouldReturnAllCategories() {
        List<String> categories = Arrays.asList("Cubism", "Impressionism", "Abstract");
        when(artworkRepository.findAllCategories()).thenReturn(categories);

        List<String> result = artworkService.getAllCategories();

        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.contains("Cubism"));
        verify(artworkRepository, times(1)).findAllCategories();
    }

    @Test
    void getAllMediums_ShouldReturnAllMediums() {
        List<String> mediums = Arrays.asList("Oil on canvas", "Watercolor", "Sculpture");
        when(artworkRepository.findAllMediums()).thenReturn(mediums);

        List<String> result = artworkService.getAllMediums();

        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.contains("Oil on canvas"));
        verify(artworkRepository, times(1)).findAllMediums();
    }
}