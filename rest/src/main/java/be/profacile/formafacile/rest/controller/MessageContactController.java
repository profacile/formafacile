package be.profacile.formafacile.rest.controller;

import be.profacile.formafacile.domain.service.MessageContactService;
import be.profacile.formafacile.rest.dto.request.CreationContactRequest;
import be.profacile.formafacile.rest.dto.response.MessageContactAccuseResponse;
import be.profacile.formafacile.rest.dto.response.MessageContactResponse;
import be.profacile.formafacile.rest.mapper.MessageContactMapper;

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
@RequestMapping("/api/contacts")
public class MessageContactController {
    private final MessageContactService service;
    private final MessageContactMapper mapper;

    public MessageContactController(MessageContactService service, MessageContactMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<MessageContactAccuseResponse> creer(
            @Valid @RequestBody CreationContactRequest request) {
        var response = mapper.toAccuse(service.creer(mapper.toEntity(request)));
        return ResponseEntity.created(URI.create("/api/contacts")).body(response);
    }

    @GetMapping
    public List<MessageContactResponse> rechercher(Principal principal) {
        return service.rechercherNonTraites(principal.getName()).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping("/{id}/traitement")
    public MessageContactResponse traiter(@PathVariable @Positive Long id, Principal principal) {
        return mapper.toResponse(service.traiter(id, principal.getName()));
    }
}
