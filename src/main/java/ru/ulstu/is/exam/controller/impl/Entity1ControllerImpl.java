package ru.ulstu.is.exam.controller.impl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.exam.controller.Entity1Controller;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1UpdateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;
import ru.ulstu.is.exam.service.Entity1Service;
import ru.ulstu.is.exam.service.Entity3Service;

import java.util.UUID;

@Controller
@RequestMapping(Entity1ControllerImpl.URL)
@RequiredArgsConstructor
public class Entity1ControllerImpl implements Entity1Controller {

    public static final String URL = "/entity1";

    private static final String LIST_VIEW = "entity1/list";
    private static final String FORM_VIEW = "entity1/form";
    private static final String DETAILS_VIEW = "entity1/details";

    private static final String ENTITY_ATTRIBUTE = "entity1";

    private final Entity1Service service;
    private final Entity3Service entity3Service;

    @Override
    @GetMapping
    public String findAll(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sort,
            Model model
    ) {

        Page<Entity1Response> entityPage =
                service.findAll(search, page, size, sort);

        model.addAttribute("entityPage", entityPage);
        model.addAttribute("items", entityPage.getContent());

        model.addAttribute("search", search);
        model.addAttribute("sort", sort);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", entityPage.getTotalPages());

        return LIST_VIEW;
    }

    @Override
    @GetMapping("/create")
    public String createForm(Model model) {

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                new Entity1CreateRequest()
        );

        model.addAttribute(
                "entity3List",
                entity3Service.findAll("")
        );

        return FORM_VIEW;
    }

    @PostMapping
    public String create(
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity1CreateRequest request,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "entity3List",
                    entity3Service.findAll("")
            );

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

        Entity1Response response =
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

        Entity1Response response =
                service.findById(id);

        Entity1UpdateRequest request =
                new Entity1UpdateRequest();

        request.setName(response.getName());
        request.setDescription(response.getDescription());
        request.setEntity3Ids(response.getEntity3Ids());

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                request
        );

        model.addAttribute(
                "entity3List",
                entity3Service.findAll("")
        );

        model.addAttribute("id", id);

        return FORM_VIEW;
    }

    @PostMapping("/{id}/update")
    public String update(
            @PathVariable UUID id,
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity1UpdateRequest request,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "entity3List",
                    entity3Service.findAll("")
            );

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