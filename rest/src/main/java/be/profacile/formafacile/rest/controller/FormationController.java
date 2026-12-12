package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.FormationService;
import be.profacile.formafacile.rest.dto.request.EditionFormationRequest;
import be.profacile.formafacile.rest.dto.response.FormationResponse;
import be.profacile.formafacile.rest.mapper.FormationMapper;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {
    private final FormationService service;
    private final FormationMapper mapper;

    public FormationController(FormationService service, FormationMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<FormationResponse> rechercher() {
        return service.rechercherPubliees().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{slug}")
    public FormationResponse consulter(@PathVariable String slug) {
        return mapper.toResponse(service.consulterPubliee(slug));
    }

    @PostMapping
    public ResponseEntity<FormationResponse> creer(
            @Valid @RequestBody EditionFormationRequest request, Principal principal) {
        var response =
                mapper.toResponse(
                        service.creer(
                                mapper.toEntity(request),
                                request.categorieId(),
                                request.formateurId(),
                                principal.getName()));
        URI location =
                UriComponentsBuilder.fromPath("/api/formations/{slug}")
                        .buildAndExpand(response.slug())
                        .encode()
                        .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PatchMapping("/{id}")
    public FormationResponse modifier(
            @PathVariable @Positive Long id,
            @Valid @RequestBody EditionFormationRequest request,
            Principal principal) {
        return mapper.toResponse(
                service.modifier(
                        id,
                        mapper.toModifications(request),
                        request.dureeHeures(),
                        request.categorieId(),
                        request.formateurId(),
                        principal.getName()));
    }

    @PostMapping("/{id}/publication")
    public FormationResponse publier(@PathVariable @Positive Long id, Principal principal) {
        return mapper.toResponse(service.publier(id, principal.getName()));
    }

    @PostMapping("/{id}/depublication")
    public FormationResponse depublier(@PathVariable @Positive Long id, Principal principal) {
        return mapper.toResponse(service.depublier(id, principal.getName()));
    }
}
