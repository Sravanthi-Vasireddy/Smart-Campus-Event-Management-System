package com.example.event.controller;

import java.time.LocalDate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.event.model.Event;
import com.example.event.model.Registration;
import com.example.event.model.User;
import com.example.event.service.EventService;
import com.example.event.service.RegistrationService;
import com.example.event.service.UserService;
import com.example.event.service.EmailService;
import com.example.event.OtpUtil;

import jakarta.servlet.http.HttpSession;

@Controller
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService regService;
    
    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    // ---------------- EVENT METHODS ----------------

    @GetMapping("/")
    public String home() {
        return "login";
    }
    
    @GetMapping("/home")
    public String viewEvents(Model model) {
    	model.addAttribute("events", eventService.getAllEvents());
        return "index";
    }

    @GetMapping("/add")
    public String addEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "add";
    }

    @PostMapping("/save")
    public String saveEvent(@ModelAttribute Event event,
                            RedirectAttributes redirectAttributes) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate eventDate = LocalDate.parse(event.getDate(), formatter);

        if (eventDate.isBefore(LocalDate.now())) {
            event.setStatus("Completed");
        } else {
            event.setStatus("Scheduled");
        }

        eventService.saveEvent(event);

        redirectAttributes.addFlashAttribute("message",
                "Event Added Successfully");

        return "redirect:/home";
    }
    @GetMapping("/delete/{id}")
    public String deleteEvent(@PathVariable int id) {
        eventService.deleteEvent(id);
        return "redirect:/home";
    }
    
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Working!";
    }

    // ---------------- REGISTRATION METHODS ----------------

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("reg", new Registration());
        return "register";
    }

    // 🔥 UPDATED REGISTER METHOD WITH OTP
    @PostMapping("/register")
    public String saveRegistration(@ModelAttribute Registration reg,
                                   HttpSession session) {

        // generate OTP
        String otp = OtpUtil.generateOtp();

        // store OTP and registration in session
        session.setAttribute("otp", otp);
        session.setAttribute("tempReg", reg);

        // send email
        emailService.sendOtp(reg.getEmail(), otp);

        return "verifyOtp";
    }

    // 🔥 OTP VERIFICATION
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String otp,
                            HttpSession session) {

        String savedOtp = (String) session.getAttribute("otp");
        Registration reg = (Registration) session.getAttribute("tempReg");

        if (otp.equals(savedOtp)) {

            regService.save(reg);

            emailService.sendEmail(
                    reg.getEmail(),
                    "You have successfully registered for the event."
            );

            return "success";

        } else {
            return "verifyOtp";
        }
    }

    @GetMapping("/registrations")
    public String viewRegs(Model model) {
        model.addAttribute("list", regService.getAll());
        return "registrations";
    }

    // ---------------- LOGIN & SIGNUP ----------------

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String registerUser(@ModelAttribute User user, Model model) {

        try {
            userService.register(user);
            System.out.println("User saved successfully");
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("message", "Database Error");
            return "signup";
        }

        try {
            emailService.sendEmail(
                    user.getEmail(),
                    "You have successfully registered in Smart Campus Event Management System."
            );
            System.out.println("Mail sent successfully");
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("message", "Mail Error");
            return "signup";
        }

        model.addAttribute("message", "Registered Successfully");
        return "login";
    }
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password) {

        User u = userService.login(username, password);

        if (u != null) {
            return "redirect:/home";
        } else {
            return "redirect:/login";
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    @GetMapping("/delete-registration/{id}")
    public String deleteRegistration(@PathVariable int id) {
        regService.deleteById(id);
        return "redirect:/registrations";
    }
}