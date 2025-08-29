package com.gallery.api.artist.service;

import com.gallery.api.artist.model.ArtistDTO;
import com.gallery.api.artist.entity.Artist;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.gallery.api.artist.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtistService {

    @Autowired
    private ArtistRepository artistRepository;

    public List<ArtistDTO> getAllArtists() {
        return artistRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ArtistDTO getArtistById(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + id));
        return convertToDTO(artist);
    }

    public ArtistDTO createArtist(ArtistDTO artistDTO) {
        Artist artist = convertToEntity(artistDTO);
        Artist savedArtist = artistRepository.save(artist);
        return convertToDTO(savedArtist);
    }

    public ArtistDTO updateArtist(Long id, ArtistDTO artistDTO) {
        Artist existingArtist = artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + id));

        existingArtist.setName(artistDTO.getName());
        existingArtist.setEmail(artistDTO.getEmail());
        existingArtist.setBiography(artistDTO.getBiography());
        existingArtist.setBirthDate(artistDTO.getBirthDate());
        existingArtist.setNationality(artistDTO.getNationality());

        Artist updatedArtist = artistRepository.save(existingArtist);
        return convertToDTO(updatedArtist);
    }

    public void deleteArtist(Long id) {
        if (!artistRepository.existsById(id)) {
            throw new ResourceNotFoundException("Artist not found with id: " + id);
        }
        artistRepository.deleteById(id);
    }

    public List<ArtistDTO> searchArtistsByName(String name) {
        return artistRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtistDTO> searchArtistsByKeyword(String keyword) {
        return artistRepository.searchByKeyword(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtistDTO> getArtistsByNationality(String nationality) {
        return artistRepository.findByNationalityIgnoreCase(nationality).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ArtistDTO convertToDTO(Artist artist) {
        ArtistDTO dto = new ArtistDTO();
        dto.setId(artist.getId());
        dto.setName(artist.getName());
        dto.setEmail(artist.getEmail());
        dto.setBiography(artist.getBiography());
        dto.setBirthDate(artist.getBirthDate());
        dto.setNationality(artist.getNationality());
        return dto;
    }

    private Artist convertToEntity(ArtistDTO dto) {
        Artist artist = new Artist();
        artist.setName(dto.getName());
        artist.setEmail(dto.getEmail());
        artist.setBiography(dto.getBiography());
        artist.setBirthDate(dto.getBirthDate());
        artist.setNationality(dto.getNationality());
        return artist;
    }
}