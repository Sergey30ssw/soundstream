package com.soundstream.controller;

import com.soundstream.model.Track;
import com.soundstream.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    @Autowired
    private TrackRepository trackRepository;

    @GetMapping("/popular")
    public ResponseEntity<List<Track>> getPopularTracks() {
        // Simple recommendation: return latest tracks
        List<Track> popularTracks = trackRepository.findAllByOrderByUploadDateDesc();
        return ResponseEntity.ok(popularTracks.subList(0, Math.min(10, popularTracks.size())));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Track>> getTracksByGenre(@PathVariable String genre) {
        List<Track> tracks = trackRepository.searchTracks(genre);
        return ResponseEntity.ok(tracks.subList(0, Math.min(10, tracks.size())));
    }

    @GetMapping("/artist/{artist}")
    public ResponseEntity<List<Track>> getTracksByArtist(@PathVariable String artist) {
        List<Track> tracks = trackRepository.searchTracks(artist);
        return ResponseEntity.ok(tracks.subList(0, Math.min(10, tracks.size())));
    }
}