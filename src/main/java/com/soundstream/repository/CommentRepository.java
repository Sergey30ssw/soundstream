package com.soundstream.repository;

import com.soundstream.model.Comment;
import com.soundstream.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTrackOrderByCreatedAtDesc(Track track);
    List<Comment> findByTrackIdOrderByCreatedAtDesc(Long trackId);
    Long countByTrack(Track track);
}