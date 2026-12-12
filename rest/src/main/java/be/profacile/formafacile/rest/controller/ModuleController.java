package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.ModuleService;
import be.profacile.formafacile.rest.dto.request.EditionModuleRequest;
import be.profacile.formafacile.rest.dto.response.ModuleResponse;
import be.profacile.formafacile.rest.mapper.ModuleMapper;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/formations/{formationId}/modules")
public class ModuleController {
    private final ModuleService service;
    private final ModuleMapper mapper;

    public ModuleController(ModuleService service, ModuleMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<ModuleResponse> rechercher(
            @PathVariable @Positive Long formationId, Principal principal) {
        return service
                .rechercherPourFormation(
                        formationId, principal == null ? null : principal.getName())
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping
    public ResponseEntity<ModuleResponse> ajouter(
            @PathVariable @Positive Long formationId,
            @Valid @RequestBody EditionModuleRequest request,
            Principal principal) {
        var response =
                mapper.toResponse(
                        service.ajouter(
                                formationId, mapper.toEntity(request), principal.getName()));
        return ResponseEntity.created(URI.create("/api/formations/" + formationId + "/modules"))
                .body(response);
    }
}
