package com.gallery.api.artwork.api;

import com.gallery.api.artwork.model.ArtworkDTO;
import com.gallery.api.artwork.service.ArtworkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/artworks")
@CrossOrigin(origins = "*")
@Tag(name = "Artworks", description = "Artwork management operations")
public class ArtworkController {

    @Autowired
    private ArtworkService artworkService;

    @Operation(summary = "Get all artworks", description = "Retrieve a list of all artworks in the gallery")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of artworks")
    @GetMapping
    public ResponseEntity<List<ArtworkDTO>> getAllArtworks() {
        List<ArtworkDTO> artworks = artworkService.getAllArtworks();
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get artwork by ID", description = "Retrieve a specific artwork by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artwork found"),
        @ApiResponse(responseCode = "404", description = "Artwork not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ArtworkDTO> getArtworkById(
            @Parameter(description = "Artwork ID") @PathVariable Long id) {
        ArtworkDTO artwork = artworkService.getArtworkById(id);
        return ResponseEntity.ok(artwork);
    }

    @Operation(summary = "Create new artwork", description = "Create a new artwork in the gallery")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Artwork created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<ArtworkDTO> createArtwork(
            @Parameter(description = "Artwork information") @Valid @RequestBody ArtworkDTO artworkDTO) {
        ArtworkDTO createdArtwork = artworkService.createArtwork(artworkDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdArtwork);
    }

    @Operation(summary = "Update artwork", description = "Update an existing artwork's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artwork updated successfully"),
        @ApiResponse(responseCode = "404", description = "Artwork not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ArtworkDTO> updateArtwork(
            @Parameter(description = "Artwork ID") @PathVariable Long id, 
            @Parameter(description = "Updated artwork information") @Valid @RequestBody ArtworkDTO artworkDTO) {
        ArtworkDTO updatedArtwork = artworkService.updateArtwork(id, artworkDTO);
        return ResponseEntity.ok(updatedArtwork);
    }

    @Operation(summary = "Delete artwork", description = "Delete an artwork from the gallery")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Artwork deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Artwork not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtwork(
            @Parameter(description = "Artwork ID") @PathVariable Long id) {
        artworkService.deleteArtwork(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get artworks by artist", description = "Retrieve all artworks by a specific artist")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved artworks by artist")
    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<ArtworkDTO>> getArtworksByArtistId(
            @Parameter(description = "Artist ID") @PathVariable Long artistId) {
        List<ArtworkDTO> artworks = artworkService.getArtworksByArtistId(artistId);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Search artworks", description = "Search artworks by keyword in title, description, or artist name")
    @ApiResponse(responseCode = "200", description = "Search completed successfully")
    @GetMapping("/search")
    public ResponseEntity<List<ArtworkDTO>> searchArtworks(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        List<ArtworkDTO> artworks = artworkService.searchArtworksByKeyword(keyword);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Search artworks by title", description = "Search artworks by title")
    @ApiResponse(responseCode = "200", description = "Search completed successfully")
    @GetMapping("/search/title")
    public ResponseEntity<List<ArtworkDTO>> searchArtworksByTitle(
            @Parameter(description = "Artwork title") @RequestParam String title) {
        List<ArtworkDTO> artworks = artworkService.searchArtworksByTitle(title);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get artworks by category", description = "Retrieve artworks by category")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved artworks by category")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ArtworkDTO>> getArtworksByCategory(
            @Parameter(description = "Artwork category") @PathVariable String category) {
        List<ArtworkDTO> artworks = artworkService.getArtworksByCategory(category);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get artworks by medium", description = "Retrieve artworks by medium")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved artworks by medium")
    @GetMapping("/medium/{medium}")
    public ResponseEntity<List<ArtworkDTO>> getArtworksByMedium(
            @Parameter(description = "Artwork medium") @PathVariable String medium) {
        List<ArtworkDTO> artworks = artworkService.getArtworksByMedium(medium);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get available artworks", description = "Retrieve all available artworks for sale")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved available artworks")
    @GetMapping("/available")
    public ResponseEntity<List<ArtworkDTO>> getAvailableArtworks() {
        List<ArtworkDTO> artworks = artworkService.getAvailableArtworks();
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get artworks by price range", description = "Retrieve artworks within a specific price range")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved artworks by price range")
    @GetMapping("/price-range")
    public ResponseEntity<List<ArtworkDTO>> getArtworksByPriceRange(
            @Parameter(description = "Minimum price") @RequestParam BigDecimal minPrice, 
            @Parameter(description = "Maximum price") @RequestParam BigDecimal maxPrice) {
        List<ArtworkDTO> artworks = artworkService.getArtworksByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(artworks);
    }

    @Operation(summary = "Get all categories", description = "Retrieve all artwork categories")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved categories")
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        List<String> categories = artworkService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @Operation(summary = "Get all mediums", description = "Retrieve all artwork mediums")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved mediums")
    @GetMapping("/mediums")
    public ResponseEntity<List<String>> getAllMediums() {
        List<String> mediums = artworkService.getAllMediums();
        return ResponseEntity.ok(mediums);
    }
}