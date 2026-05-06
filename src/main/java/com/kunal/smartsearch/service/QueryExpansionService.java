package com.kunal.smartsearch.service;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class QueryExpansionService{
 private final Map<String,List<String>> synonyms=Map.ofEntries(
 Map.entry("ai",List.of("artificial","intelligence","llm","agent")), Map.entry("agent",List.of("ai","tool","workflow","orchestration")),
 Map.entry("backend",List.of("api","server","spring","microservice")), Map.entry("distributed",List.of("scalable","cluster","kafka","fault")),
 Map.entry("search",List.of("retrieval","ranking","index","semantic")), Map.entry("cache",List.of("redis","latency","fast")),
 Map.entry("kafka",List.of("event","stream","messaging")), Map.entry("rag",List.of("retrieval","embedding","semantic","llm")));
 public List<String> expand(List<String> tokens){LinkedHashSet<String> out=new LinkedHashSet<>(tokens); for(String t:tokens) out.addAll(synonyms.getOrDefault(t,List.of())); return new ArrayList<>(out);}
}
