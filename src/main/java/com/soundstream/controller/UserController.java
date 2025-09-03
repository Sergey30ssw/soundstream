package com.soundstream.controller;

import com.soundstream.dto.UserProfileDto;
import com.soundstream.model.User;
import com.soundstream.security.services.UserDetailsImpl;
import com.soundstream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserProfileDto> getUserProfile(@PathVariable Long userId, Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        UserProfileDto profile = userService.getUserProfile(userId, currentUser);
        return ResponseEntity.ok(profile);
    }

    @PostMapping("/{userId}/follow")
    public ResponseEntity<String> followUser(@PathVariable Long userId, Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        userService.followUser(userId, currentUser);
        return ResponseEntity.ok("Successfully followed user");
    }

    @PostMapping("/{userId}/unfollow")
    public ResponseEntity<String> unfollowUser(@PathVariable Long userId, Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        userService.unfollowUser(userId, currentUser);
        return ResponseEntity.ok("Successfully unfollowed user");
    }

    @GetMapping("/{userId}/is-following")
    public ResponseEntity<Boolean> isFollowing(@PathVariable Long userId, Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        boolean isFollowing = userService.isFollowing(userId, currentUser);
        return ResponseEntity.ok(isFollowing);
    }

    private User getCurrentUser(Authentication authentication) {
        if (authentication == null) {
            return null;
        }
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = new User();
        user.setId(userDetails.getId());
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        return user;
    }
}