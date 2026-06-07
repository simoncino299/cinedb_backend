package org.example.cinedatabase.external;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/external")
public class ExternalMovieController {

    private final OmdbService omdbService;
    private final TmdbService tmdbService;

    public ExternalMovieController(
            OmdbService omdbService,
            TmdbService tmdbService
    ) {
        this.omdbService = omdbService;
        this.tmdbService = tmdbService;
    }

    @GetMapping("/omdb")
    public String searchOmdb(@RequestParam String title) {
        return omdbService.searchMovieByTitle(title);
    }

    @GetMapping("/tmdb")
    public String searchTmdb(@RequestParam String title) {
        return tmdbService.searchMovie(title);
    }
}