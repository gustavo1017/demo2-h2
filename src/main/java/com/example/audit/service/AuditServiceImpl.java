package com.example.audit.service;

import com.example.audit.model.Audit;
import com.example.audit.repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService{

    private final AuditRepository auditRepository;

    @Override
    public Mono<Audit> savePet(Audit audit) {
        return Mono.fromCallable(() -> auditRepository.save(audit))
                .subscribeOn(Schedulers.boundedElastic());
    }
}
