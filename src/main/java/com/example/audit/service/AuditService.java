package com.example.audit.service;

import com.example.audit.model.Audit;
import reactor.core.publisher.Mono;

public interface AuditService {
    Mono<Audit> savePet(Audit audit);
}
