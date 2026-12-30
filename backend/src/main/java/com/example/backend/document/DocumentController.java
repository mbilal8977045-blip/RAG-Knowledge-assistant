package com.example.backend.document;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/documents")
public class DocumentController{
    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

     @PostMapping
    public ResponseEntity<DocumentResponse> createDocument(
            @Valid @RequestBody CreateDocumentRequest request
    ) {
        DocumentResponse document =
                documentService.createDocument(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(document);
    }



@GetMapping("/{id}")
public ResponseEntity<DocumentResponse> getDocument(
        @PathVariable UUID id
) {
    DocumentResponse document = documentService.getDocument(id);

    if (document == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(document);
}
}