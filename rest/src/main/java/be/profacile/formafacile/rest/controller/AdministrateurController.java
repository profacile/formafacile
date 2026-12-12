package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.AdministrateurService;
import be.profacile.formafacile.rest.dto.response.AdministrateurResponse;
import be.profacile.formafacile.rest.mapper.AdministrateurMapper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/mon-compte")
public class AdministrateurController {
    private final AdministrateurService service;
    private final AdministrateurMapper mapper;

    public AdministrateurController(AdministrateurService service, AdministrateurMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public AdministrateurResponse consulter(Principal principal) {
        return mapper.toResponse(service.consulterCompteConnecte(principal.getName()));
    }
}
