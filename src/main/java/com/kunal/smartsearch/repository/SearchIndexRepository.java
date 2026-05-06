package com.kunal.smartsearch.repository;
import com.kunal.smartsearch.entity.SearchIndex; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface SearchIndexRepository extends JpaRepository<SearchIndex,Long>{
 void deleteByDocumentId(Long documentId); List<SearchIndex> findByTokenIn(Collection<String> tokens);
}
