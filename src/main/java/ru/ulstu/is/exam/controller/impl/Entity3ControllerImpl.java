package ru.ulstu.is.exam.controller.impl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.exam.controller.Entity3Controller;
import ru.ulstu.is.exam.dto.entity3.Entity3CreateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3UpdateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3Response;
import ru.ulstu.is.exam.service.Entity3Service;

import java.util.UUID;

@Controller
@RequestMapping(Entity3ControllerImpl.URL)
@RequiredArgsConstructor
public class Entity3ControllerImpl implements Entity3Controller {

    public static final String URL = "/entity3";

    private static final String LIST_VIEW = "entity3/list";
    private static final String FORM_VIEW = "entity3/form";
    private static final String DETAILS_VIEW = "entity3/details";

    private static final String ENTITY_ATTRIBUTE = "entity3";

    private final Entity3Service service;

    @Override
    @GetMapping
    public String findAll(
            @RequestParam(defaultValue = "") String search,
            Model model
    ) {

        model.addAttribute(
                "items",
                service.findAll(search)
        );

        model.addAttribute("search", search);

        return LIST_VIEW;
    }

    @Override
    @GetMapping("/create")
    public String createForm(Model model) {

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                new Entity3CreateRequest()
        );

        return FORM_VIEW;
    }

    @PostMapping
    public String create(
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity3CreateRequest request,
            BindingResult bindingResult
    ) {

        if (bindingResult.hasErrors()) {
            return FORM_VIEW;
        }

        service.create(request);

        return "redirect:" + URL;
    }

    @Override
    @GetMapping("/{id}")
    public String details(
            @PathVariable UUID id,
            Model model
    ) {

        Entity3Response response =
                service.findById(id);

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                response
        );

        return DETAILS_VIEW;
    }

    @Override
    @GetMapping("/{id}/edit")
    public String editForm(
            @PathVariable UUID id,
            Model model
    ) {

        Entity3Response response =
                service.findById(id);

        Entity3UpdateRequest request =
                new Entity3UpdateRequest();

        request.setTitle(response.getTitle());

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                request
        );

        model.addAttribute("id", id);

        return FORM_VIEW;
    }

    @PostMapping("/{id}/update")
    public String update(
            @PathVariable UUID id,
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity3UpdateRequest request,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("id", id);

            return FORM_VIEW;
        }

        service.update(id, request);

        return "redirect:" + URL;
    }

    @Override
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable UUID id) {

        service.delete(id);

        return "redirect:" + URL;
    }
}