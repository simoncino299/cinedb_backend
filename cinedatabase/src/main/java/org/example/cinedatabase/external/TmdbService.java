package org.example.cinedatabase.external;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TmdbService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String searchMovie(String query) {

        String url =
                "https://api.themoviedb.org/3/search/movie" +
                        "?api_key=" + apiKey +
                        "&query=" + query;

        return restTemplate.getForObject(url, String.class);
    }
}