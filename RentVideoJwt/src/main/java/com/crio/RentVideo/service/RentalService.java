package com.crio.RentVideo.service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crio.RentVideo.model.AppUser;
import com.crio.RentVideo.model.Rental;
import com.crio.RentVideo.model.Video;
import com.crio.RentVideo.repository.RentalRepository;
import com.crio.RentVideo.repository.UserRepository;
import com.crio.RentVideo.repository.VideoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RentalService {
	private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

   
    @Transactional
    public Rental rentVideo(Long videoId, String email) {

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NoSuchElementException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Video not found with ID: " + videoId));


        if (!video.isAvailable()) {
            throw new IllegalStateException(
                    "Video is currently unavailable");
        }

       
        long activeRentals =
                rentalRepository.countByUser_IdAndReturnedAtIsNull(
                        user.getId());

        if (activeRentals >= 2) {
            throw new IllegalStateException(
                    "A customer can have at most two active rentals");
        }

     
        Rental rental = new Rental();
        rental.setUser(user);
        rental.setVideo(video);
        rental.setRentedAt(LocalDateTime.now());
        rental.setReturnedAt(null);

        
        video.setAvailable(false);
        videoRepository.save(video);

        return rentalRepository.save(rental);
    }

   
    @Transactional
    public Rental returnVideo(Long videoId, String email) {

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NoSuchElementException("User not found"));

        List<Rental> activeRentals =
                rentalRepository.findByUser_IdAndReturnedAtIsNull(
                        user.getId());

        Rental rental = activeRentals.stream()
                .filter(item ->
                        item.getVideo().getId().equals(videoId))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Active rental not found for video ID: "
                                        + videoId));

       
        rental.setReturnedAt(LocalDateTime.now());

       
        Video video = rental.getVideo();
        video.setAvailable(true);
        videoRepository.save(video);

        return rentalRepository.save(rental);
}
    
    
    public List<Rental> getMyActiveRentals(String email) {

        return rentalRepository
                .findByUser_EmailAndReturnedAtIsNull(email);
    }
    
    public List<Rental> getMyRentalHistory(String email) {

        return rentalRepository.findByUser_Email(email);
    }
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }
    public List<Rental> getAllActiveRentals() {
        return rentalRepository.findByReturnedAtIsNull();
    }
    
    
}
