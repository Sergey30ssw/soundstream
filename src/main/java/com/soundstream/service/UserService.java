package com.soundstream.service;

import com.soundstream.model.User;
import com.soundstream.dto.UserProfileDto;

public interface UserService {
    UserProfileDto getUserProfile(Long userId, User currentUser);
    void followUser(Long targetUserId, User currentUser);
    void unfollowUser(Long targetUserId, User currentUser);
    boolean isFollowing(Long targetUserId, User currentUser);
}