package com.example.patientDoctorManagement.ManageTheAppli;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.patientDoctorManagement.EntityCreation.Userregister;

import ch.qos.logback.core.model.Model;
import jakarta.validation.Valid;

public class UserRegister {

	
	
	@PostMapping("/register")
	public String registerUser(@Valid @ModelAttribute("userDto") Userregister userDto,
	        BindingResult result,
	        Model model) {

	    if (result.hasErrors()) {
	        return "PatientRegister"; // return to form with errors
	    }

	    // password confirmation check
	    if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
	        result.rejectValue("confirmPassword", "error.confirmPassword", "Passwords do not match");
	        return "register";
	    }

	    // save user ...
	    return "redirect:/login";
	}

}
