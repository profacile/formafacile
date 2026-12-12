package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.CategorieService;
import be.profacile.formafacile.rest.dto.request.CreationCategorieRequest;
import be.profacile.formafacile.rest.dto.response.CategorieResponse;
import be.profacile.formafacile.rest.mapper.CategorieMapper;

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
@RequestMapping("/api/categories")
public class CategorieController {
    private final CategorieService service;
    private final CategorieMapper mapper;

    public CategorieController(CategorieService service, CategorieMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<CategorieResponse> rechercher() {
        return service.rechercher().stream().map(mapper::toResponse).toList();
    }

    @PostMapping
    public ResponseEntity<CategorieResponse> creer(
            @Valid @RequestBody CreationCategorieRequest request, Principal principal) {
        var response = mapper.toResponse(service.creer(request.libelle(), principal.getName()));
        return ResponseEntity.created(URI.create("/api/categories/" + response.id()))
                .body(response);
    }
}
