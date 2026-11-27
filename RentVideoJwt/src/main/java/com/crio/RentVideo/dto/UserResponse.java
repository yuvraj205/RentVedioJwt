package com.crio.RentVideo.dto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import com.crio.RentVideo.model.Role;

import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
	
	    private Long id;

	    private String email;

	    private String firstName;

	    private String lastName;

	    private Role role;


}
