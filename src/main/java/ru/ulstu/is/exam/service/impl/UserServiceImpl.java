package ru.ulstu.is.exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.ulstu.is.exam.dto.auth.RegisterRequest;
import ru.ulstu.is.exam.entity.User;
import ru.ulstu.is.exam.repository.UserRepository;
import ru.ulstu.is.exam.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(RegisterRequest request) {

        User user = User.builder()
                .username(request.getUsername())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .email(request.getEmail())
                .role("ROLE_USER")
                .build();

        repository.save(user);
    }
}