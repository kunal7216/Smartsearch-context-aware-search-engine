# SmartSearch — Context-Aware Search Engine

SmartSearch is a Spring Boot backend system that provides context-aware search over documents using query normalization, token indexing, semantic query expansion, weighted ranking, caching, autocomplete, analytics and dashboard metrics.

## Features

- Document ingestion API
- Context-aware search API
- Query normalization and stopword removal
- Inverted index simulation
- Semantic query expansion
- Weighted ranking engine
- Recency and popularity-based scoring
- Caffeine cache for low-latency repeated queries
- Autocomplete suggestions
- Async reindexing
- Search analytics
- Dashboard metrics
- Swagger UI
- H2 database
- Docker support

## Advanced FAANG-Level Features Added

- Hybrid ranking model using keyword, semantic, recency and popularity signals
- Query expansion layer for context-aware search
- Explainable ranking output for every result
- Search index table for fast candidate retrieval
- Cache with TTL to reduce repeated query latency
- Analytics table for query latency and cache tracking
- Async reindex endpoint to simulate background indexing
- Autocomplete API for search UX
- Clean layered architecture suitable for scaling to Redis, PostgreSQL and vector databases

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 3 |
| APIs | REST APIs |
| Persistence | Spring Data JPA / Hibernate |
| Database | H2 In-Memory DB |
| Cache | Caffeine local cache |
| Search | Inverted index + weighted ranking |
| Documentation | Swagger / OpenAPI |
| Monitoring | Spring Boot Actuator |
| Deployment | Docker, Docker Compose |

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/search?q={query}` | Search documents |
| POST | `/api/documents` | Add document |
| GET | `/api/documents` | List documents |
| GET | `/api/documents/{id}` | Get document |
| GET | `/api/documents/autocomplete?prefix={text}` | Get title suggestions |
| POST | `/api/documents/reindex` | Start async reindex |
| GET | `/api/dashboard` | Search analytics dashboard |

## Run Locally

```bash
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8080/swagger-ui.html
```

H2 Console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:smartsearchdb
```

## Example API Calls

```bash
curl "http://localhost:8080/api/search?q=distributed%20kafka%20backend&limit=5"
```

```bash
curl "http://localhost:8080/api/search?q=rag%20semantic%20llm&limit=5"
```

```bash
curl -X POST http://localhost:8080/api/documents \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Vector Databases and Hybrid Search",
    "content": "Vector databases support semantic retrieval, embeddings, ANN search and hybrid ranking for AI applications.",
    "category": "ai-search",
    "author": "Kunal",
    "popularity": 91
  }'
```

```bash
curl "http://localhost:8080/api/documents/autocomplete?prefix=ka"
```

```bash
curl -X POST http://localhost:8080/api/documents/reindex
```

```bash
curl http://localhost:8080/api/dashboard
```

## Ranking Model

```text
finalScore =
  keywordWeight * keywordScore +
  semanticWeight * semanticScore +
  recencyWeight * recencyScore +
  popularityWeight * popularityScore
```

## Future Enhancements

- PostgreSQL full-text search
- Redis distributed cache
- FAISS / Pinecone / Weaviate vector database
- Embedding-based semantic search
- Hybrid BM25 + vector ranking
- LLM-based query rewriting
- Personalized ranking
- Click-through learning-to-rank
- Typo tolerance with edit distance
- Distributed indexing pipeline using Kafka
- Prometheus/Grafana monitoring
- Kubernetes deployment

## GitHub Topics

```text
java spring-boot search-engine semantic-search ranking backend system-design caching rest-api docker h2-database swagger context-aware-search
```

## Author

Kunal Kumar  
GitHub: https://github.com/kunal7216
