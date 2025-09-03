package com.soundstream.controller;

import com.soundstream.model.Playlist;
import com.soundstream.model.Track;
import com.soundstream.model.User;
import com.soundstream.security.services.UserDetailsImpl;
import com.soundstream.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping
    public ResponseEntity<Playlist> createPlaylist(
            @RequestParam String name,
            @RequestParam(required = false) String description,
            Authentication authentication) {
        User user = getCurrentUser(authentication);
        Playlist playlist = playlistService.createPlaylist(name, description, user);
        return ResponseEntity.ok(playlist);
    }

    @PutMapping("/{playlistId}")
    public ResponseEntity<Playlist> updatePlaylist(
            @PathVariable Long playlistId,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            Authentication authentication) {
        User user = getCurrentUser(authentication);
        Playlist playlist = playlistService.updatePlaylist(playlistId, name, description, user);
        return ResponseEntity.ok(playlist);
    }

    @DeleteMapping("/{playlistId}")
    public ResponseEntity<String> deletePlaylist(@PathVariable Long playlistId, Authentication authentication) {
        User user = getCurrentUser(authentication);
        playlistService.deletePlaylist(playlistId, user);
        return ResponseEntity.ok("Playlist deleted successfully");
    }

    @GetMapping("/{playlistId}")
    public ResponseEntity<Playlist> getPlaylist(@PathVariable Long playlistId) {
        Playlist playlist = playlistService.getPlaylistById(playlistId);
        return ResponseEntity.ok(playlist);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Playlist>> getUserPlaylists(@PathVariable Long userId) {
        List<Playlist> playlists = playlistService.getUserPlaylists(userId);
        return ResponseEntity.ok(playlists);
    }

    @GetMapping("/my")
    public ResponseEntity<List<Playlist>> getMyPlaylists(Authentication authentication) {
        User user = getCurrentUser(authentication);
        List<Playlist> playlists = playlistService.getUserPlaylists(user);
        return ResponseEntity.ok(playlists);
    }

    @PostMapping("/{playlistId}/tracks/{trackId}")
    public ResponseEntity<Playlist> addTrackToPlaylist(
            @PathVariable Long playlistId,
            @PathVariable Long trackId,
            Authentication authentication) {
        User user = getCurrentUser(authentication);
        Playlist playlist = playlistService.addTrackToPlaylist(playlistId, trackId, user);
        return ResponseEntity.ok(playlist);
    }

    @DeleteMapping("/{playlistId}/tracks/{trackId}")
    public ResponseEntity<Playlist> removeTrackFromPlaylist(
            @PathVariable Long playlistId,
            @PathVariable Long trackId,
            Authentication authentication) {
        User user = getCurrentUser(authentication);
        Playlist playlist = playlistService.removeTrackFromPlaylist(playlistId, trackId, user);
        return ResponseEntity.ok(playlist);
    }

    @GetMapping("/{playlistId}/tracks")
    public ResponseEntity<List<Track>> getPlaylistTracks(@PathVariable Long playlistId) {
        List<Track> tracks = playlistService.getPlaylistTracks(playlistId);
        return ResponseEntity.ok(tracks);
    }

    private User getCurrentUser(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = new User();
        user.setId(userDetails.getId());
        user.setUsername(userDetails.getUsername());
        return user;
    }
}