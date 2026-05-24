package ru.ulstu.is.exam.controller.impl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.exam.controller.Entity2Controller;
import ru.ulstu.is.exam.dto.entity2.Entity2CreateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2UpdateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2Response;
import ru.ulstu.is.exam.service.Entity1Service;
import ru.ulstu.is.exam.service.Entity2Service;

import java.util.UUID;

@Controller
@RequestMapping(Entity2ControllerImpl.URL)
@RequiredArgsConstructor
public class Entity2ControllerImpl implements Entity2Controller {

    public static final String URL = "/entity2";

    private static final String LIST_VIEW = "entity2/list";
    private static final String FORM_VIEW = "entity2/form";
    private static final String DETAILS_VIEW = "entity2/details";

    private static final String ENTITY_ATTRIBUTE = "entity2";

    private final Entity2Service service;
    private final Entity1Service entity1Service;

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
                new Entity2CreateRequest()
        );

        model.addAttribute(
                "entity1List",
                entity1Service
                        .findAll("",0,100,"name")
                        .getContent()
        );

        return FORM_VIEW;
    }

    @PostMapping
    public String create(
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity2CreateRequest request,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "entity1List",
                    entity1Service
                            .findAll("",0,100,"name")
                            .getContent()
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

        Entity2Response response =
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

        Entity2Response response =
                service.findById(id);

        Entity2UpdateRequest request =
                new Entity2UpdateRequest();

        request.setTitle(response.getTitle());
        request.setValueField(response.getValueField());
        request.setEntity1Id(response.getEntity1Id());

        model.addAttribute(
                ENTITY_ATTRIBUTE,
                request
        );

        model.addAttribute(
                "entity1List",
                entity1Service
                        .findAll("",0,100,"name")
                        .getContent()
        );

        model.addAttribute("id", id);

        return FORM_VIEW;
    }

    @PostMapping("/{id}/update")
    public String update(
            @PathVariable UUID id,
            @Valid
            @ModelAttribute(ENTITY_ATTRIBUTE)
            Entity2UpdateRequest request,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "entity1List",
                    entity1Service
                            .findAll("",0,100,"name")
                            .getContent()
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