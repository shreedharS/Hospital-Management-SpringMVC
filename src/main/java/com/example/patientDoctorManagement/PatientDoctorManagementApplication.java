package com.example.patientDoctorManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.patientDoctorManagement.EntityCreation.Userregister;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@SpringBootApplication
public class PatientDoctorManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(PatientDoctorManagementApplication.class, args);
	}

}
