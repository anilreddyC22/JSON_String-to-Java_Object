package com.anil.jsontojava.controller;

import com.anil.jsontojava.model.MovieItem;
import com.anil.jsontojava.model.MovieResponse;
import com.anil.jsontojava.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // 1. All data
    @GetMapping
    public ResponseEntity<MovieResponse> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // 2. trackName + collectionName
    @GetMapping("/titles")
    public ResponseEntity<List<Map<String, String>>> getTitles() {
        return ResponseEntity.ok(movieService.getTrackAndCollectionNames());
    }

    // 3. Get by trackId
    @GetMapping("/{trackId}")
    public ResponseEntity<?> getByTrackId(@PathVariable long trackId) {
        return movieService.getMovieByTrackId(trackId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Get collectionPrice < 10
    @GetMapping("/filter/price")
    public ResponseEntity<List<MovieItem>> getByPriceLessThan(@RequestParam double max) {
        return ResponseEntity.ok(movieService.getMoviesWithPriceLessThan(max));
    }
}
