package com.gallery.api.artist.repository;

import com.gallery.api.artist.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {
    
    Optional<Artist> findByEmail(String email);
    
    List<Artist> findByNameContainingIgnoreCase(String name);
    
    List<Artist> findByNationalityIgnoreCase(String nationality);
    
    @Query("SELECT a FROM Artist a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.biography) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Artist> searchByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT a FROM Artist a JOIN a.artworks art WHERE art.category = :category")
    List<Artist> findByArtworkCategory(@Param("category") String category);
}