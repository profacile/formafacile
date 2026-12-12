package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.FormateurService;
import be.profacile.formafacile.rest.dto.request.CreationFormateurRequest;
import be.profacile.formafacile.rest.dto.response.FormateurResponse;
import be.profacile.formafacile.rest.mapper.FormateurMapper;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/formateurs")
public class FormateurController {
    private final FormateurService service;
    private final FormateurMapper mapper;

    public FormateurController(FormateurService service, FormateurMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<FormateurResponse> rechercher() {
        return service.rechercher().stream().map(mapper::toResponse).toList();
    }

    @PostMapping
    public ResponseEntity<FormateurResponse> creer(
            @Valid @RequestBody CreationFormateurRequest request, Principal principal) {
        var response =
                mapper.toResponse(service.creer(mapper.toEntity(request), principal.getName()));
        return ResponseEntity.created(URI.create("/api/formateurs/" + response.id()))
                .body(response);
    }
}
