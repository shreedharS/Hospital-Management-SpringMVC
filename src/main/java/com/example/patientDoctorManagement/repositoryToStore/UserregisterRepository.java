	// Find patient by name and password
package com.example.patientDoctorManagement.repositoryToStore;

import com.example.patientDoctorManagement.EntityCreation.Userregister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserregisterRepository extends JpaRepository<Userregister, Long> {
		// Find patient by name and password
		Userregister findByEmailAndPassword(String email, String password);
   
}
