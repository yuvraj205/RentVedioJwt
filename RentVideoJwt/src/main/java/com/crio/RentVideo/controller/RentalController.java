package com.crio.RentVideo.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.RentVideo.dto.RentalResponse;
import com.crio.RentVideo.model.Rental;
import com.crio.RentVideo.service.RentalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RentalController {
	private final RentalService rentalService;

    @PostMapping("/videos/{videoId}/rent")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<RentalResponse> rentVideo(
            @PathVariable Long videoId,
            Authentication authentication) {

        Rental rental = rentalService.rentVideo(
                videoId,
                authentication.getName()
        );

        RentalResponse response = convertToResponse(rental);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/books/{videoId}/return")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<RentalResponse> returnVideo(
            @PathVariable Long videoId,
            Authentication authentication) {

        Rental rental = rentalService.returnVideo(
                videoId,
                authentication.getName()
        );

        RentalResponse response = convertToResponse(rental);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/rentals/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<RentalResponse>> getMyActiveRentals(
            Authentication authentication) {

        List<Rental> rentals = rentalService
                .getMyActiveRentals(authentication.getName());

        List<RentalResponse> responses = rentals.stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/rentals/history")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<RentalResponse>> getMyRentalHistory(
            Authentication authentication) {

        List<Rental> rentals = rentalService
                .getMyRentalHistory(authentication.getName());

        List<RentalResponse> responses = rentals.stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/rentals")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RentalResponse>> getAllRentals() {

        List<Rental> rentals = rentalService.getAllRentals();

        List<RentalResponse> responses = rentals.stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
    @GetMapping("/rentals/active")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RentalResponse>> getAllActiveRentals() {

        List<Rental> rentals = rentalService.getAllActiveRentals();

        List<RentalResponse> responses = rentals.stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
    private RentalResponse convertToResponse(Rental rental) {

        String status = rental.getReturnedAt() == null
                ? "ACTIVE"
                : "RETURNED";

        return new RentalResponse(
                rental.getId(),
                rental.getVideo().getId(),
                rental.getVideo().getTitle(),
                rental.getRentedAt(),
                rental.getReturnedAt(),
                status
        );
    }
    
    
}
