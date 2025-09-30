package com.example.patientDoctorManagement.ManageTheAppli;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.patientDoctorManagement.EntityCreation.Userregister;
import com.example.patientDoctorManagement.repositoryToStore.UserregisterRepository;

@Controller
public class DoctorStaff {
	@Autowired
	UserregisterRepository UserregisterRepository;
  @GetMapping("/Hospital/DashBoard")
	public String HospitalDashBoard() {
		return "HospitalDashBoard.html";
	}
  @GetMapping("/Hospital/DashBoard/AllPatients")
  public String AllPatients(ModelMap map) {
	  List<Userregister>Patients=UserregisterRepository.findAll();
	  System.out.println("Patients found: " + Patients.size());
	  map.addAttribute("Patients", Patients);
	  return "AllPatients";
  }
  @GetMapping("/Hospital/DashBoard/SetAppointment/{id}")
  public String setAppointmentForm(@PathVariable Long id, ModelMap model) {
      Userregister patient = UserregisterRepository.findById(id).orElseThrow();
      model.addAttribute("patient", patient);
      return "SetAppointment";
  }
  @PostMapping("/Hospital/DashBoard/SetAppointment")
  public String saveAppointment(@RequestParam Long id,
                                @RequestParam String appointmentDate) {
      Userregister patient = UserregisterRepository.findById(id).orElseThrow();
      patient.setAppointmentDate(LocalDate.parse(appointmentDate)); 
      UserregisterRepository.save(patient);
      return "redirect:/Hospital/DashBoard/AllPatients";
  }
}
