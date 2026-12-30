package com.example.backend.document;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;


@Service
public class DocumentService{
    private final ConcurrentMap<UUID, DocumentResponse> documentStore = new ConcurrentHashMap<>();

    public DocumentResponse createDocument(CreateDocumentRequest request) {
        UUID id = UUID.randomUUID();
        Instant now = Instant.now();
        DocumentResponse document = new DocumentResponse(id, request.title(), request.content(), now);
        documentStore.put(id, document);
        return document;
    }

    public DocumentResponse getDocument(UUID id) {
        return documentStore.get(id);
    }
}