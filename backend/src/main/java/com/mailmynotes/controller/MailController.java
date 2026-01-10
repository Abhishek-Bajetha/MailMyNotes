package com.mailmynotes.controller;

import com.mailmynotes.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class MailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/popup")
    public String showPopup(@RequestParam(name = "url", required = false, defaultValue = "") String url, Model model) {
        model.addAttribute("currentUrl", url);
        return "popup";
    }

    @PostMapping("/send")
    public String sendEmail(
            @RequestParam("email") String email,
            @RequestParam("notes") String notes,
            @RequestParam("url") String url,
            @RequestParam(value = "files", required = false) List<MultipartFile> files,
            Model model) {

        // Simple Server-side Validation
        if (files != null && files.size() > 3) {
            model.addAttribute("error", "Maximum 3 files allowed.");
            model.addAttribute("currentUrl", url);
            return "popup"; // return to form with error
        }

        // Word count check (approximate)
        if (notes != null && notes.split("\\s+").length > 250) { // giving a buffer over 200
            model.addAttribute("error", "Note exceeds word limit.");
            model.addAttribute("currentUrl", url);
            return "popup";
        }

        try {
            emailService.sendEmail(email, notes, url, files);
            return "result";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Error sending email: " + e.getMessage());
            model.addAttribute("currentUrl", url);
            return "popup";
        }
    }
}
