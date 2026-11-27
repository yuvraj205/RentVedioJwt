package com.crio.RentVideo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.RentVideo.model.Video;
import com.crio.RentVideo.service.VideoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {
	private final VideoService videoService;

    @GetMapping
    public ResponseEntity<List<Video>> getAvailableVideos() {

        List<Video> videos =
                videoService.getAvailableVideos();

        return ResponseEntity.ok(videos);
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Video> createVideo(
            @RequestBody Video video) {

        Video savedVideo =
                videoService.createVideo(video);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedVideo);
    }

 
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Video> updateVideo(
            @PathVariable Long id,
            @RequestBody Video video) {

        Video updatedVideo =
                videoService.updateVideo(id, video);

        return ResponseEntity.ok(updatedVideo);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVideo(
            @PathVariable Long id) {

        videoService.deleteVideo(id);

        return ResponseEntity.noContent().build();
    }
}
