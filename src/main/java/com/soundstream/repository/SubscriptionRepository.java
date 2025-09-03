package com.soundstream.repository;

import com.soundstream.model.Subscription;
import com.soundstream.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findBySubscriberAndTargetUser(User subscriber, User targetUser);
    List<Subscription> findBySubscriber(User subscriber);
    List<Subscription> findByTargetUser(User targetUser);

    @Query("SELECT COUNT(s) FROM Subscription s WHERE s.targetUser.id = :userId")
    Long countFollowers(@Param("userId") Long userId);

    @Query("SELECT COUNT(s) FROM Subscription s WHERE s.subscriber.id = :userId")
    Long countFollowing(@Param("userId") Long userId);

    Boolean existsBySubscriberIdAndTargetUserId(Long subscriberId, Long targetUserId);
}