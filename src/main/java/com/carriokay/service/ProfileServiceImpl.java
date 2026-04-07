package com.carriokay.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.carriokay.model.User;
import com.carriokay.repository.UserRepository;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private UserRepository userRepository;

    private final String uploadDir = System.getProperty("user.dir") + "/uploads/";

    @Override
    public User updateProfilePic(String email, MultipartFile file) throws Exception {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // create folder if not exists
        Files.createDirectories(Paths.get(uploadDir));

        // unique filename
        String original = file.getOriginalFilename();

        String safeName = (original != null ? original : "file")
                .replaceAll("\\s+", "_")
                .replaceAll("[^a-zA-Z0-9._-]", "");

        String fileName = System.currentTimeMillis() + "_" + safeName;

        // save file
        Path path = Paths.get(uploadDir + fileName);
        Files.write(path, file.getBytes());

        // update existing user
        user.setProfileImage("/uploads/" + fileName);

        return userRepository.save(user);
    }

    @Override
    public User getProfile(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}