package com.gallery.api.artwork.repository;

import com.gallery.api.artwork.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    
    List<Artwork> findByArtistId(Long artistId);
    
    List<Artwork> findByTitleContainingIgnoreCase(String title);
    
    List<Artwork> findByCategoryIgnoreCase(String category);
    
    List<Artwork> findByMediumIgnoreCase(String medium);
    
    List<Artwork> findByYearCreated(Integer year);
    
    List<Artwork> findByIsAvailable(Boolean isAvailable);
    
    List<Artwork> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    @Query("SELECT a FROM Artwork a WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.artist.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Artwork> searchByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT a FROM Artwork a WHERE a.category = :category AND a.isAvailable = true")
    List<Artwork> findAvailableArtworksByCategory(@Param("category") String category);
    
    @Query("SELECT DISTINCT a.category FROM Artwork a WHERE a.category IS NOT NULL ORDER BY a.category")
    List<String> findAllCategories();
    
    @Query("SELECT DISTINCT a.medium FROM Artwork a WHERE a.medium IS NOT NULL ORDER BY a.medium")
    List<String> findAllMediums();
}