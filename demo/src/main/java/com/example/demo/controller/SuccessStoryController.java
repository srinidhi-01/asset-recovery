package com.example.demo.controller;

import com.example.demo.model.SuccessStory;
import com.example.demo.repository.SuccessStoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/stories")
@CrossOrigin(origins = "*")
public class SuccessStoryController {

    @Autowired
    private SuccessStoryRepository repo;

    // GET ALL STORIES
    @GetMapping
    public Iterable<SuccessStory> getStories() {
        return repo.findAll();
    }

    // ADD STORY
    @PostMapping
    public SuccessStory addStory(
            @RequestParam("description") String description,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) throws IOException {

        String imageName = null;

        if (image != null && !image.isEmpty()) {

            String uploadDir = "uploads/";
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            imageName = System.currentTimeMillis() + "_" + image.getOriginalFilename();

            Files.copy(
                    image.getInputStream(),
                    uploadPath.resolve(imageName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

        SuccessStory story = new SuccessStory(description, imageName);

        return repo.save(story);
    }
}
