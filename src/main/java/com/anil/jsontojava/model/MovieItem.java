package com.anil.jsontojava.model;

import lombok.Data;

@Data
public class MovieItem {
    private String wrapperType;
    private String kind;
    private Long collectionId;
    private Long trackId;
    private String artistName;
    private String collectionName;
    private String trackName;
    private String releaseDate;
    private Double trackPrice;
    private String country;
    private String currency;
    private String primaryGenreName;
    private String longDescription;
}