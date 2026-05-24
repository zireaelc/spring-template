package ru.ulstu.is.exam.controller;

import org.springframework.ui.Model;

import java.util.UUID;

public interface Entity2Controller {

    String findAll(String search, Model model);

    String createForm(Model model);

    String details(UUID id, Model model);

    String editForm(UUID id, Model model);

    String delete(UUID id);
}