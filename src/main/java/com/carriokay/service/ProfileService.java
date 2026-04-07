package com.carriokay.service;

import org.springframework.web.multipart.MultipartFile;
import com.carriokay.model.User;

public interface ProfileService {

    User updateProfilePic(String email, MultipartFile file) throws Exception;

    User getProfile(String email);
}