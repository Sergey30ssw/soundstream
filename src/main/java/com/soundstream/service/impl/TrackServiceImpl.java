package com.soundstream.service.impl;

import com.soundstream.model.Track;
import com.soundstream.repository.TrackRepository;
import com.soundstream.service.FileStorageService;
import com.soundstream.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
public class TrackServiceImpl implements TrackService {

    @Autowired
    private TrackRepository trackRepository;

    @Autowired
    private FileStorageService storageService;

    @Override
    public Track saveTrack(MultipartFile file, String title, String artist, String genre) {
        try {
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            storageService.save(file, filename);

            // Для простоты, установим фиксированную длительность
            Long duration = 180L; // 3 минуты

            Track track = new Track(title, artist, genre, filename, duration);
            return trackRepository.save(track);
        } catch (Exception e) {
            throw new RuntimeException("Could not store the track. Error: " + e.getMessage());
        }
    }

    @Override
    public Resource loadTrackAsResource(Long trackId) {
        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found with id: " + trackId));
        return storageService.load(track.getFilePath());
    }

    @Override
    public List<Track> searchTracks(String query) {
        return trackRepository.searchTracks(query);
    }

    @Override
    public List<Track> getAllTracks() {
        return trackRepository.findAllByOrderByUploadDateDesc();
    }

    @Override
    public Track getTrackById(Long id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track not found with id: " + id));
    }
}