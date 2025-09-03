package com.soundstream.dto;

import java.util.List;

public class PlaylistDto {
    private Long id;
    private String name;
    private String description;
    private Long userId;
    private String username;
    private List<TrackDto> tracks;
    private Integer trackCount;

    public PlaylistDto() {}

    public PlaylistDto(Long id, String name, String description, Long userId, String username) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.userId = userId;
        this.username = username;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public List<TrackDto> getTracks() { return tracks; }
    public void setTracks(List<TrackDto> tracks) { this.tracks = tracks; }
    public Integer getTrackCount() { return trackCount; }
    public void setTrackCount(Integer trackCount) { this.trackCount = trackCount; }
}