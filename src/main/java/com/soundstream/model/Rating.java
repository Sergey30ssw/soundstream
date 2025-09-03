package com.soundstream.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ratings", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "track_id"})
})
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rating_value")
    private Integer ratingValue; // 1-5

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "track_id")
    private Track track;

    public Rating() {}

    public Rating(Integer ratingValue, User user, Track track) {
        this.ratingValue = ratingValue;
        this.user = user;
        this.track = track;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getRatingValue() { return ratingValue; }
    public void setRatingValue(Integer ratingValue) { this.ratingValue = ratingValue; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Track getTrack() { return track; }
    public void setTrack(Track track) { this.track = track; }
}