package com.anil.jsontojava.service;

import com.anil.jsontojava.model.MovieItem;
import com.anil.jsontojava.model.MovieResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MovieService
{
    private final ObjectMapper objectMapper;

    public MovieService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public MovieResponse getAllMovies()
    {
        try(InputStream inputStream = getClass().getResourceAsStream("/movies.json")){
            return objectMapper.readValue(inputStream,MovieResponse.class);
        }catch(IOException e){
            e.printStackTrace();
            return new MovieResponse();
        }
    }

    public List<Map<String,String >> getTrackAndCollectionNames(){
        return getAllMovies().getResults().stream()
                .map(movie -> {
                    Map<String,String> map = new HashMap<>();
                    map.put("trackName",movie.getTrackName());
                    map.put("collectionName",movie.getCollectionName());
                    return map;
                })
                .collect(Collectors.toList());
    }

    public Optional<MovieItem> getMovieByTrackId(Long trackId){
        return getAllMovies().getResults().stream()
                .filter(movie -> movie.getTrackId() != null && movie.getTrackId().equals(trackId))
                .findFirst();

    }

    public List<MovieItem> getMoviesWithPriceLessThan(double price){
        return getAllMovies().getResults().stream()
                .filter(movie->movie.getTrackPrice()<price)
                .collect(Collectors.toList());
    }


}