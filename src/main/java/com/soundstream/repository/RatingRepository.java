package com.soundstream.repository;

import com.soundstream.model.Rating;
import com.soundstream.model.Track;
import com.soundstream.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserAndTrack(User user, Track track);
    List<Rating> findByTrack(Track track);

    @Query("SELECT AVG(r.ratingValue) FROM Rating r WHERE r.track.id = :trackId")
    Double findAverageRatingByTrackId(@Param("trackId") Long trackId);

    @Query("SELECT COUNT(r) FROM Rating r WHERE r.track.id = :trackId")
    Long countByTrackId(@Param("trackId") Long trackId);
}