package com.soundstream.service;

import com.soundstream.model.Playlist;
import com.soundstream.model.Track;
import com.soundstream.model.User;

import java.util.List;

public interface PlaylistService {
    Playlist createPlaylist(String name, String description, User user);
    Playlist updatePlaylist(Long playlistId, String name, String description, User user);
    void deletePlaylist(Long playlistId, User user);
    Playlist getPlaylistById(Long playlistId);
    List<Playlist> getUserPlaylists(User user);
    List<Playlist> getUserPlaylists(Long userId);
    Playlist addTrackToPlaylist(Long playlistId, Long trackId, User user);
    Playlist removeTrackFromPlaylist(Long playlistId, Long trackId, User user);
    List<Track> getPlaylistTracks(Long playlistId);
    boolean isPlaylistOwner(Long playlistId, User user);
}