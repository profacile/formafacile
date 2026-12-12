package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.NoteInterneService;
import be.profacile.formafacile.rest.dto.request.AjoutNoteRequest;
import be.profacile.formafacile.rest.dto.response.NoteInterneResponse;
import be.profacile.formafacile.rest.mapper.NoteInterneMapper;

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
@RequestMapping("/api/demandes/{demandeId}/notes")
public class NoteInterneController {
    private final NoteInterneService service;
    private final NoteInterneMapper mapper;

    public NoteInterneController(NoteInterneService service, NoteInterneMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<NoteInterneResponse> rechercher(
            @PathVariable @Positive Long demandeId, Principal principal) {
        return service.rechercher(demandeId, principal.getName()).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping
    public ResponseEntity<NoteInterneResponse> ajouter(
            @PathVariable @Positive Long demandeId,
            @Valid @RequestBody AjoutNoteRequest request,
            Principal principal) {
        var response =
                mapper.toResponse(
                        service.ajouter(demandeId, request.contenu(), principal.getName()));
        return ResponseEntity.created(URI.create("/api/demandes/" + demandeId + "/notes"))
                .body(response);
    }
}
