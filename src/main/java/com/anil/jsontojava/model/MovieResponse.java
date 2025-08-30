package com.anil.jsontojava.model;

import lombok.Data;

import java.util.List;

@Data
public class MovieResponse {
    private int resultCount;
    private List<MovieItem> results;
}