package com.gallery.api.artwork.service;

import com.gallery.api.artwork.model.ArtworkDTO;
import com.gallery.api.artist.entity.Artist;
import com.gallery.api.artwork.entity.Artwork;
import com.gallery.api.common.exception.ResourceNotFoundException;
import com.gallery.api.artist.repository.ArtistRepository;
import com.gallery.api.artwork.repository.ArtworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtworkService {

    @Autowired
    private ArtworkRepository artworkRepository;

    @Autowired
    private ArtistRepository artistRepository;

    public List<ArtworkDTO> getAllArtworks() {
        return artworkRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ArtworkDTO getArtworkById(Long id) {
        Artwork artwork = artworkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found with id: " + id));
        return convertToDTO(artwork);
    }

    public ArtworkDTO createArtwork(ArtworkDTO artworkDTO) {
        Artist artist = artistRepository.findById(artworkDTO.getArtistId())
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + artworkDTO.getArtistId()));

        Artwork artwork = convertToEntity(artworkDTO);
        artwork.setArtist(artist);
        Artwork savedArtwork = artworkRepository.save(artwork);
        return convertToDTO(savedArtwork);
    }

    public ArtworkDTO updateArtwork(Long id, ArtworkDTO artworkDTO) {
        Artwork existingArtwork = artworkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found with id: " + id));

        if (artworkDTO.getArtistId() != null && !artworkDTO.getArtistId().equals(existingArtwork.getArtist().getId())) {
            Artist newArtist = artistRepository.findById(artworkDTO.getArtistId())
                    .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + artworkDTO.getArtistId()));
            existingArtwork.setArtist(newArtist);
        }

        existingArtwork.setTitle(artworkDTO.getTitle());
        existingArtwork.setDescription(artworkDTO.getDescription());
        existingArtwork.setMedium(artworkDTO.getMedium());
        existingArtwork.setImageUrl(artworkDTO.getImageUrl());
        existingArtwork.setPrice(artworkDTO.getPrice());
        existingArtwork.setDimensions(artworkDTO.getDimensions());
        existingArtwork.setCategory(artworkDTO.getCategory());
        existingArtwork.setYearCreated(artworkDTO.getYearCreated());
        existingArtwork.setIsAvailable(artworkDTO.getIsAvailable());

        Artwork updatedArtwork = artworkRepository.save(existingArtwork);
        return convertToDTO(updatedArtwork);
    }

    public void deleteArtwork(Long id) {
        if (!artworkRepository.existsById(id)) {
            throw new ResourceNotFoundException("Artwork not found with id: " + id);
        }
        artworkRepository.deleteById(id);
    }

    public List<ArtworkDTO> getArtworksByArtistId(Long artistId) {
        return artworkRepository.findByArtistId(artistId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> searchArtworksByTitle(String title) {
        return artworkRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> searchArtworksByKeyword(String keyword) {
        return artworkRepository.searchByKeyword(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> getArtworksByCategory(String category) {
        return artworkRepository.findByCategoryIgnoreCase(category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> getArtworksByMedium(String medium) {
        return artworkRepository.findByMediumIgnoreCase(medium).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> getArtworksByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return artworkRepository.findByPriceBetween(minPrice, maxPrice).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ArtworkDTO> getAvailableArtworks() {
        return artworkRepository.findByIsAvailable(true).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<String> getAllCategories() {
        return artworkRepository.findAllCategories();
    }

    public List<String> getAllMediums() {
        return artworkRepository.findAllMediums();
    }

    private ArtworkDTO convertToDTO(Artwork artwork) {
        ArtworkDTO dto = new ArtworkDTO();
        dto.setId(artwork.getId());
        dto.setTitle(artwork.getTitle());
        dto.setDescription(artwork.getDescription());
        dto.setMedium(artwork.getMedium());
        dto.setImageUrl(artwork.getImageUrl());
        dto.setPrice(artwork.getPrice());
        dto.setDimensions(artwork.getDimensions());
        dto.setCategory(artwork.getCategory());
        dto.setYearCreated(artwork.getYearCreated());
        dto.setIsAvailable(artwork.getIsAvailable());
        dto.setArtistId(artwork.getArtist().getId());
        dto.setArtistName(artwork.getArtist().getName());
        dto.setCreatedAt(artwork.getCreatedAt());
        dto.setUpdatedAt(artwork.getUpdatedAt());
        return dto;
    }

    private Artwork convertToEntity(ArtworkDTO dto) {
        Artwork artwork = new Artwork();
        artwork.setTitle(dto.getTitle());
        artwork.setDescription(dto.getDescription());
        artwork.setMedium(dto.getMedium());
        artwork.setImageUrl(dto.getImageUrl());
        artwork.setPrice(dto.getPrice());
        artwork.setDimensions(dto.getDimensions());
        artwork.setCategory(dto.getCategory());
        artwork.setYearCreated(dto.getYearCreated());
        artwork.setIsAvailable(dto.getIsAvailable() != null ? dto.getIsAvailable() : true);
        return artwork;
    }
}