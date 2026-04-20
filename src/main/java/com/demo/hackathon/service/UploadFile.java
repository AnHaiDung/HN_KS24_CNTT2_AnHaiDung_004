package com.demo.hackathon.service;

import org.springframework.web.multipart.MultipartFile;

public interface UploadFile {
    String uploadToLocal(MultipartFile file);
}
