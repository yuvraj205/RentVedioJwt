package com.crio.RentVideo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.RentVideo.model.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long>{
	 List<Rental> findByUser_IdAndReturnedAtIsNull(Long userId);
	    long countByUser_IdAndReturnedAtIsNull(Long userId);
	    Optional<Rental> findByVideo_IdAndReturnedAtIsNull(Long videoId);
	    
	    List<Rental> findByUser_EmailAndReturnedAtIsNull(String email);
	    
	    List<Rental> findByUser_Email(String email);
	    List<Rental> findAll();
	    List<Rental> findByReturnedAtIsNull();
}
