package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.model.StatutDemande;
import be.profacile.formafacile.domain.service.DemandeInscriptionService;
import be.profacile.formafacile.rest.dto.request.ChangementStatutDemandeRequest;
import be.profacile.formafacile.rest.dto.request.CreationDemandeRequest;
import be.profacile.formafacile.rest.dto.response.DemandeInscriptionAccuseResponse;
import be.profacile.formafacile.rest.dto.response.DemandeInscriptionResponse;
import be.profacile.formafacile.rest.mapper.DemandeInscriptionMapper;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DemandeInscriptionController {
    private final DemandeInscriptionService service;
    private final DemandeInscriptionMapper mapper;

    public DemandeInscriptionController(
            DemandeInscriptionService service, DemandeInscriptionMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping("/formations/{formationId}/demandes")
    public ResponseEntity<DemandeInscriptionAccuseResponse> creer(
            @PathVariable @Positive Long formationId,
            @Valid @RequestBody CreationDemandeRequest request) {
        var response = mapper.toAccuse(service.creer(formationId, mapper.toEntity(request)));
        return ResponseEntity.created(URI.create("/api/demandes")).body(response);
    }

    @GetMapping("/demandes")
    public List<DemandeInscriptionResponse> rechercher(
            @RequestParam(required = false) StatutDemande statut, Principal principal) {
        return service.rechercher(statut, principal.getName()).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PatchMapping("/demandes/{id}/statut")
    public DemandeInscriptionResponse changerStatut(
            @PathVariable @Positive Long id,
            @Valid @RequestBody ChangementStatutDemandeRequest request,
            Principal principal) {
        return mapper.toResponse(
                service.changerStatut(id, request.statut(), request.motif(), principal.getName()));
    }
}
