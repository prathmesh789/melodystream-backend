package com.melodystream2.backend.controller;

import com.melodystream2.backend.entity.Song;
import com.melodystream2.backend.service.JamendoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jamendo")
@CrossOrigin(origins = "*")
public class JamendoController {
    
    private final JamendoService jamendoService;
    
    public JamendoController(JamendoService jamendoService) {
        this.jamendoService = jamendoService;
    }
    
    /**
     * Import tracks by genre
     * Example: GET /api/jamendo/import/genre?name=rock&limit=10
     */
    @GetMapping("/import/genre")
    public ResponseEntity<Map<String, Object>> importByGenre(
            @RequestParam String name,
            @RequestParam(defaultValue = "10") int limit) {
        
        List<Song> songs = jamendoService.fetchAndSaveTracks(name, limit);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", songs.size());
        response.put("genre", name);
        response.put("songs", songs);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Search and import tracks
     * Example: GET /api/jamendo/import/search?query=jazz&limit=10
     */
    @GetMapping("/import/search")
    public ResponseEntity<Map<String, Object>> importBySearch(
            @RequestParam String query,
            @RequestParam(defaultValue = "10") int limit) {
        
        List<Song> songs = jamendoService.searchAndSaveTracks(query, limit);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", songs.size());
        response.put("query", query);
        response.put("songs", songs);
        
        return ResponseEntity.ok(response);
    }
}