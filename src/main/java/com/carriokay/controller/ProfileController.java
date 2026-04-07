package com.carriokay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.carriokay.model.User;
import com.carriokay.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:5173")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public User uploadProfilePic(
            @RequestParam MultipartFile file,
            Authentication authentication) throws Exception {

        String email = authentication.getName();
        return profileService.updateProfilePic(email, file);
    }

    @GetMapping("/me")
    public User getProfile(Authentication authentication) {
        String email = authentication.getName();
        return profileService.getProfile(email);
    }
}