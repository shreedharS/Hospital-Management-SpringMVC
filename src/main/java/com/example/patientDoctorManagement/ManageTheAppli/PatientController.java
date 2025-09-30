package com.example.patientDoctorManagement.ManageTheAppli;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import com.example.patientDoctorManagement.EntityCreation.Userregister;
import com.example.patientDoctorManagement.UserDto.OtpDto;




@Controller
public class PatientController {
	@org.springframework.web.bind.annotation.PostMapping("/admin/processAppointment")
	public String processAppointment(@org.springframework.web.bind.annotation.RequestParam("id") Long id,
									 @org.springframework.web.bind.annotation.RequestParam("disease") String disease,
									 @org.springframework.web.bind.annotation.RequestParam("prescription") String prescription,
									 org.springframework.ui.Model model) {
		com.example.patientDoctorManagement.EntityCreation.Userregister user = userregisterRepository.findById(id).orElse(null);
		if (user != null) {
			user.setSymptoms(disease);
			// Save prescription if you have a field for it, or extend Userregister
			// Calculate bill: doctor charge + (medicine charges when implemented)
			int doctorCharge = 1000;
			// TODO: Add medicine charges when medicine selection is implemented
			int totalBill = doctorCharge;
			user.setBillDue(totalBill);
			userregisterRepository.save(user);
		}
		model.addAttribute("user", user);
		model.addAttribute("billDue", user != null ? user.getBillDue() : null);
		return "redirect:/Patient/DashBoard/Bill?id=" + id;
	}
	@org.springframework.web.bind.annotation.GetMapping("/admin/attend")
	public String attendAppointment(@org.springframework.web.bind.annotation.RequestParam("id") Long id,
									@org.springframework.web.bind.annotation.RequestParam(value = "disease", required = false) String disease,
									org.springframework.ui.Model model) {
		com.example.patientDoctorManagement.EntityCreation.Userregister user = userregisterRepository.findById(id).orElse(null);
		model.addAttribute("user", user);
		String prescription = "";
		if (disease == null && user != null) {
			disease = user.getSymptoms();
		}
		if (disease != null) {
			String s = disease.toLowerCase();
			if (s.contains("fever")) {
				prescription = "Paracetamol 500mg twice a day";
			} else if (s.contains("cold")) {
				prescription = "Cetirizine 10mg once a day";
			} else if (s.contains("headache")) {
				prescription = "Ibuprofen 400mg as needed";
			} else if (s.contains("cough")) {
				prescription = "Cough syrup 10ml twice a day";
			} else if (s.contains("diarrhea")) {
				prescription = "ORS solution and Loperamide 2mg if needed";
			} else if (s.contains("vomiting")) {
				prescription = "Ondansetron 4mg as needed";
			} else if (s.contains("sore throat")) {
				prescription = "Salt water gargle and lozenges";
			} else if (s.contains("body pain") || s.contains("body ache")) {
				prescription = "Paracetamol 500mg as needed";
			} else if (s.contains("allergy")) {
				prescription = "Antihistamine (Loratadine 10mg) once a day";
			} else if (s.contains("stomach pain")) {
				prescription = "Pantoprazole 40mg once a day";
			} else {
				prescription = "Consult your doctor for a specific prescription.";
			}
		}
		model.addAttribute("prescription", prescription);
		// TODO: Add medicine list from admin (when implemented)
		// model.addAttribute("medicines", medicineRepository.findAll());
		return "AttendAppointment.html";
	}
	@org.springframework.web.bind.annotation.PostMapping("/generateBill")
	public String generateBill(@org.springframework.web.bind.annotation.RequestParam(value = "medicines", required = false) String medicines,
							   org.springframework.ui.Model model) {
		int doctorCharge = 1000;
		int medicineTotal = 0;
		java.util.List<String> medicineList = new java.util.ArrayList<>();
		if (medicines != null && !medicines.trim().isEmpty()) {
			String[] items = medicines.split(",");
			for (String item : items) {
				String[] parts = item.split(":");
				if (parts.length == 2) {
					String name = parts[0].trim();
					int price = 0;
					try { price = Integer.parseInt(parts[1].trim()); } catch (Exception e) { price = 0; }
					medicineTotal += price;
					medicineList.add(name + ": ₹" + price);
				}
			}
		}
		int totalBill = doctorCharge + medicineTotal;
		model.addAttribute("medicineList", medicineList);
		model.addAttribute("totalBill", totalBill);
		return "Bill.html";
	}
	@org.springframework.web.bind.annotation.PostMapping("/getPrescription")
	public String getPrescription(@org.springframework.web.bind.annotation.RequestParam("symptoms") String symptoms,
								  org.springframework.ui.Model model) {

		String s = symptoms.toLowerCase();
		String prescription;
		if (s.contains("fever")) {
			prescription = "Paracetamol 500mg twice a day";
		} else if (s.contains("cold")) {
			prescription = "Cetirizine 10mg once a day";
		} else if (s.contains("headache")) {
			prescription = "Ibuprofen 400mg as needed";
		} else if (s.contains("cough")) {
			prescription = "Cough syrup 10ml twice a day";
		} else if (s.contains("diarrhea")) {
			prescription = "ORS solution and Loperamide 2mg if needed";
		} else if (s.contains("vomiting")) {
			prescription = "Ondansetron 4mg as needed";
		} else if (s.contains("sore throat")) {
			prescription = "Salt water gargle and lozenges";
		} else if (s.contains("body pain") || s.contains("body ache")) {
			prescription = "Paracetamol 500mg as needed";
		} else if (s.contains("allergy")) {
			prescription = "Antihistamine (Loratadine 10mg) once a day";
		} else if (s.contains("stomach pain")) {
			prescription = "Pantoprazole 40mg once a day";
		} else {
			prescription = "Consult your doctor for a specific prescription.";
		}
		model.addAttribute("prescription", prescription);
		return "Prescription.html";
	}
	@org.springframework.web.bind.annotation.GetMapping("/Hospital/DashBoard/Appointments")
	public String showAllAppointments(org.springframework.ui.Model model) {
		java.util.List<com.example.patientDoctorManagement.EntityCreation.Userregister> appointments = userregisterRepository.findAll();
		// Filter only those with appointmentDate set
		java.util.List<com.example.patientDoctorManagement.EntityCreation.Userregister> filtered = new java.util.ArrayList<>();
		for (com.example.patientDoctorManagement.EntityCreation.Userregister u : appointments) {
			if (u.getAppointmentDate() != null) filtered.add(u);
		}
		model.addAttribute("appointments", filtered);
		return "AllAppointments.html";
	}
	@org.springframework.web.bind.annotation.PostMapping("/submitAppointment")
	public String submitAppointment(
			@org.springframework.web.bind.annotation.RequestParam("name") String name,
			@org.springframework.web.bind.annotation.RequestParam("email") String email,
			@org.springframework.web.bind.annotation.RequestParam("gender") String gender,
			@org.springframework.web.bind.annotation.RequestParam("dob") String dob,
			@org.springframework.web.bind.annotation.RequestParam("symptoms") String symptoms,
			@org.springframework.web.bind.annotation.RequestParam("contact") String contact,
			org.springframework.ui.Model model) {
		com.example.patientDoctorManagement.EntityCreation.Userregister user = new com.example.patientDoctorManagement.EntityCreation.Userregister();
		user.setName(name);
		user.setEmail(email);
		user.setGender(gender);
		user.setMobile(Long.valueOf(contact));
		user.setAppointmentDate(java.time.LocalDate.parse(dob));
		// Optionally set other fields (symptoms, etc.) if you add them to the entity
		userregisterRepository.save(user);
		model.addAttribute("user", user);
		return "AppointmentSuccess.html";
	}
	private final com.example.patientDoctorManagement.repositoryToStore.UserregisterRepository userregisterRepository;

	public PatientController(com.example.patientDoctorManagement.repositoryToStore.UserregisterRepository userregisterRepository) {
		this.userregisterRepository = userregisterRepository;
	}
	@GetMapping("/")
	public String HomePage() {
		return "Home";
	}
	@GetMapping("/Patient/login")
	public String showRegister(Model model) {
	    model.addAttribute("userDto", new Userregister());
	    return "patientLogin.html"; 
	}
	@GetMapping("/Patient/register")
	public String showOtpRegister(Model model) {
	    model.addAttribute("otpDto", new OtpDto());
	    return "patientRegister.html";  
	}

	@GetMapping("/Patient/DashBoard")
    public String PatientDashBoard() {
	return "PatientDashBoard.html";
    }
	@GetMapping("/Patient/DashBoard/BookAppointment")
	public String PatientAppointment() {
		return "PatientAppointment.html";
		
	}
	@GetMapping("/Patient/DashBoard/ViewAppointment")
	public String ViewAppointment(Model model) {
		java.util.List<com.example.patientDoctorManagement.EntityCreation.Userregister> appointments = userregisterRepository.findAll();
		// Filter only those with appointmentDate set
		java.util.List<com.example.patientDoctorManagement.EntityCreation.Userregister> filtered = new java.util.ArrayList<>();
		for (com.example.patientDoctorManagement.EntityCreation.Userregister u : appointments) {
			if (u.getAppointmentDate() != null) filtered.add(u);
		}
		model.addAttribute("appointments", filtered);
		return "ViewAppointment.html";
	}
	@GetMapping("/Patient/DashBoard/Prescription")
	public String Prescription() {
		return "Prescription.html";
	}
	@GetMapping("/Patient/DashBoard/Bill")
	public String Bill() {
		return "Bill.html";
	}
}
