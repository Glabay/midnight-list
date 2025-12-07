package dev.glabay.midnight_list.controller;

import dev.glabay.midnight_list.dto.RegisterForm;
import dev.glabay.midnight_list.service.UserService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute("form") RegisterForm form, BindingResult binding, Model model) {
        if (form.getPassword() == null || form.getPassword().length() < 6) {
            binding.rejectValue("password", "weak", "Password must be at least 6 characters");
        }
        if (form.getUsername() == null || form.getUsername().length() < 3) {
            binding.rejectValue("username", "short", "Username must be at least 3 characters");
        }
        if (binding.hasErrors()) {
            return "register";
        }
        try {
            userService.register(new UserService.Registration(
                form.getUsername(),
                form.getEmail(),
                form.getPassword(),
                form.getDiscordId()
            ));
        }
        catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "register";
        }
        return "redirect:/login?registered";
    }
}
