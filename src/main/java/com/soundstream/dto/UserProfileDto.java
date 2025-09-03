package com.soundstream.dto;

import java.util.List;

public class UserProfileDto {
    private Long id;
    private String username;
    private String email;
    private Integer followersCount;
    private Integer followingCount;
    private Integer playlistsCount;
    private List<PlaylistDto> publicPlaylists;
    private Boolean isFollowing;

    public UserProfileDto() {}

    public UserProfileDto(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getFollowersCount() { return followersCount; }
    public void setFollowersCount(Integer followersCount) { this.followersCount = followersCount; }
    public Integer getFollowingCount() { return followingCount; }
    public void setFollowingCount(Integer followingCount) { this.followingCount = followingCount; }
    public Integer getPlaylistsCount() { return playlistsCount; }
    public void setPlaylistsCount(Integer playlistsCount) { this.playlistsCount = playlistsCount; }
    public List<PlaylistDto> getPublicPlaylists() { return publicPlaylists; }
    public void setPublicPlaylists(List<PlaylistDto> publicPlaylists) { this.publicPlaylists = publicPlaylists; }
    public Boolean getIsFollowing() { return isFollowing; }
    public void setIsFollowing(Boolean following) { isFollowing = following; }
}