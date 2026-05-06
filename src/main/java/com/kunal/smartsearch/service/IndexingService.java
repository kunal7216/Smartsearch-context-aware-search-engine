package com.kunal.smartsearch.service;
import com.kunal.smartsearch.entity.*; import com.kunal.smartsearch.repository.*; import com.kunal.smartsearch.util.TextProcessor; import org.springframework.scheduling.annotation.Async; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service public class IndexingService{
 private final DocumentRepository docs; private final SearchIndexRepository index;
 public IndexingService(DocumentRepository docs,SearchIndexRepository index){this.docs=docs;this.index=index;}
 @Transactional public void indexDocument(Document d){index.deleteByDocumentId(d.getId()); Map<String,Integer> title=TextProcessor.frequencies(TextProcessor.tokenize(d.getTitle())); Map<String,Integer> content=TextProcessor.frequencies(TextProcessor.tokenize(d.getContent())); title.forEach((t,f)->index.save(new SearchIndex(t,d.getId(),f*3,true))); content.forEach((t,f)->index.save(new SearchIndex(t,d.getId(),f,false)));}
 @Async @Transactional public void reindexAllAsync(){index.deleteAll(); docs.findAll().forEach(this::indexDocument);}
}
