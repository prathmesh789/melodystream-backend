package com.melodystream2.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class JamendoTrack {
    private String id;
    private String name;
    
    @JsonProperty("artist_name")
    private String artistName;
    
    @JsonProperty("album_name")
    private String albumName;
    
    @JsonProperty("album_image")
    private String albumImage;
    
    @JsonProperty("audio")
    private String audioUrl;
    
    private Integer duration;
    
    @JsonProperty("releasedate")
    private String releaseDate;
    
    @JsonProperty("genre_name")
    private String genreName;
}