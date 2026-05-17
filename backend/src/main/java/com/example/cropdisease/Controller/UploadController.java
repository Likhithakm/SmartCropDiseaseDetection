package com.example.cropdisease.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
public class UploadController {

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {

        try {

            // Absolute path
            String uploadPath = System.getProperty("user.dir") + "/uploads/";

            File uploadDir = new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String fileName = file.getOriginalFilename();

            File destinationFile = new File(uploadPath + fileName);

            file.transferTo(destinationFile);

            return "File uploaded successfully: " + fileName;

        } catch (IOException e) {

            e.printStackTrace();

            return "File upload failed!";
        }
    }
}