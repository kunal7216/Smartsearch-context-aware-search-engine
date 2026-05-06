package com.kunal.smartsearch.repository;
import com.kunal.smartsearch.entity.Document; import org.springframework.data.jpa.repository.*; import java.util.*;
public interface DocumentRepository extends JpaRepository<Document,Long>{
 @Query("SELECT d FROM Document d WHERE LOWER(d.title) LIKE LOWER(CONCAT('%', :prefix, '%')) ORDER BY d.popularity DESC")
 List<Document> autocomplete(String prefix);
}
