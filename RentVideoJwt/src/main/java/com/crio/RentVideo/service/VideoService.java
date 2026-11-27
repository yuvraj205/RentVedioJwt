package com.crio.RentVideo.service;

import java.util.List;
import java.util.NoSuchElementException;


import org.springframework.stereotype.Service;

import com.crio.RentVideo.model.Video;
import com.crio.RentVideo.repository.VideoRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class VideoService {
	
    private final VideoRepository videoRepository;

    
    public List<Video> getAvailableVideos() {
        return videoRepository.findByAvailableTrue();
    }

    
    public Video createVideo(Video video) {
   
        video.setAvailable(true);

        return videoRepository.save(video);
    }

    
    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Video not found with ID: " + id));
    }

    
    @Transactional
    public Video updateVideo(Long id, Video request) {

        Video existingVideo = getVideoById(id);

        existingVideo.setTitle(request.getTitle());
        existingVideo.setDirector(request.getDirector());
        existingVideo.setGenre(request.getGenre());
        existingVideo.setAvailable(request.isAvailable());

        return videoRepository.save(existingVideo);
    }

    // Delete a video
    public void deleteVideo(Long id) {

        Video video = getVideoById(id);

        videoRepository.delete(video);
    }
}
