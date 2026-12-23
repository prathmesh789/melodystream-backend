package com.melodystream2.backend.service;

import com.melodystream2.backend.entity.Song;
import com.melodystream2.backend.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SongService {
    
    @Autowired
    private SongRepository songRepository;
    
    // Get all songs
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }
    
    // Get song by ID
    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }
    
    // Add new song
    public Song addSong(Song song) {
        return songRepository.save(song);
    }
    
    // Update song
    public Song updateSong(Long id, Song songDetails) {
        Song song = songRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Song not found with id: " + id));
        
        song.setTitle(songDetails.getTitle());
        song.setArtist(songDetails.getArtist());
        song.setAlbum(songDetails.getAlbum());
        song.setGenre(songDetails.getGenre());
        song.setDurationSeconds(songDetails.getDurationSeconds());
        song.setCoverImageUrl(songDetails.getCoverImageUrl());
        song.setAudioUrl(songDetails.getAudioUrl());
        song.setReleaseYear(songDetails.getReleaseYear());
        
        return songRepository.save(song);
    }
    
    // Delete song
    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }
    
    // Search songs
    public List<Song> searchSongs(String query) {
        return songRepository.searchSongs(query);
    }
    
    // Get songs by artist
    public List<Song> getSongsByArtist(String artist) {
        return songRepository.findByArtistContainingIgnoreCase(artist);
    }
    
    // Get songs by genre
    public List<Song> getSongsByGenre(String genre) {
        return songRepository.findByGenreIgnoreCase(genre);
    }
}