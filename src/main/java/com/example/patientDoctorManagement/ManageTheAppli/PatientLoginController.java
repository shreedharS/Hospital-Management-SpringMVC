package com.example.patientDoctorManagement.ManageTheAppli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.patientDoctorManagement.UserDto.OtpDto;
import com.example.patientDoctorManagement.repositoryToStore.UserregisterRepository;
import com.example.patientDoctorManagement.EntityCreation.Userregister;

@Controller
public class PatientLoginController {
    @Autowired
    private UserregisterRepository userregisterRepository;
    @GetMapping("/patientLogin")
    public String showPatientLogin(Model model) {
        model.addAttribute("OtpDto", new OtpDto());
        return "patientLogin";
    }
    @PostMapping("/patientLogin")
    public String processPatientLogin(@RequestParam("email") String email,
                                      @RequestParam("password") String password,
                                      RedirectAttributes redirectAttributes) {
        Userregister user = userregisterRepository.findByEmailAndPassword(email, password);
        if (user != null) {
            return "PatientDashBoard";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials or user does not exist.");
            return "redirect:/patientLogin";
        }
    }
}
