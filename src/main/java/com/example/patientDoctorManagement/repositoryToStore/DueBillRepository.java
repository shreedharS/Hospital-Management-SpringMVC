package com.example.patientDoctorManagement.repositoryToStore;

import com.example.patientDoctorManagement.EntityCreation.DueBill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DueBillRepository extends JpaRepository<DueBill, Long> {
}
