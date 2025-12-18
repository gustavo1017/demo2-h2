package com.example.audit.controller;

import com.example.audit.model.Audit;
import com.example.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
@CrossOrigin(
        origins = "http://localhost:8081",
        methods = { RequestMethod.POST, RequestMethod.GET }
)
public class AuditController {

    private final AuditService auditService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Audit> save(@RequestBody Audit audit) {
        return auditService.savePet(audit);
    }
}
