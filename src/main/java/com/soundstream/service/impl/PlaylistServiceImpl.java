package com.soundstream.service.impl;

import com.soundstream.model.Playlist;
import com.soundstream.model.Track;
import com.soundstream.model.User;
import com.soundstream.repository.PlaylistRepository;
import com.soundstream.repository.TrackRepository;
import com.soundstream.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private TrackRepository trackRepository;

    @Override
    public Playlist createPlaylist(String name, String description, User user) {
        Playlist playlist = new Playlist(name, description, user);
        return playlistRepository.save(playlist);
    }

    @Override
    public Playlist updatePlaylist(Long playlistId, String name, String description, User user) {
        Playlist playlist = getPlaylistById(playlistId);
        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not the owner of this playlist");
        }
        playlist.setName(name);
        playlist.setDescription(description);
        return playlistRepository.save(playlist);
    }

    @Override
    public void deletePlaylist(Long playlistId, User user) {
        Playlist playlist = getPlaylistById(playlistId);
        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not the owner of this playlist");
        }
        playlistRepository.delete(playlist);
    }

    @Override
    public Playlist getPlaylistById(Long playlistId) {
        return playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found with id: " + playlistId));
    }

    @Override
    public List<Playlist> getUserPlaylists(User user) {
        return playlistRepository.findByUser(user);
    }

    @Override
    public List<Playlist> getUserPlaylists(Long userId) {
        return playlistRepository.findByUserId(userId);
    }

    @Override
    public Playlist addTrackToPlaylist(Long playlistId, Long trackId, User user) {
        Playlist playlist = getPlaylistById(playlistId);
        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not the owner of this playlist");
        }

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found with id: " + trackId));

        if (!playlist.getTracks().contains(track)) {
            playlist.getTracks().add(track);
            return playlistRepository.save(playlist);
        }
        return playlist;
    }

    @Override
    public Playlist removeTrackFromPlaylist(Long playlistId, Long trackId, User user) {
        Playlist playlist = getPlaylistById(playlistId);
        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not the owner of this playlist");
        }

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found with id: " + trackId));

        playlist.getTracks().remove(track);
        return playlistRepository.save(playlist);
    }

    @Override
    public List<Track> getPlaylistTracks(Long playlistId) {
        Playlist playlist = getPlaylistById(playlistId);
        return playlist.getTracks();
    }

    @Override
    public boolean isPlaylistOwner(Long playlistId, User user) {
        Playlist playlist = getPlaylistById(playlistId);
        return playlist.getUser().getId().equals(user.getId());
    }
}