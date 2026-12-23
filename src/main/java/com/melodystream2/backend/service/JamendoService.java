package com.melodystream2.backend.service;

import com.melodystream2.backend.dto.JamendoResponse;
import com.melodystream2.backend.dto.JamendoTrack;
import com.melodystream2.backend.entity.Song;
import com.melodystream2.backend.repository.SongRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class JamendoService {
    
    private final SongRepository songRepository;
    private final RestTemplate restTemplate;
    
    @Value("${jamendo.api.url}")
    private String jamendoApiUrl;
    
    @Value("${jamendo.client.id}")
    private String clientId;
    
    public JamendoService(SongRepository songRepository) {
        this.songRepository = songRepository;
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Fetch tracks from Jamendo by genre
     */
    public List<Song> fetchAndSaveTracks(String genre, int limit) {
        // Build API URL
        String url = String.format(
            "%s/tracks/?client_id=%s&format=json&limit=%d&tags=%s&audioformat=mp32",
            jamendoApiUrl, clientId, limit, genre
        );
        
        // Call Jamendo API
        JamendoResponse response = restTemplate.getForObject(url, JamendoResponse.class);
        
        if (response == null || response.getResults() == null) {
            return new ArrayList<>();
        }
        
        List<Song> savedSongs = new ArrayList<>();
        
        // Convert Jamendo tracks to our Song entities
        for (JamendoTrack track : response.getResults()) {
            Song song = new Song();
            song.setTitle(track.getName());
            song.setArtist(track.getArtistName());
            song.setAlbum(track.getAlbumName());
            song.setGenre(track.getGenreName());
            song.setAudioUrl(track.getAudioUrl());
            song.setCoverImageUrl(track.getAlbumImage());
            song.setDurationSeconds(track.getDuration());
            
            // Extract year from release date (format: "2020-01-15")
            if (track.getReleaseDate() != null && track.getReleaseDate().length() >= 4) {
                song.setReleaseYear(Integer.parseInt(track.getReleaseDate().substring(0, 4)));
            }
            
            song.setCreatedAt(LocalDateTime.now());
            song.setUpdatedAt(LocalDateTime.now());
            
            // Save to database
            Song savedSong = songRepository.save(song);
            savedSongs.add(savedSong);
        }
        
        return savedSongs;
    }
    
    /**
     * Search tracks by keyword
     */
    public List<Song> searchAndSaveTracks(String searchQuery, int limit) {
        String url = String.format(
            "%s/tracks/?client_id=%s&format=json&limit=%d&search=%s&audioformat=mp32",
            jamendoApiUrl, clientId, limit, searchQuery
        );
        
        JamendoResponse response = restTemplate.getForObject(url, JamendoResponse.class);
        
        if (response == null || response.getResults() == null) {
            return new ArrayList<>();
        }
        
        List<Song> savedSongs = new ArrayList<>();
        
        for (JamendoTrack track : response.getResults()) {
            Song song = new Song();
            song.setTitle(track.getName());
            song.setArtist(track.getArtistName());
            song.setAlbum(track.getAlbumName());
            song.setGenre(track.getGenreName());
            song.setAudioUrl(track.getAudioUrl());
            song.setCoverImageUrl(track.getAlbumImage());
            song.setDurationSeconds(track.getDuration());
            
            if (track.getReleaseDate() != null && track.getReleaseDate().length() >= 4) {
                song.setReleaseYear(Integer.parseInt(track.getReleaseDate().substring(0, 4)));
            }
            
            song.setCreatedAt(LocalDateTime.now());
            song.setUpdatedAt(LocalDateTime.now());
            
            Song savedSong = songRepository.save(song);
            savedSongs.add(savedSong);
        }
        
        return savedSongs;
    }
}