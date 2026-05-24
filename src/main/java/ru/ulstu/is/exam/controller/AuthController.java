package ru.ulstu.is.exam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.exam.dto.auth.RegisterRequest;
import ru.ulstu.is.exam.service.UserService;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {

        model.addAttribute(
                "request",
                new RegisterRequest()
        );

        return "auth/register";
    }

    @PostMapping("/register")
    public String register(
            @Valid
            @ModelAttribute("request")
            RegisterRequest request,
            BindingResult bindingResult
    ) {

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        service.register(request);

        return "redirect:/login";
    }
}