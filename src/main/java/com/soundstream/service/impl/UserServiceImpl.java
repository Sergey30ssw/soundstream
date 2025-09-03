package com.soundstream.service.impl;

import com.soundstream.dto.UserProfileDto;
import com.soundstream.model.Subscription;
import com.soundstream.model.User;
import com.soundstream.repository.PlaylistRepository;
import com.soundstream.repository.SubscriptionRepository;
import com.soundstream.repository.UserRepository;
import com.soundstream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private PlaylistRepository playlistRepository;

    @Override
    public UserProfileDto getUserProfile(Long userId, User currentUser) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        UserProfileDto profileDto = new UserProfileDto();
        profileDto.setId(user.getId());
        profileDto.setUsername(user.getUsername());
        profileDto.setEmail(user.getEmail());

        // Count followers and following
        profileDto.setFollowersCount(subscriptionRepository.countFollowers(userId).intValue());
        profileDto.setFollowingCount(subscriptionRepository.countFollowing(userId).intValue());

        // Count playlists
        profileDto.setPlaylistsCount(playlistRepository.findByUserId(userId).size());

        // Check if current user is following this user
        if (currentUser != null) {
            profileDto.setIsFollowing(
                    subscriptionRepository.existsBySubscriberIdAndTargetUserId(currentUser.getId(), userId)
            );
        }

        return profileDto;
    }

    @Override
    public void followUser(Long targetUserId, User currentUser) {
        if (currentUser.getId().equals(targetUserId)) {
            throw new RuntimeException("You cannot follow yourself");
        }

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + targetUserId));

        if (subscriptionRepository.existsBySubscriberIdAndTargetUserId(currentUser.getId(), targetUserId)) {
            throw new RuntimeException("You are already following this user");
        }

        Subscription subscription = new Subscription(currentUser, targetUser);
        subscriptionRepository.save(subscription);
    }

    @Override
    public void unfollowUser(Long targetUserId, User currentUser) {
        Subscription subscription = subscriptionRepository
                .findBySubscriberAndTargetUser(currentUser,
                        userRepository.findById(targetUserId)
                                .orElseThrow(() -> new RuntimeException("User not found with id: " + targetUserId)))
                .orElseThrow(() -> new RuntimeException("You are not following this user"));

        subscriptionRepository.delete(subscription);
    }

    @Override
    public boolean isFollowing(Long targetUserId, User currentUser) {
        return subscriptionRepository.existsBySubscriberIdAndTargetUserId(currentUser.getId(), targetUserId);
    }
}
