package com.gallery.api.service;

import com.gallery.api.artist.service.ArtistService;
import com.gallery.api.artist.model.ArtistDTO;
import com.gallery.api.artist.entity.Artist;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.gallery.api.artist.repository.ArtistRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArtistServiceTest {

    @Mock
    private ArtistRepository artistRepository;

    @InjectMocks
    private ArtistService artistService;

    private Artist testArtist;
    private ArtistDTO testArtistDTO;

    @BeforeEach
    void setUp() {
        testArtist = new Artist();
        testArtist.setId(1L);
        testArtist.setName("Pablo Picasso");
        testArtist.setEmail("pablo@example.com");
        testArtist.setBiography("Spanish painter and sculptor");
        testArtist.setBirthDate(LocalDate.of(1881, 10, 25));
        testArtist.setNationality("Spanish");

        testArtistDTO = new ArtistDTO();
        testArtistDTO.setId(1L);
        testArtistDTO.setName("Pablo Picasso");
        testArtistDTO.setEmail("pablo@example.com");
        testArtistDTO.setBiography("Spanish painter and sculptor");
        testArtistDTO.setBirthDate(LocalDate.of(1881, 10, 25));
        testArtistDTO.setNationality("Spanish");
    }

    @Test
    void getAllArtists_ShouldReturnAllArtists() {
        List<Artist> artists = Arrays.asList(testArtist);
        when(artistRepository.findAll()).thenReturn(artists);

        List<ArtistDTO> result = artistService.getAllArtists();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtist.getName(), result.get(0).getName());
        assertEquals(testArtist.getEmail(), result.get(0).getEmail());
        verify(artistRepository, times(1)).findAll();
    }

    @Test
    void getArtistById_WithValidId_ShouldReturnArtist() {
        when(artistRepository.findById(1L)).thenReturn(Optional.of(testArtist));

        ArtistDTO result = artistService.getArtistById(1L);

        assertNotNull(result);
        assertEquals(testArtist.getId(), result.getId());
        assertEquals(testArtist.getName(), result.getName());
        assertEquals(testArtist.getEmail(), result.getEmail());
        verify(artistRepository, times(1)).findById(1L);
    }

    @Test
    void getArtistById_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artistRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            artistService.getArtistById(999L);
        });

        verify(artistRepository, times(1)).findById(999L);
    }

    @Test
    void createArtist_ShouldReturnCreatedArtist() {
        Artist savedArtist = new Artist();
        savedArtist.setId(2L);
        savedArtist.setName(testArtistDTO.getName());
        savedArtist.setEmail(testArtistDTO.getEmail());
        savedArtist.setBiography(testArtistDTO.getBiography());
        savedArtist.setBirthDate(testArtistDTO.getBirthDate());
        savedArtist.setNationality(testArtistDTO.getNationality());

        when(artistRepository.save(any(Artist.class))).thenReturn(savedArtist);

        ArtistDTO result = artistService.createArtist(testArtistDTO);

        assertNotNull(result);
        assertEquals(2L, result.getId());
        assertEquals(testArtistDTO.getName(), result.getName());
        assertEquals(testArtistDTO.getEmail(), result.getEmail());
        verify(artistRepository, times(1)).save(any(Artist.class));
    }

    @Test
    void updateArtist_WithValidId_ShouldReturnUpdatedArtist() {
        ArtistDTO updateDTO = new ArtistDTO();
        updateDTO.setName("Updated Name");
        updateDTO.setEmail("updated@example.com");
        updateDTO.setBiography("Updated biography");
        updateDTO.setBirthDate(LocalDate.of(1882, 1, 1));
        updateDTO.setNationality("Updated Nationality");

        when(artistRepository.findById(1L)).thenReturn(Optional.of(testArtist));
        when(artistRepository.save(any(Artist.class))).thenReturn(testArtist);

        ArtistDTO result = artistService.updateArtist(1L, updateDTO);

        assertNotNull(result);
        assertEquals(updateDTO.getName(), result.getName());
        assertEquals(updateDTO.getEmail(), result.getEmail());
        assertEquals(updateDTO.getBiography(), result.getBiography());
        verify(artistRepository, times(1)).findById(1L);
        verify(artistRepository, times(1)).save(any(Artist.class));
    }

    @Test
    void updateArtist_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artistRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            artistService.updateArtist(999L, testArtistDTO);
        });

        verify(artistRepository, times(1)).findById(999L);
        verify(artistRepository, never()).save(any(Artist.class));
    }

    @Test
    void deleteArtist_WithValidId_ShouldDeleteArtist() {
        when(artistRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> {
            artistService.deleteArtist(1L);
        });

        verify(artistRepository, times(1)).existsById(1L);
        verify(artistRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteArtist_WithInvalidId_ShouldThrowResourceNotFoundException() {
        when(artistRepository.existsById(anyLong())).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            artistService.deleteArtist(999L);
        });

        verify(artistRepository, times(1)).existsById(999L);
        verify(artistRepository, never()).deleteById(anyLong());
    }

    @Test
    void searchArtistsByName_ShouldReturnMatchingArtists() {
        List<Artist> artists = Arrays.asList(testArtist);
        when(artistRepository.findByNameContainingIgnoreCase("Pablo")).thenReturn(artists);

        List<ArtistDTO> result = artistService.searchArtistsByName("Pablo");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtist.getName(), result.get(0).getName());
        verify(artistRepository, times(1)).findByNameContainingIgnoreCase("Pablo");
    }

    @Test
    void searchArtistsByKeyword_ShouldReturnMatchingArtists() {
        List<Artist> artists = Arrays.asList(testArtist);
        when(artistRepository.searchByKeyword("painter")).thenReturn(artists);

        List<ArtistDTO> result = artistService.searchArtistsByKeyword("painter");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtist.getName(), result.get(0).getName());
        verify(artistRepository, times(1)).searchByKeyword("painter");
    }

    @Test
    void getArtistsByNationality_ShouldReturnArtistsByNationality() {
        List<Artist> artists = Arrays.asList(testArtist);
        when(artistRepository.findByNationalityIgnoreCase("Spanish")).thenReturn(artists);

        List<ArtistDTO> result = artistService.getArtistsByNationality("Spanish");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testArtist.getNationality(), result.get(0).getNationality());
        verify(artistRepository, times(1)).findByNationalityIgnoreCase("Spanish");
    }
}