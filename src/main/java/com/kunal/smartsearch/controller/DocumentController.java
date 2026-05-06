package com.kunal.smartsearch.controller;
import com.kunal.smartsearch.dto.DocumentRequest; import com.kunal.smartsearch.entity.Document; import com.kunal.smartsearch.service.*; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/documents") public class DocumentController{
 private final DocumentService docs; private final IndexingService indexing; public DocumentController(DocumentService docs,IndexingService indexing){this.docs=docs;this.indexing=indexing;}
 @PostMapping public Document add(@Valid @RequestBody DocumentRequest r){return docs.add(r);} @GetMapping("/{id}") public Document get(@PathVariable Long id){return docs.get(id);} @GetMapping public List<Document> all(){return docs.all();}
 @GetMapping("/autocomplete") public List<String> autocomplete(@RequestParam String prefix){return docs.autocomplete(prefix);} @PostMapping("/reindex") public Map<String,String> reindex(){indexing.reindexAllAsync(); return Map.of("status","REINDEX_STARTED");}
}
