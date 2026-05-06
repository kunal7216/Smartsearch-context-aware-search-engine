package com.kunal.smartsearch.service;
import com.kunal.smartsearch.dto.DocumentRequest; import com.kunal.smartsearch.entity.Document; import com.kunal.smartsearch.repository.DocumentRepository; import org.springframework.cache.annotation.CacheEvict; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.time.LocalDateTime; import java.util.*;
@Service public class DocumentService{
 private final DocumentRepository repo; private final IndexingService indexing;
 public DocumentService(DocumentRepository repo,IndexingService indexing){this.repo=repo;this.indexing=indexing;}
 @CacheEvict(value="searchResults",allEntries=true) @Transactional public Document add(DocumentRequest r){Document d=new Document(); d.setTitle(r.getTitle()); d.setContent(r.getContent()); d.setCategory(r.getCategory()==null?"general":r.getCategory()); d.setAuthor(r.getAuthor()==null?"unknown":r.getAuthor()); d.setPopularity(r.getPopularity()==null?1:r.getPopularity()); d.setCreatedAt(LocalDateTime.now()); d.setUpdatedAt(LocalDateTime.now()); Document saved=repo.save(d); indexing.indexDocument(saved); return saved;}
 public Document get(Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Document not found: "+id));}
 public List<Document> all(){return repo.findAll();} public List<String> autocomplete(String p){return repo.autocomplete(p).stream().map(Document::getTitle).limit(8).toList();}
}
