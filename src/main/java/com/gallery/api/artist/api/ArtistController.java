package com.gallery.api.artist.api;

import com.gallery.api.artist.model.ArtistDTO;
import com.gallery.api.artist.service.ArtistService;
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

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@CrossOrigin(origins = "*")
@Tag(name = "Artists", description = "Artist management operations")
public class ArtistController {

    @Autowired
    private ArtistService artistService;

    @Operation(summary = "Get all artists", description = "Retrieve a list of all artists in the gallery")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of artists")
    @GetMapping
    public ResponseEntity<List<ArtistDTO>> getAllArtists() {
        List<ArtistDTO> artists = artistService.getAllArtists();
        return ResponseEntity.ok(artists);
    }

    @Operation(summary = "Get artist by ID", description = "Retrieve a specific artist by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artist found"),
        @ApiResponse(responseCode = "404", description = "Artist not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ArtistDTO> getArtistById(
            @Parameter(description = "Artist ID") @PathVariable Long id) {
        ArtistDTO artist = artistService.getArtistById(id);
        return ResponseEntity.ok(artist);
    }

    @Operation(summary = "Create new artist", description = "Create a new artist in the gallery")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Artist created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<ArtistDTO> createArtist(
            @Parameter(description = "Artist information") @Valid @RequestBody ArtistDTO artistDTO) {
        ArtistDTO createdArtist = artistService.createArtist(artistDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdArtist);
    }

    @Operation(summary = "Update artist", description = "Update an existing artist's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artist updated successfully"),
        @ApiResponse(responseCode = "404", description = "Artist not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ArtistDTO> updateArtist(
            @Parameter(description = "Artist ID") @PathVariable Long id, 
            @Parameter(description = "Updated artist information") @Valid @RequestBody ArtistDTO artistDTO) {
        ArtistDTO updatedArtist = artistService.updateArtist(id, artistDTO);
        return ResponseEntity.ok(updatedArtist);
    }

    @Operation(summary = "Delete artist", description = "Delete an artist from the gallery")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Artist deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Artist not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtist(
            @Parameter(description = "Artist ID") @PathVariable Long id) {
        artistService.deleteArtist(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Search artists", description = "Search artists by keyword in name or biography")
    @ApiResponse(responseCode = "200", description = "Search completed successfully")
    @GetMapping("/search")
    public ResponseEntity<List<ArtistDTO>> searchArtists(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        List<ArtistDTO> artists = artistService.searchArtistsByKeyword(keyword);
        return ResponseEntity.ok(artists);
    }

    @Operation(summary = "Search artists by name", description = "Search artists by name")
    @ApiResponse(responseCode = "200", description = "Search completed successfully")
    @GetMapping("/search/name")
    public ResponseEntity<List<ArtistDTO>> searchArtistsByName(
            @Parameter(description = "Artist name") @RequestParam String name) {
        List<ArtistDTO> artists = artistService.searchArtistsByName(name);
        return ResponseEntity.ok(artists);
    }

    @Operation(summary = "Get artists by nationality", description = "Retrieve artists by their nationality")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved artists by nationality")
    @GetMapping("/nationality/{nationality}")
    public ResponseEntity<List<ArtistDTO>> getArtistsByNationality(
            @Parameter(description = "Artist nationality") @PathVariable String nationality) {
        List<ArtistDTO> artists = artistService.getArtistsByNationality(nationality);
        return ResponseEntity.ok(artists);
    }
}