package com.soundstream.service;

import com.soundstream.model.Track;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TrackService {
    Track saveTrack(MultipartFile file, String title, String artist, String genre);
    Resource loadTrackAsResource(Long trackId);
    List<Track> searchTracks(String query);
    List<Track> getAllTracks();
    Track getTrackById(Long id);
}