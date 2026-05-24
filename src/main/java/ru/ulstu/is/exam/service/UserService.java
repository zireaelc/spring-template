package ru.ulstu.is.exam.service;

import ru.ulstu.is.exam.dto.auth.RegisterRequest;

public interface UserService {

    void register(RegisterRequest request);
}