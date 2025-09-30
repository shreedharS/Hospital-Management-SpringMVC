package com.example.patientDoctorManagement.ManageTheAppli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.patientDoctorManagement.EntityCreation.Userregister;
import com.example.patientDoctorManagement.repositoryToStore.UserregisterRepository;

@Controller
public class PatientRegisterController {
    @Autowired
    private UserregisterRepository userregisterRepository;

    @GetMapping("/patientRegister")
    public String showPatientRegister() {
        return "patientRegister";
    }

    @PostMapping("/patientRegister")
    public String registerPatient(@RequestParam("fullName") String fullName,
                                  @RequestParam("email") String email,
                                  @RequestParam("password") String password,
                                  @RequestParam("confirmPassword") String confirmPassword,
                                  @RequestParam("mobile") String mobile,
                                  @RequestParam("gender") String gender,
                                  RedirectAttributes redirectAttributes) {
        Userregister user = new Userregister();
        user.setName(fullName);
        user.setEmail(email);
        user.setPassword(password);
        user.setConfirmPassword(confirmPassword);
        user.setGender(gender);
        try {
            user.setMobile(Long.parseLong(mobile));
        } catch (NumberFormatException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid mobile number format.");
            return "redirect:/patientRegister";
        }
        userregisterRepository.save(user);
        redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
        return "redirect:/patientLogin";
    }
}
