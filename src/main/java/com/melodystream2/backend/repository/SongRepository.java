package com.melodystream2.backend.repository;

import com.melodystream2.backend.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    
    // Search songs by title or artist
    @Query("SELECT s FROM Song s WHERE LOWER(s.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(s.artist) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Song> searchSongs(@Param("query") String query);
    
    // Find by artist
    List<Song> findByArtistContainingIgnoreCase(String artist);
    
    // Find by genre
    List<Song> findByGenreIgnoreCase(String genre);
    
    // Find by album
    List<Song> findByAlbumContainingIgnoreCase(String album);
}