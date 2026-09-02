# Java + Spring Boot + Spring AI + LLMs: Detailed Roadmap
## From Java Backend Fundamentals to Production AI Agents (5–6 months @ 1 hour/day)

---

## **Why This Roadmap? What Makes It Different**

You're an Android developer. You know:
- Kotlin coroutines & async patterns
- Dependency injection (Hilt)
- Object-oriented design
- API consumption (Retrofit, OkHttp)
- Persisting data (Room, databases)

**This roadmap assumes those fundamentals and maps them to backend equivalents:**
- Coroutines → CompletableFuture / reactive streams
- Hilt → Spring DI / IoC containers
- Retrofit → Spring RestTemplate / WebClient
- Room → Spring Data JPA + Hibernate
- SQLite/Room → PostgreSQL

---

## **THE GOLDEN RULE: You Code from Day 1**

Not Day 15. Not "after I watch tutorials." **Day 1, Hour 1: you create a Spring Boot project and run it.**

**Time per session: 60 minutes**
- **10 min:** Theory (one focused concept only)
- **40 min:** Hands-on coding (not watching, typing)
- **10 min:** Notes & reflection

---

---

# **PHASE 0: Java Backend Foundations**
**Duration:** 1–2 weeks | **Effort:** 7–10 coding sessions

### **Why This First?**
You know Java syntax from Android, but backend Java has different patterns:
- More immutability (records, sealed classes)
- Functional programming (streams, lambdas)
- Concurrency at scale (threads, executors, async)
- HTTP semantics (REST, status codes, headers)

---

### **0.1 Modern Java Essentials**

#### **Records (Java 14+)**
Immutable data holders. Like Kotlin data classes.

```java
// Android equivalent (Kotlin)
data class User(val id: Long, val name: String, val email: String)

// Java equivalent (Record)
public record User(Long id, String name, String email) {}

// Auto-generated:
// - constructor
// - toString()
// - equals() / hashCode()
// - accessors (id(), name(), email())
```

**Why for AI:** LLM responses are immutable data. Records prevent accidental mutation.

#### **Sealed Classes**
Restrict inheritance. Like sealed classes in Kotlin.

```java
// Kotlin
sealed class ApiResponse {
    data class Success(val data: String) : ApiResponse()
    data class Error(val message: String) : ApiResponse()
}

// Java 17+
public sealed class ApiResponse permits Success, Error {
    public record Success(String data) extends ApiResponse {}
    public record Error(String message) extends ApiResponse {}
}
```

**Why for AI:** Tool call results have fixed types (success, error, partial). Sealed classes enforce exhaustive checking.

#### **Generics & Bounds**
```java
// Generic function (like Kotlin reified)
public <T> T fromJson(String json, Class<T> type) {
    // deserialize and return T
}

// Upper bounds
public <T extends ChatModel> void register(T model) { }

// Using wildcards
public void processResponses(List<? extends ApiResponse> responses) { }
```

#### **Streams & Functional Operations**
Like Kotlin sequences.

```java
// Kotlin
users.filter { it.age > 18 }
    .map { it.name }
    .take(5)

// Java Streams
users.stream()
    .filter(u -> u.getAge() > 18)
    .map(User::getName)
    .limit(5)
    .collect(Collectors.toList());

// Common collectors
.collect(Collectors.toList());
.collect(Collectors.toSet());
.collect(Collectors.toMap(User::getId, User::getName));
.collect(Collectors.groupingBy(User::getDepartment));
```

#### **Optional (Kotlin's nullable types equivalent)**
```java
// Instead of null checks
public String getUserName(Long userId) {
    return userRepository.findById(userId)
        .map(User::getName)
        .orElse("Unknown");
}

// Chain operations
userRepository.findById(userId)
    .ifPresentOrElse(
        user -> sendEmail(user.getEmail()),
        () -> log.warn("User not found")
    );
```

**Why for AI:** LLM lookups are optional. No null pointer exceptions.

---

### **0.2 Java Concurrency (Critical for Backend)**

#### **CompletableFuture (Kotlin coroutines equivalent)**
```java
// Kotlin
async {
    val user = getUserAsync()
    val conversations = getConversationsAsync(user.id)
    Pair(user, conversations)
}.await()

// Java
public CompletableFuture<Pair<User, List<Conversation>>> loadUserData(Long userId) {
    return getUserAsync(userId)
        .thenCompose(user -> 
            getConversationsAsync(user.getId())
                .thenApply(convs -> new Pair<>(user, convs))
        );
}

// Parallel execution
CompletableFuture.allOf(future1, future2, future3)
    .thenRun(() -> log.info("All done"));

// Handle errors
future.exceptionally(ex -> {
    log.error("Failed", ex);
    return defaultValue;
});
```

#### **ExecutorService (Thread pools)**
Like CoroutineScope.

```java
ExecutorService executor = Executors.newFixedThreadPool(10);

// Submit tasks
executor.submit(() -> processLLMCall());

// Schedule repeated tasks
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(5);
scheduler.scheduleAtFixedRate(
    this::syncConversations,
    0, 5, TimeUnit.MINUTES
);

// Graceful shutdown
executor.shutdown();
executor.awaitTermination(10, TimeUnit.SECONDS);
```

#### **Atomic Types (Thread-safe primitives)**
```java
AtomicInteger callCount = new AtomicInteger(0);
callCount.incrementAndGet();  // Thread-safe increment
callCount.get();  // Read current value

AtomicReference<User> cachedUser = new AtomicReference<>();
cachedUser.set(newUser);
User current = cachedUser.get();
```

#### **Immutability Strategies**
```java
// Defensive copying (final fields + unmodifiable collections)
public final class ConversationState {
    private final List<Message> messages;  // private final
    
    public ConversationState(List<Message> initialMessages) {
        this.messages = List.copyOf(initialMessages);  // defensive copy
    }
    
    public List<Message> getMessages() {
        return List.copyOf(messages);  // return unmodifiable copy
    }
}

// Or use records (automatic)
public record ConversationState(List<Message> messages) {}
```

---

### **0.3 HTTP Fundamentals**

#### **HTTP Methods in REST Context**
```
GET /api/conversations/{id}          → Retrieve
POST /api/conversations              → Create
PUT /api/conversations/{id}          → Full update
PATCH /api/conversations/{id}        → Partial update
DELETE /api/conversations/{id}       → Delete

GET /api/conversations?page=0&size=10  → Query params (filtering/pagination)
```

#### **Status Codes**
```
2xx: Success
  200 OK               → Standard success
  201 Created          → Resource created
  204 No Content       → Success, no body

3xx: Redirection
  301 Moved Permanently
  302 Found

4xx: Client Error
  400 Bad Request      → Invalid input
  401 Unauthorized     → Auth required
  403 Forbidden        → Auth insufficient
  404 Not Found        → Resource missing
  409 Conflict         → State conflict (e.g., duplicate)
  429 Too Many Requests → Rate limited

5xx: Server Error
  500 Internal Server Error
  503 Service Unavailable
```

#### **Headers**
```
Content-Type: application/json
Authorization: Bearer <jwt-token>
X-Request-ID: <uuid>  (tracing)
Accept: application/json
Cache-Control: max-age=3600
```

#### **JWT Authentication**
```java
// Structure: header.payload.signature
// Payload contains claims (sub=user_id, iat=issued_at, exp=expiration)

// Verify token
JwtUtil.verify(token);  // Throws if invalid/expired

// Extract claims
String userId = JwtUtil.getSubject(token);
Date expiration = JwtUtil.getExpirationDate(token);
```

#### **WebSockets (for real-time LLM streaming)**
```java
// Long-lived connection
WebSocket connection = client.newWebSocket(request, new WebSocketListener() {
    @Override
    public void onMessage(WebSocket webSocket, String text) {
        // Handle streamed LLM response chunk
        handleStreamChunk(text);
    }
});
```

#### **Server-Sent Events (SSE) — LLM streaming over HTTP**
```
GET /api/chat/stream?conversationId=123

Response (streaming):
data: {"content":"Hello"}
data: {"content":" world"}
data: [DONE]
```

---

### **0.4 Phase 0 Project: HTTP Client + External API**

**Goal:** Consume a public API (weather, joke, or LLM) from Java.

```java
// Create HttpClient
HttpClient httpClient = HttpClient.newHttpClient();

// Build request
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.openweathermap.org/data/2.5/weather?q=London&appid=KEY"))
    .GET()
    .build();

// Send and parse response
HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println(response.statusCode());
System.out.println(response.body());

// Parse JSON
JsonObject weather = JsonParser.parseString(response.body()).getAsJsonObject();
String temp = weather.get("main").getAsJsonObject().get("temp").getAsString();
```

**Deliverables:**
1. Java project with `src/main/java` structure
2. HttpClient making GET/POST to public API
3. JSON parsing into records/POJOs
4. Error handling (catch exceptions, log, retry)
5. Simple console output or small test

---

---

# **PHASE 1: Spring Boot Fundamentals**
**Duration:** 3–4 weeks | **Effort:** 15–20 coding sessions

### **Why Spring Boot?**
- Eliminates boilerplate (auto-configuration)
- Dependency Injection container (like Hilt)
- Built-in HTTP server (Tomcat/Jetty)
- Integrated database, logging, testing

---

### **1.1 Spring Core Concepts**

#### **Inversion of Control (IoC) Container**
Spring manages object creation and lifecycle.

```java
// WITHOUT Spring (manual)
public class ChatService {
    private final ConversationRepository repo = new JpaConversationRepository();
    private final LLMClient llm = new OpenAiClient("key");
    
    public void chat(String text) { /* ... */ }
}

// WITH Spring (declarative)
@Service
public class ChatService {
    private final ConversationRepository repo;
    private final LLMClient llm;
    
    // Spring injects via constructor
    public ChatService(ConversationRepository repo, LLMClient llm) {
        this.repo = repo;
        this.llm = llm;
    }
}
```

**Benefits:**
- Easy testing (mock dependencies)
- Loose coupling
- Configuration centralized

#### **Dependency Injection Patterns**
```java
// Constructor Injection (preferred)
@Service
public class ChatService {
    private final ConversationRepository repo;
    
    public ChatService(ConversationRepository repo) {
        this.repo = repo;  // Immutable, testable
    }
}

// Setter Injection (optional dependencies)
@Service
public class NotificationService {
    private EmailService emailService;
    
    @Autowired(required = false)
    public void setEmailService(EmailService service) {
        this.emailService = service;
    }
}

// Field Injection (discouraged, but common)
@Service
public class ReportService {
    @Autowired
    private ConversationRepository repo;  // Harder to test
}
```

#### **Bean Lifecycle**
```
1. Instantiate (create object)
2. Populate properties (DI)
3. Call @PostConstruct methods
4. Bean ready to use
5. (Later) Call @PreDestroy methods
6. Destroy

// Example
@Component
public class CacheManager {
    @PostConstruct
    public void init() {
        log.info("Initializing cache...");
        loadInitialData();
    }
    
    @PreDestroy
    public void cleanup() {
        log.info("Shutting down cache...");
        clearAll();
    }
}
```

#### **Bean Scopes**
```java
@Scope("singleton")        // One instance per app (default)
@Scope("prototype")        // New instance per injection
@Scope("request")          // One per HTTP request
@Scope("session")          // One per user session
@Scope("application")      // One per servlet context
```

---

### **1.2 Common Annotations**

```java
@Component         // Generic bean (don't use, too broad)
@Service           // Business logic
@Repository        // Data access
@Controller        // HTTP endpoints (returns HTML/views)
@RestController    // HTTP endpoints (returns JSON)
@Configuration     // Configuration class (defines beans)

@Bean              // Define custom bean in @Configuration
@Autowired         // Inject dependency
@Qualifier         // Select specific bean by name
@Value             // Inject from properties
@PropertySource    // Load custom property file

@PostConstruct     // Run after bean created
@PreDestroy        // Run before bean destroyed

@Transactional     // Database transaction management
@Cacheable         // Cache method result
@Async             // Run in thread pool

@GetMapping("/path")
@PostMapping("/path")
@PutMapping("/path")
@DeleteMapping("/path")
```

---

### **1.3 Spring Boot Configuration**

#### **application.yml (or application.properties)**
```yaml
# Server
server:
  port: 8080
  servlet:
    context-path: /api
  
# Logging
logging:
  level:
    root: INFO
    com.example: DEBUG
  pattern:
    console: "%d{HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  
# Database
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/zeeplive
    username: postgres
    password: secret
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: update  # or validate, create, create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true
  
  # Profiles
  profiles:
    active: dev  # or prod, test

# Custom properties
app:
  llm:
    api-key: ${LLM_API_KEY}  # From environment variable
    timeout-ms: 30000
```

#### **Multiple Profiles**
```
application.yml         (shared)
application-dev.yml     (dev overrides)
application-prod.yml    (production overrides)
application-test.yml    (test overrides)

# Activate: -Dspring.profiles.active=prod
```

#### **Reading Properties**
```java
@Configuration
public class LLMConfig {
    @Value("${app.llm.api-key}")
    private String apiKey;
    
    @Value("${app.llm.timeout-ms:30000}")  // Default 30000
    private int timeoutMs;
    
    @Bean
    public OpenAiClient openAiClient() {
        return new OpenAiClient(apiKey, timeoutMs);
    }
}
```

---

### **1.4 REST API Basics**

#### **Simple REST Controller**
```java
@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    
    private final ConversationService service;
    
    public ConversationController(ConversationService service) {
        this.service = service;
    }
    
    // GET /api/conversations
    @GetMapping
    public List<ConversationDto> listAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        return service.listAll(page, size);
    }
    
    // GET /api/conversations/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ConversationDto> getById(@PathVariable Long id) {
        return service.getById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    // POST /api/conversations
    @PostMapping
    public ResponseEntity<ConversationDto> create(@RequestBody CreateConversationRequest req) {
        ConversationDto created = service.create(req.title(), req.systemPrompt());
        return ResponseEntity.status(201).body(created);
    }
    
    // PUT /api/conversations/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ConversationDto> update(
        @PathVariable Long id,
        @RequestBody UpdateConversationRequest req
    ) {
        ConversationDto updated = service.update(id, req);
        return ResponseEntity.ok(updated);
    }
    
    // DELETE /api/conversations/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

#### **DTOs (Data Transfer Objects)**
Separate request/response from domain models.

```java
// Request
public record CreateConversationRequest(
    String title,
    String systemPrompt
) {}

// Response
public record ConversationDto(
    Long id,
    String title,
    String systemPrompt,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

// Map domain to DTO
ConversationDto toDto(Conversation entity) {
    return new ConversationDto(
        entity.getId(),
        entity.getTitle(),
        entity.getSystemPrompt(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
    );
}
```

#### **Request Validation**
```java
public record CreateConversationRequest(
    @NotBlank(message = "Title required")
    String title,
    
    @NotNull
    @Length(min = 10, max = 2000)
    String systemPrompt
) {}

// In controller
@PostMapping
public ResponseEntity<ConversationDto> create(
    @Valid @RequestBody CreateConversationRequest req
) {
    // If invalid, Spring returns 400 automatically
    return ResponseEntity.status(201).body(service.create(req));
}
```

#### **Global Exception Handling**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.joining(", "));
        
        return ResponseEntity.badRequest().body(
            new ErrorResponse(400, message)
        );
    }
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(404).body(
            new ErrorResponse(404, ex.getMessage())
        );
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        log.error("Unexpected error", ex);
        return ResponseEntity.status(500).body(
            new ErrorResponse(500, "Internal server error")
        );
    }
}

public record ErrorResponse(int status, String message) {}
```

---

### **1.5 Spring Data JPA + PostgreSQL**

#### **Entity Mapping**
```java
@Entity
@Table(name = "conversations")
public class Conversation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 255)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String systemPrompt;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Message> messages = new ArrayList<>();
    
    // Constructors, getters, setters, equals, hashCode
}
```

#### **Repository (CRUD Operations)**
```java
@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    
    // Query by method name (Spring derives SQL)
    List<Conversation> findByUserId(Long userId);
    List<Conversation> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<Conversation> findByIdAndUserId(Long id, Long userId);
    
    // Custom JPQL query
    @Query("SELECT c FROM Conversation c WHERE c.user.id = ?1 AND c.createdAt > ?2")
    List<Conversation> findRecentForUser(Long userId, LocalDateTime since);
    
    // Native SQL query
    @Query(value = "SELECT * FROM conversations WHERE user_id = ? AND title ILIKE ?", nativeQuery = true)
    List<Conversation> searchByTitle(Long userId, String titlePattern);
    
    // Pagination
    Page<Conversation> findByUserId(Long userId, Pageable pageable);
}
```

#### **Service Layer**
```java
@Service
@Transactional  // All methods wrapped in transaction
public class ConversationService {
    
    private final ConversationRepository conversationRepo;
    private final UserRepository userRepo;
    
    public ConversationService(ConversationRepository conversationRepo, UserRepository userRepo) {
        this.conversationRepo = conversationRepo;
        this.userRepo = userRepo;
    }
    
    public ConversationDto create(Long userId, String title, String systemPrompt) {
        User user = userRepo.findById(userId)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
        
        Conversation conv = new Conversation();
        conv.setUser(user);
        conv.setTitle(title);
        conv.setSystemPrompt(systemPrompt);
        
        Conversation saved = conversationRepo.save(conv);
        return toDto(saved);
    }
    
    @Transactional(readOnly = true)
    public Page<ConversationDto> listForUser(Long userId, Pageable pageable) {
        return conversationRepo.findByUserId(userId, pageable)
            .map(this::toDto);
    }
    
    @Transactional(readOnly = true)
    public Optional<ConversationDto> getById(Long id, Long userId) {
        return conversationRepo.findByIdAndUserId(id, userId)
            .map(this::toDto);
    }
    
    public void delete(Long id, Long userId) {
        Conversation conv = conversationRepo.findByIdAndUserId(id, userId)
            .orElseThrow(() -> new EntityNotFoundException("Conversation not found"));
        
        conversationRepo.delete(conv);
    }
    
    private ConversationDto toDto(Conversation entity) {
        return new ConversationDto(
            entity.getId(),
            entity.getTitle(),
            entity.getSystemPrompt(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
```

#### **Relationships**

**One-to-Many (User → Conversations)**
```java
@Entity
public class User {
    @Id
    private Long id;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Conversation> conversations = new ArrayList<>();
}

@Entity
public class Conversation {
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
```

**Many-to-Many (Users ↔ Teams)**
```java
@Entity
public class User {
    @ManyToMany
    @JoinTable(
        name = "user_teams",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "team_id")
    )
    private Set<Team> teams = new HashSet<>();
}

@Entity
public class Team {
    @ManyToMany(mappedBy = "teams")
    private Set<User> members = new HashSet<>();
}
```

#### **Transactions**
```java
@Service
public class ConversationService {
    
    @Transactional  // All or nothing
    public void mergeConversations(Long id1, Long id2) {
        Conversation c1 = repo.findById(id1).orElseThrow();
        Conversation c2 = repo.findById(id2).orElseThrow();
        
        c1.getMessages().addAll(c2.getMessages());
        repo.save(c1);  // Flush on exit
        repo.delete(c2);  // If error occurs, both are rolled back
    }
    
    @Transactional(readOnly = true)
    public ConversationDto getById(Long id) {
        // No writes, optimized for read-only
        return conversationRepo.findById(id).map(this::toDto);
    }
    
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logAudit(String action) {
        // Runs in separate transaction, commits even if outer rolls back
        auditRepo.save(new AuditLog(action));
    }
}
```

#### **Pagination**
```java
// Service
public Page<ConversationDto> listForUser(Long userId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
    return conversationRepo.findByUserId(userId, pageable)
        .map(this::toDto);
}

// Response
{
    "content": [
        { "id": 1, "title": "..." },
        { "id": 2, "title": "..." }
    ],
    "pageable": {
        "pageNumber": 0,
        "pageSize": 10,
        "sort": { "sorted": true }
    },
    "totalElements": 50,
    "totalPages": 5,
    "numberOfElements": 10,
    "first": true,
    "last": false
}
```

---

### **1.6 Phase 1 Project: User Management REST API**

**Build a complete CRUD API with Spring Boot + PostgreSQL.**

**Requirements:**
1. Create User entity (id, email, name, created_at)
2. UserRepository with custom queries
3. UserService (create, update, delete, search)
4. UserController with endpoints
5. Request validation
6. Global exception handling
7. Pagination support

**Endpoints:**
```
POST /api/users                    → Create user
GET /api/users?page=0&size=10      → List paginated
GET /api/users/{id}                → Get one
PUT /api/users/{id}                → Update
DELETE /api/users/{id}             → Delete
GET /api/users/search?name=john    → Search
```

**Deliverables:**
1. `pom.xml` with Spring Boot, JPA, PostgreSQL deps
2. `User` entity + `UserRepository`
3. `UserService` with business logic
4. `UserController` with all 6 endpoints
5. DTOs (`CreateUserRequest`, `UserDto`, `UserResponse`)
6. Global exception handler
7. Integration tests (at least 3 endpoints)
8. PostgreSQL running locally, schema created

---

---

# **PHASE 2: LLM Fundamentals**
**Duration:** 2–3 weeks | **Effort:** 10–15 coding sessions

### **Why Separate from Coding?**
You need to understand what happens inside the LLM before calling it. Otherwise, you'll treat it as magic.

---

### **2.1 LLM Mental Model: Tokenization → Inference → Output**

#### **Tokens: The Currency**
An LLM doesn't read words; it reads tokens. One token ≈ 4 characters.

```
Input:  "Hello, world!"
Tokens: ["Hello", ",", " world", "!"]  → ~4 tokens
Cost:   ~$0.0015 (at $0.50 / 1M tokens)

Input:  "summarize this 10,000-word essay"
Tokens: ~2,500 tokens
```

**Why it matters:**
- Token limits (context window)
- API costs scale with tokens used
- Chunking strategy affects token efficiency

```java
// Estimate tokens
public int estimateTokens(String text) {
    return Math.round(text.length() / 4.0f);  // Rough estimate
}

// Check context window
public boolean fitsInContext(String text, int contextWindowSize) {
    return estimateTokens(text) < contextWindowSize * 0.9;  // 90% safe margin
}
```

---

### **2.2 Transformers: Attention Is All You Need**

**Simplified explanation:**
1. **Embedding:** Convert tokens to vectors (numbers in 768D space)
2. **Attention:** Each token looks at other tokens ("what's relevant?")
3. **Transformer Blocks:** Stack 12–96 layers (GPT-3 has 96)
4. **Output:** Predict next token based on patterns

**Why you need to know this:**
- Temperature controls randomness (higher = more creative)
- Top-p (nucleus sampling) filters unlikely tokens
- Longer conversations = slower inference
- Position bias (model forgets start of long contexts)

---

### **2.3 LLM Inference: Request → Response**

#### **Structure: System + Conversation History + Current Message**

```java
public record ChatRequest(
    String systemPrompt,                    // Role definition
    List<ConversationMessage> history,      // Context
    String userMessage,                     // Current input
    double temperature,                     // 0=deterministic, 1=random
    float topP,                            // Nucleus sampling
    int maxTokens                          // Max output length
) {}

public record ConversationMessage(
    String role,  // "system", "user", "assistant"
    String content
) {}

// Example request
new ChatRequest(
    "You are a weather expert",
    List.of(
        new ConversationMessage("user", "What's the weather in London?"),
        new ConversationMessage("assistant", "I need more context...")
    ),
    "Today's date is August 31, 2024",
    0.7,  // Slightly creative
    0.9,
    500
);
```

#### **Response Streaming**
LLMs generate one token at a time. Stream to user immediately.

```
Request: "Tell me a joke"
Response (streamed):
  chunk 1: "Why"
  chunk 2: " did"
  chunk 3: " the"
  chunk 4: " chicken"
  chunk 5: " cross"
  chunk 6: " the"
  chunk 7: " road"
  chunk 8: "?"

User sees typing effect in real-time instead of waiting 2 seconds.
```

#### **Token Usage Tracking**
```java
public record ApiResponse(
    String content,
    int inputTokens,
    int outputTokens,
    long latencyMs
) {}

// Calculate cost
public double calculateCost(ApiResponse response, double costPer1MTokens) {
    int totalTokens = response.inputTokens() + response.outputTokens();
    return (totalTokens / 1_000_000.0) * costPer1MTokens;
}

// Track for billing/optimization
public void trackUsage(String conversationId, ApiResponse response) {
    usageRepository.save(new TokenUsage(
        conversationId,
        response.inputTokens(),
        response.outputTokens(),
        Instant.now()
    ));
}
```

---

### **2.4 Prompt Engineering: How to Get Good Answers**

#### **System Message (Role Definition)**
```java
String systemPrompt = """
    You are a helpful AI assistant for a health app. 
    Your role: answer questions about fitness, nutrition, and wellness.
    Constraints:
    - Do NOT give medical advice. Always recommend consulting a doctor.
    - Be factual and cite sources when possible.
    - Keep responses to 3 sentences maximum.
    - If you don't know, say so explicitly.
""";
```

#### **Few-Shot Prompting (Show Examples)**
```java
String prompt = """
    Classify the user's message as one of: question, complaint, feedback, other.
    
    Examples:
    User: "Why can't I log in?"
    Classification: question
    
    User: "Your app crashes constantly"
    Classification: complaint
    
    User: "I love the new dark mode"
    Classification: feedback
    
    User: "What are vitamins?"
    Classification: question
    
    Now classify this:
    User: "How do I reset my password?"
    Classification:
""";
```

#### **JSON Schema Output (Structured Data)**
```java
String prompt = """
    Extract user information from the message.
    
    Return ONLY valid JSON in this format:
    {
        "name": "string (first and last name, or empty)",
        "email": "string (valid email or empty)",
        "age": "number (if mentioned, otherwise null)",
        "gender": "string (M, F, Other, or empty)",
        "hasVitals": "boolean (true if vital signs mentioned)"
    }
    
    Message: "Hi, I'm John Doe, 35M. My heart rate is 72 bpm."
    Response:
""";

// Parse response
String response = callLLM(prompt);
JsonObject parsed = JsonParser.parseString(response).getAsJsonObject();
String name = parsed.get("name").getAsString();
```

#### **Chain of Thought (Reasoning)**
```java
String prompt = """
    Think step-by-step before answering.
    
    Question: "If I burn 500 calories exercising and eat 2000 calories, 
    do I gain weight?"
    
    Answer format:
    1. Identify what I know:
    2. Calculate:
    3. Conclusion:
""";
```

#### **Temperature & Top-P Settings**

```java
// Factual retrieval (deterministic)
new ChatRequest(
    systemPrompt,
    history,
    "What is 2+2?",
    0.0,    // Always the same response
    0.0,
    100
);

// Creative writing (exploratory)
new ChatRequest(
    systemPrompt,
    history,
    "Write a short poem about fitness",
    0.9,    // More variation
    0.95,
    500
);

// Balanced (general chat)
new ChatRequest(
    systemPrompt,
    history,
    "Suggest a workout for arms",
    0.7,    // Moderate randomness
    0.9,
    300
);
```

---

### **2.5 Phase 2 Project: Direct LLM Call from Java**

**Use an LLM API directly (OpenAI, Anthropic, etc.), not Spring AI yet.**

**Requirements:**
1. Sign up for OpenAI API or Claude API
2. Create a simple Spring Boot project
3. HttpClient to make API calls
4. Parse JSON responses
5. Stream responses
6. Error handling (rate limits, timeouts)

**Code Example (OpenAI):**
```java
@Component
public class OpenAiService {
    
    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";
    private final HttpClient httpClient;
    private final String apiKey;
    
    public OpenAiService(@Value("${openai.api-key}") String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(30))
            .build();
    }
    
    public String chat(String userMessage, String systemPrompt) throws Exception {
        // Build request body
        JsonObject body = new JsonObject();
        body.addProperty("model", "gpt-4");
        body.addProperty("temperature", 0.7);
        
        JsonArray messages = new JsonArray();
        
        JsonObject sysMsg = new JsonObject();
        sysMsg.addProperty("role", "system");
        sysMsg.addProperty("content", systemPrompt);
        messages.add(sysMsg);
        
        JsonObject userMsg = new JsonObject();
        userMsg.addProperty("role", "user");
        userMsg.addProperty("content", userMessage);
        messages.add(userMsg);
        
        body.add("messages", messages);
        
        // Make request
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(OPENAI_API_URL))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
            .build();
        
        HttpResponse<String> response = httpClient.send(request, 
            HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new RuntimeException("API error: " + response.body());
        }
        
        // Parse response
        JsonObject result = JsonParser.parseString(response.body())
            .getAsJsonObject();
        String content = result.getAsJsonArray("choices")
            .get(0)
            .getAsJsonObject()
            .getAsJsonObject("message")
            .get("content")
            .getAsString();
        
        return content;
    }
}
```

**REST Endpoint:**
```java
@RestController
@RequestMapping("/api/chat")
public class ChatController {
    
    private final OpenAiService openAiService;
    
    @PostMapping("/simple")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest req) throws Exception {
        String response = openAiService.chat(
            req.message(),
            "You are a helpful fitness assistant."
        );
        return ResponseEntity.ok(new ChatResponse(response));
    }
}

public record ChatRequest(String message) {}
public record ChatResponse(String response) {}
```

**Deliverables:**
1. Spring Boot project with OpenAI/Claude SDK
2. Service that calls LLM API
3. Simple controller exposing one endpoint
4. Error handling and logging
5. Manual testing with curl/Postman
6. No database yet (stateless)

---

---

# **PHASE 3: Spring AI**
**Duration:** 3–4 weeks | **Effort:** 15–20 coding sessions

### **Why Spring AI?**
Instead of writing HttpClient boilerplate, Spring AI provides abstractions:
- `ChatClient` for conversations
- `EmbeddingModel` for semantic search
- `VectorStore` for RAG
- `ToolContext` for function calling

It's like using Retrofit instead of raw HttpClient.

---

### **3.1 Spring AI Architecture**

```
┌─────────────┐
│ ChatClient  │  (High-level, fluent API)
└──────┬──────┘
       │
┌──────▼──────┐
│ ChatModel   │  (Abstract provider: OpenAI, Claude, Ollama)
└──────┬──────┘
       │
┌──────▼──────────────┐
│ HTTP/API Provider   │
│ (OpenAI, Anthropic) │
└─────────────────────┘
```

---

### **3.2 Setting Up Spring AI**

**pom.xml:**
```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-openai-spring-boot-starter</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>

<!-- Or Claude -->
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-anthropic-spring-boot-starter</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

**application.yml:**
```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
      model: gpt-4
      temperature: 0.7
    
    # Or Anthropic
    anthropic:
      api-key: ${ANTHROPIC_API_KEY}
      model: claude-3-sonnet
```

---

### **3.3 ChatClient (Fluent API)**

#### **Basic Chat**
```java
@Service
public class AiChatService {
    
    private final ChatClient chatClient;
    
    public AiChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    
    public String chat(String userMessage, String systemPrompt) {
        return chatClient.prompt()
            .system(systemPrompt)
            .user(userMessage)
            .call()
            .content();
    }
}
```

#### **Conversation History**
```java
public String chatWithHistory(List<Message> history, String userMessage, String systemPrompt) {
    Prompt prompt = new Prompt(
        // Build message list
        history.stream()
            .map(m -> m.role().equals("user") 
                ? new UserMessage(m.content())
                : new AssistantMessage(m.content()))
            .collect(Collectors.toList())
    );
    
    return chatClient.prompt(prompt)
        .system(systemPrompt)
        .user(userMessage)
        .call()
        .content();
}
```

#### **Streaming Responses**
```java
@GetMapping("/chat/stream")
public ResponseEntity<ServerSentEvent<String>> chatStream(
    @RequestParam String message,
    HttpServletResponse response
) {
    response.setHeader("Content-Type", "text/event-stream");
    response.setHeader("Cache-Control", "no-cache");
    
    return ResponseEntity.ok(
        chatClient.prompt()
            .user(message)
            .stream()
            .content()
            .map(chunk -> ServerSentEvent.builder()
                .data(chunk)
                .build())
    );
}
```

---

### **3.4 Structured Output (JSON)**

Spring AI handles schema validation automatically.

```java
public record HealthAssessment(
    String fitnessLevel,        // beginner, intermediate, advanced
    String recommendedExercise,
    int estimatedCaloriesBurned
) {}

@Service
public class HealthService {
    
    private final ChatClient chatClient;
    
    public HealthAssessment assessUser(String userProfile) {
        return chatClient.prompt()
            .user("Based on this profile: " + userProfile 
                + ", assess fitness level and recommend exercises.")
            .call()
            .entity(HealthAssessment.class);  // Auto-parsing to Java record
    }
}
```

---

### **3.5 Model Configuration**

```java
@Configuration
public class AiConfig {
    
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder
            .defaultSystem("""
                You are a helpful fitness assistant.
                Always prioritize user safety.
                Recommend consulting a doctor for medical concerns.
            """)
            .defaultOptions(
                OpenAiChatOptions.builder()
                    .temperature(0.7f)
                    .topP(0.9f)
                    .maxTokens(1000)
                    .build()
            )
            .build();
    }
    
    @Bean
    public PromptTemplate conversationPrompt() {
        return new PromptTemplate("""
            Previous context:
            {history}
            
            User question: {question}
            
            Respond helpfully.
        """);
    }
}
```

---

### **3.6 Phase 3 Project: AI Chat API with Persistence**

**Build a stateful conversation API.**

**Entity:**
```java
@Entity
public class Conversation {
    @Id @GeneratedValue
    private Long id;
    
    @ManyToOne
    private User user;
    
    private String title;
    private String systemPrompt;
    
    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL)
    private List<Message> messages = new ArrayList<>();
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}

@Entity
public class Message {
    @Id @GeneratedValue
    private Long id;
    
    @ManyToOne
    private Conversation conversation;
    
    private String role;  // "user" or "assistant"
    private String content;
    private int inputTokens;
    private int outputTokens;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
}
```

**Service:**
```java
@Service
@Transactional
public class ConversationService {
    
    private final ConversationRepository convRepo;
    private final MessageRepository msgRepo;
    private final ChatClient chatClient;
    
    public MessageDto sendMessage(Long conversationId, String userMessage) {
        Conversation conv = convRepo.findById(conversationId).orElseThrow();
        
        // Build history
        List<Message> history = msgRepo.findByConversationIdOrderByCreatedAt(conversationId);
        
        // Call LLM
        String aiResponse = chatClient.prompt()
            .system(conv.getSystemPrompt())
            .user(userMessage)
            .call()
            .content();
        
        // Save messages
        Message userMsg = new Message();
        userMsg.setConversation(conv);
        userMsg.setRole("user");
        userMsg.setContent(userMessage);
        msgRepo.save(userMsg);
        
        Message assistantMsg = new Message();
        assistantMsg.setConversation(conv);
        assistantMsg.setRole("assistant");
        assistantMsg.setContent(aiResponse);
        msgRepo.save(assistantMsg);
        
        conv.setUpdatedAt(LocalDateTime.now());
        convRepo.save(conv);
        
        return toDto(assistantMsg);
    }
}
```

**Deliverables:**
1. Conversation + Message entities
2. ChatClient service
3. Endpoints to create conversation, send message
4. Message history in responses
5. Streaming support for message endpoint
6. PostgreSQL persistence

---

---

# **PHASE 4: Memory & Conversation Management**
**Duration:** 2 weeks | **Effort:** 8–10 coding sessions

### **Problem: Context Window Limits**
GPT-4 has ~128K tokens context. A 10K message conversation might hit 50K tokens, leaving only 78K for response.

**Solution: Intelligent summarization + selective retrieval**

---

### **4.1 Conversation Summarization**

```java
@Service
@Transactional
public class ConversationMemoryService {
    
    private final MessageRepository msgRepo;
    private final ChatClient chatClient;
    private static final int MAX_CONTEXT_TOKENS = 50_000;
    private static final int SUMMARY_THRESHOLD = 80_000;  // Summarize at 80K tokens
    
    public ConversationSummary summarizeConversation(Long conversationId) {
        List<Message> messages = msgRepo.findByConversationIdOrderByCreatedAt(conversationId);
        
        String transcript = messages.stream()
            .map(m -> m.getRole().toUpperCase() + ": " + m.getContent())
            .collect(Collectors.joining("\n\n"));
        
        // Call LLM to summarize
        String summary = chatClient.prompt()
            .system("""
                Summarize this conversation concisely in 3-5 bullet points.
                Focus on key decisions, questions asked, and conclusions.
            """)
            .user("Conversation:\n\n" + transcript)
            .call()
            .content();
        
        ConversationSummary result = new ConversationSummary();
        result.setConversationId(conversationId);
        result.setSummary(summary);
        result.setMessageCountAtTime(messages.size());
        result.setCreatedAt(LocalDateTime.now());
        
        summaryRepository.save(result);
        return result;
    }
    
    public String buildContextWindow(Long conversationId, int tokenBudget) {
        List<Message> recentMessages = msgRepo.findByConversationIdOrderByCreatedAtDesc(conversationId)
            .stream()
            .limit(10)  // Last 10 messages
            .collect(Collectors.toList());
        
        int recentTokens = estimateTokens(recentMessages);
        
        if (recentTokens > tokenBudget) {
            // Too much, try last 5 messages
            recentMessages = recentMessages.stream().limit(5).collect(Collectors.toList());
        }
        
        // If still over budget, add summary before recent messages
        if (estimateTokens(recentMessages) > tokenBudget * 0.8) {
            Optional<ConversationSummary> summary = summaryRepository.findLatestByConversationId(conversationId);
            if (summary.isPresent()) {
                return "SUMMARY:\n" + summary.get().getSummary() 
                    + "\n\nRECENT MESSAGES:\n" 
                    + formatMessages(recentMessages);
            }
        }
        
        return formatMessages(recentMessages);
    }
    
    private int estimateTokens(List<Message> messages) {
        return messages.stream()
            .mapToInt(m -> m.getContent().length() / 4)
            .sum();
    }
}
```

---

### **4.2 Entity & Repository Updates**

```java
@Entity
public class ConversationSummary {
    @Id @GeneratedValue
    private Long id;
    
    private Long conversationId;
    
    @Column(columnDefinition = "TEXT")
    private String summary;
    
    private int messageCountAtTime;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
}

@Repository
public interface ConversationSummaryRepository extends JpaRepository<ConversationSummary, Long> {
    Optional<ConversationSummary> findFirstByConversationIdOrderByCreatedAtDesc(Long conversationId);
    
    @Query("SELECT s FROM ConversationSummary s WHERE s.conversationId = ?1 ORDER BY s.createdAt DESC LIMIT 1")
    Optional<ConversationSummary> findLatestByConversationId(Long conversationId);
}
```

---

### **4.3 Context-Aware Chat**

```java
@Service
public class SmartConversationService {
    
    private final ConversationMemoryService memoryService;
    private final ChatClient chatClient;
    
    public MessageDto sendSmartMessage(Long conversationId, String userMessage) {
        // Build context-aware window
        String context = memoryService.buildContextWindow(conversationId, 50_000);
        
        String prompt = """
            Previous conversation context:
            {context}
            
            User: {userMessage}
            
            Respond based on context. If context is a summary, treat it as background.
        """
        .replace("{context}", context)
        .replace("{userMessage}", userMessage);
        
        String aiResponse = chatClient.prompt()
            .user(prompt)
            .call()
            .content();
        
        // Save and return
        Message msg = new Message();
        msg.setConversation(...);
        msg.setRole("assistant");
        msg.setContent(aiResponse);
        return messageRepository.save(msg);
    }
}
```

---

### **4.4 Phase 4 Project: Persistent Assistant**

**Build a chatbot that remembers conversations.**

**Requirements:**
1. Conversation summarization (automatic after 20+ messages)
2. Context-aware responses
3. Dashboard showing conversation history
4. Ability to list/delete conversations

**Deliverables:**
1. ConversationMemoryService
2. Auto-summarization (triggered by message count)
3. New endpoints:
   - `GET /api/conversations/{id}/summary`
   - `GET /api/conversations` (list all)
   - `DELETE /api/conversations/{id}`
4. Tests for context window logic

---

---

# **PHASE 5 & 6: Embeddings & Vector Database**
**Duration:** 4 weeks | **Effort:** 18–25 coding sessions

### **5.1 What Are Embeddings?**

Embeddings convert text into vectors (lists of numbers) such that semantically similar texts have similar vectors.

```
Text: "dog"       → [0.2, 0.1, 0.8, ...]  (768D vector)
Text: "canine"    → [0.21, 0.09, 0.79, ...]  (similar vector)
Text: "car"       → [0.9, 0.3, 0.1, ...]  (different vector)

Similarity("dog", "canine") ≈ 0.99 (cosine similarity)
Similarity("dog", "car") ≈ 0.42
```

**Use cases:**
- Semantic search (find relevant chunks in a document)
- Recommendations (similar products)
- Clustering (group conversations by topic)

---

### **5.2 Spring AI Embeddings**

```yaml
spring:
  ai:
    openai:
      embedding:
        model: text-embedding-3-small
```

```java
@Service
public class EmbeddingService {
    
    private final EmbeddingModel embeddingModel;
    
    public float[] embed(String text) {
        EmbeddingResponse response = embeddingModel.embedForResponse(List.of(text));
        return response.getResult().getOutput().get(0);
    }
    
    public double cosineSimilarity(float[] a, float[] b) {
        double dotProduct = 0;
        double normA = 0;
        double normB = 0;
        
        for (int i = 0; i < a.length; i++) {
            dotProduct += a[i] * b[i];
            normA += a[i] * a[i];
            normB += b[i] * b[i];
        }
        
        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
```

---

### **5.3 PostgreSQL + pgvector**

#### **Setup pgvector Extension**
```sql
-- Install extension
CREATE EXTENSION IF NOT EXISTS vector;

-- Create vector table
CREATE TABLE documents (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    embedding vector(1536),  -- OpenAI embeddings are 1536D
    metadata JSONB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create index for fast similarity search
CREATE INDEX ON documents USING ivfflat (embedding vector_cosine_ops) WITH (lists = 100);
```

#### **Entity**
```java
@Entity
@Table(name = "documents")
public class Document {
    
    @Id @GeneratedValue
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    @Column(columnDefinition = "vector(1536)")
    private float[] embedding;  // pgvector column
    
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> metadata;  // Source file, page number, etc.
    
    @CreationTimestamp
    private LocalDateTime createdAt;
}
```

#### **Repository with Vector Search**
```java
@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    
    // Native query for vector similarity search
    @Query(value = """
        SELECT d.* FROM documents d
        ORDER BY d.embedding <-> ?1::vector
        LIMIT ?2
    """, nativeQuery = true)
    List<Document> searchSimilar(float[] queryEmbedding, int limit);
}
```

---

### **5.4 Chunking Strategy**

Documents are split into overlapping chunks before embedding.

```java
@Service
public class DocumentChunkingService {
    
    public List<DocumentChunk> chunkDocument(String title, String content) {
        int chunkSize = 500;          // characters per chunk
        int overlapSize = 50;         // overlapping characters
        List<DocumentChunk> chunks = new ArrayList<>();
        
        for (int i = 0; i < content.length(); i += chunkSize - overlapSize) {
            int end = Math.min(i + chunkSize, content.length());
            String chunkText = content.substring(i, end);
            
            DocumentChunk chunk = new DocumentChunk();
            chunk.setTitle(title);
            chunk.setContent(chunkText);
            chunk.setStartIndex(i);
            chunk.setEndIndex(end);
            chunks.add(chunk);
        }
        
        return chunks;
    }
}

// Better: Split on sentence boundaries
public List<DocumentChunk> chunkBySentence(String title, String content, int maxSentencesPerChunk) {
    String[] sentences = content.split("(?<=[.!?])\\s+");
    List<DocumentChunk> chunks = new ArrayList<>();
    
    StringBuilder currentChunk = new StringBuilder();
    for (String sentence : sentences) {
        currentChunk.append(sentence).append(" ");
        
        if (currentChunk.length() > 1000) {
            chunks.add(createChunk(title, currentChunk.toString()));
            currentChunk.setLength(0);
        }
    }
    
    if (currentChunk.length() > 0) {
        chunks.add(createChunk(title, currentChunk.toString()));
    }
    
    return chunks;
}
```

---

### **5.5 RAG Pipeline (Retrieval-Augmented Generation)**

```
┌─────────────────────────────────┐
│ Question: "How to train arms?"  │
└────────────┬────────────────────┘
             │
       ┌─────▼─────┐
       │ Embedding │  Convert to vector
       │ Layer     │
       └─────┬─────┘
             │
       ┌─────▼─────────────────┐
       │ Vector DB Search      │  Find top-K similar chunks
       │ (pgvector)            │
       └─────┬─────────────────┘
             │
       ┌─────▼──────────────────────┐
       │ Retrieved Chunks:          │
       │ "Bicep curls: 3x10 reps"   │
       │ "Tricep dips: 2x12 reps"   │ 
       └─────┬──────────────────────┘
             │
       ┌─────▼──────────────────────────┐
       │ Augment Prompt:                │
       │ "Context: [chunks above]       │
       │  Question: How to train arms?" │
       └─────┬──────────────────────────┘
             │
       ┌─────▼──────────┐
       │ LLM Generation │
       │ (with context) │
       └─────┬──────────┘
             │
       ┌─────▼──────────────────────┐
       │ Response:                  │
       │ "Based on your documents:  │
       │  Try bicep curls and       │
       │  tricep dips..."           │
       └────────────────────────────┘
```

**Implementation:**
```java
@Service
public class RagService {
    
    private final DocumentRepository docRepo;
    private final EmbeddingService embeddingService;
    private final ChatClient chatClient;
    
    public String answerWithRag(String question) {
        // 1. Embed question
        float[] questionEmbedding = embeddingService.embed(question);
        
        // 2. Retrieve relevant chunks
        List<Document> relevantDocs = docRepo.searchSimilar(questionEmbedding, 5);  // Top 5
        
        // 3. Build augmented prompt
        String context = relevantDocs.stream()
            .map(Document::getContent)
            .collect(Collectors.joining("\n\n---\n\n"));
        
        String augmentedPrompt = String.format("""
            You are a helpful assistant. Answer the question based on the provided context.
            If the context doesn't contain the answer, say so.
            
            Context:
            %s
            
            Question: %s
            """, context, question);
        
        // 4. Generate response with LLM
        return chatClient.prompt()
            .user(augmentedPrompt)
            .call()
            .content();
    }
}
```

---

### **5.6 Phase 5 & 6 Project: RAG Knowledge Assistant**

**Build a "Chat with Documents" system.**

**Requirements:**
1. Upload PDF/TXT files
2. Chunk + embed documents
3. Store embeddings in pgvector
4. Retrieve relevant chunks on user query
5. Generate answers from retrieved context

**Endpoints:**
```
POST /api/documents/upload                 → Upload file
GET /api/documents                         → List documents
POST /api/documents/{id}/search?query=...  → Search document
DELETE /api/documents/{id}                 → Delete document
```

**Deliverables:**
1. Document entity + repository with vector search
2. DocumentChunkingService
3. RagService
4. Controllers for upload/search
5. Integration with EmbeddingModel
6. PDF parsing (use Apache PDFBox or similar)

---

---

# **PHASE 7: Tool Calling**
**Duration:** 2–3 weeks | **Effort:** 12–15 coding sessions

### **What's Tool Calling?**
LLM recognizes when to use a tool, returns structured request, you execute it, feed result back.

```
User: "What's the weather in London?"

LLM: "I need to call the weather tool."
     { "tool": "get_weather", "city": "London" }

Agent: Executes get_weather("London") → "Sunny, 15°C"

LLM: "The weather in London is sunny, 15°C"
```

---

### **7.1 Defining Tools**

```java
@Component
public class ToolRegistry {
    
    public static final String WEATHER_TOOL = "get_weather";
    public static final String CALCULATOR_TOOL = "calculator";
    public static final String DATABASE_TOOL = "query_database";
    
    // Tool definitions for LLM
    public List<ToolDefinition> getToolDefinitions() {
        return List.of(
            toolDefinition(WEATHER_TOOL)
                .description("Get weather for a city")
                .inputSchema("""
                    {
                        "type": "object",
                        "properties": {
                            "city": {"type": "string"},
                            "units": {"type": "string", "enum": ["C", "F"]}
                        },
                        "required": ["city"]
                    }
                """)
                .build(),
            
            toolDefinition(CALCULATOR_TOOL)
                .description("Perform arithmetic")
                .inputSchema("""
                    {
                        "type": "object",
                        "properties": {
                            "operation": {"type": "string", "enum": ["+", "-", "*", "/"]},
                            "a": {"type": "number"},
                            "b": {"type": "number"}
                        },
                        "required": ["operation", "a", "b"]
                    }
                """)
                .build()
        );
    }
}
```

---

### **7.2 Executing Tools**

```java
@Service
public class ToolExecutor {
    
    private final WeatherService weatherService;
    private final CalculatorService calculatorService;
    
    public String executeTool(String toolName, JsonObject params) {
        return switch(toolName) {
            case "get_weather" -> {
                String city = params.get("city").getAsString();
                String units = params.has("units") ? params.get("units").getAsString() : "C";
                yield weatherService.getWeather(city, units);
            }
            case "calculator" -> {
                String op = params.get("operation").getAsString();
                double a = params.get("a").getAsDouble();
                double b = params.get("b").getAsDouble();
                yield String.valueOf(calculatorService.calculate(op, a, b));
            }
            default -> "Unknown tool: " + toolName;
        };
    }
}

@Service
public class WeatherService {
    public String getWeather(String city, String units) {
        // Call real weather API (OpenWeatherMap, etc.)
        // Return: "Sunny, 15°C" or similar
        return "Sunny, 15°C in " + city;
    }
}
```

---

### **7.3 Tool-Calling Loop with Spring AI**

Spring AI doesn't have built-in tool calling yet (as of early 2024), so manual implementation:

```java
@Service
public class ToolCallingService {
    
    private final ChatClient chatClient;
    private final ToolRegistry toolRegistry;
    private final ToolExecutor toolExecutor;
    
    public String chatWithTools(String userMessage) {
        List<Message> messages = new ArrayList<>();
        messages.add(new UserMessage(userMessage));
        
        // Call 1: LLM decides which tool(s) to use
        String systemPrompt = buildSystemPrompt();
        String llmResponse = chatClient.prompt()
            .system(systemPrompt)
            .messages(messages)
            .call()
            .content();
        
        // Check if response contains tool call
        ToolCall toolCall = parseToolCall(llmResponse);
        
        if (toolCall == null) {
            // No tool needed, return response directly
            return llmResponse;
        }
        
        // Call 2: Execute tool
        String toolResult = toolExecutor.executeTool(toolCall.name, toolCall.params);
        
        messages.add(new AssistantMessage(llmResponse));
        messages.add(new UserMessage("Tool result: " + toolResult));
        
        // Call 3: LLM generates final response with tool result
        return chatClient.prompt()
            .system(systemPrompt)
            .messages(messages)
            .call()
            .content();
    }
    
    private String buildSystemPrompt() {
        String tools = toolRegistry.getToolDefinitions().stream()
            .map(t -> formatToolDefinition(t))
            .collect(Collectors.joining("\n\n"));
        
        return String.format("""
            You are a helpful assistant with access to tools.
            When you need information, use these tools:
            
            %s
            
            To use a tool, respond with exactly:
            TOOL_CALL: {"tool": "tool_name", "params": {...}}
            
            The user will provide tool results in follow-up messages.
        """, tools);
    }
    
    private ToolCall parseToolCall(String response) {
        if (!response.contains("TOOL_CALL:")) {
            return null;
        }
        
        String json = response.substring(response.indexOf("TOOL_CALL:") + 10);
        JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
        
        return new ToolCall(
            obj.get("tool").getAsString(),
            obj.getAsJsonObject("params")
        );
    }
    
    private record ToolCall(String name, JsonObject params) {}
}
```

---

### **7.4 Phase 7 Project: Personal AI Assistant with Tools**

**Build an agent that can use weather, calculator, database query, web search.**

**Requirements:**
1. Implement 4–5 tools
2. Define tool schemas
3. Implement tool-calling loop
4. Handle multi-turn tool use
5. Graceful error handling

**Deliverables:**
1. ToolRegistry with 4+ tools defined
2. ToolExecutor with all tools wired
3. ToolCallingService orchestration
4. Controller endpoint `/api/chat/with-tools`
5. Tests for each tool + loop logic

---

---

# **PHASE 8: Agents**
**Duration:** 3–4 weeks | **Effort:** 18–25 coding sessions

### **What's an Agent?**
A tool-calling loop with **planning, memory, and autonomy**.

- **Dumb tool calling:** One request → execute tool → done
- **Agent:** Decide what to do next → execute → decide again → repeat until goal achieved

```
User: "Plan a trip to Tokyo for 3 days"

Agent iteration 1:
  - Decide: Need to search flights, hotels, attractions
  - Execute: Search flights Tokyo → results
  - Update memory: "Found JAL flights"

Agent iteration 2:
  - Decide: Now search hotels given flight dates
  - Execute: Search hotels → results
  - Update memory: "Found hotels in Shibuya"

Agent iteration 3:
  - Decide: Search attractions
  - Execute: Search attractions → results
  - Update memory: "Senso-ji, Shibuya Crossing, etc."

Agent iteration 4:
  - Decide: I have enough info, synthesize response
  - Generate: "3-day itinerary: Day 1 - Senso-ji..."
  - Stop
```

---

### **8.1 Agent State Machine**

```java
@Service
public class AgentService {
    
    public interface AgentState {
        AgentAction determineNextAction(AgentContext ctx);
    }
    
    public record AgentContext(
        Long conversationId,
        String originalGoal,
        String toolResults,  // Accumulated results
        int iterationCount,
        LocalDateTime startTime
    ) {}
    
    public record AgentAction(
        String type,          // "TOOL_CALL", "GENERATE", "STOP"
        String toolName,
        Map<String, Object> params
    ) {}
    
    public String executeAgent(String goal) throws Exception {
        AgentContext ctx = new AgentContext(
            null, goal, "", 0, LocalDateTime.now()
        );
        
        for (int i = 0; i < MAX_ITERATIONS; i++) {
            ctx = ctx.withIterationCount(i + 1);
            
            // Determine next action
            AgentAction action = determineNextAction(ctx);
            
            if ("STOP".equals(action.type)) {
                // Generate final response
                return generateFinalResponse(ctx);
            }
            
            if ("TOOL_CALL".equals(action.type)) {
                String result = executeToolAction(action);
                ctx = ctx.withToolResults(ctx.toolResults + "\n" + result);
            }
        }
        
        return "Max iterations reached";
    }
    
    private AgentAction determineNextAction(AgentContext ctx) {
        // Ask LLM: "Given goal, current progress, what's next?"
        String prompt = String.format("""
            Goal: %s
            Progress so far: %s
            
            What should we do next?
            Options:
            - Use a tool (respond: TOOL_CALL: {"tool": "...", "params": {...}})
            - We have enough info, generate response (respond: STOP)
        """, ctx.originalGoal, ctx.toolResults);
        
        String response = chatClient.prompt().user(prompt).call().content();
        
        if (response.contains("STOP")) {
            return new AgentAction("STOP", null, null);
        }
        
        // Parse tool call
        ToolCall tc = parseToolCall(response);
        return new AgentAction("TOOL_CALL", tc.name, tc.params);
    }
    
    private String generateFinalResponse(AgentContext ctx) {
        String prompt = String.format("""
            Original goal: %s
            Here's what we found: %s
            
            Generate a comprehensive response summarizing our findings.
        """, ctx.originalGoal, ctx.toolResults);
        
        return chatClient.prompt().user(prompt).call().content();
    }
}
```

---

### **8.2 Agent Memory**

```java
@Entity
public class AgentMemory {
    @Id @GeneratedValue
    private Long id;
    
    private Long conversationId;
    
    @Column(columnDefinition = "TEXT")
    private String facts;  // Learned facts: "User prefers vegetarian food"
    
    @Column(columnDefinition = "TEXT")
    private String context;  // Long-term context
    
    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}

@Service
public class AgentMemoryService {
    
    public void addFact(Long conversationId, String fact) {
        AgentMemory memory = agentMemoryRepository.findByConversationId(conversationId)
            .orElse(new AgentMemory());
        
        String updated = memory.getFacts() + "\n- " + fact;
        memory.setFacts(updated);
        agentMemoryRepository.save(memory);
    }
    
    public String getContext(Long conversationId) {
        return agentMemoryRepository.findByConversationId(conversationId)
            .map(AgentMemory::getFacts)
            .orElse("");
    }
}
```

---

### **8.3 Guardrails & Safety**

```java
@Service
public class AgentGuardrails {
    
    public boolean isToolCallAllowed(String toolName, Map<String, Object> params) {
        // Prevent dangerous operations
        if ("delete_database".equals(toolName)) {
            return false;  // Never allow
        }
        
        if ("send_email".equals(toolName)) {
            // Only allow if recipient is whitelisted
            String recipient = (String) params.get("to");
            return isWhitelisted(recipient);
        }
        
        return true;
    }
    
    public boolean isResponseAllowed(String response) {
        // Prevent sensitive data leakage
        if (response.contains("API_KEY") || response.contains("password")) {
            return false;
        }
        
        return true;
    }
}
```

---

### **8.4 Phase 8 Project: Multi-Step Agent**

**Build an agent that plans and executes multi-step tasks.**

**Requirements:**
1. Agent loop (determine action, execute, repeat)
2. At least 5 tools
3. Agent memory (learn facts)
4. Guardrails (no dangerous actions)
5. Termination conditions (max iterations, goal achieved)

**Example:** "Plan a week-long hiking trip to Colorado"
- Agent decides: Need weather forecast, trail difficulty, accommodations
- Executes each, accumulates results
- Synthesizes: "Week 1: Rocky Mountain National Park hike, stay in Boulder..."

**Deliverables:**
1. AgentService with main loop
2. AgentMemoryService
3. AgentGuardrails
4. At least 5 tool definitions
5. End-to-end test of multi-step task

---

---

# **PHASE 9: Model Context Protocol (MCP)**
**Duration:** 2 weeks | **Effort:** 8–10 coding sessions

### **What's MCP?**
Standard protocol for AI systems to connect to external tools/data.

```
┌─────────────────┐
│ Claude (client) │
└────────┬────────┘
         │ MCP protocol
┌────────▼────────────────┐
│ Your Spring Boot Server │ (MCP Server)
│ Exposes:               │
│  - Tools               │
│  - Resources           │
│  - Prompts             │
└────────────────────────┘
```

---

### **9.1 MCP Server in Java**

```java
@RestController
@RequestMapping("/mcp")
public class MCPController {
    
    private final ToolRegistry toolRegistry;
    
    // List available tools
    @GetMapping("/tools")
    public ResponseEntity<List<MCPTool>> listTools() {
        List<MCPTool> tools = toolRegistry.getToolDefinitions()
            .stream()
            .map(t -> new MCPTool(t.getName(), t.getDescription(), t.getSchema()))
            .toList();
        return ResponseEntity.ok(tools);
    }
    
    // Call a tool
    @PostMapping("/tools/{toolName}/call")
    public ResponseEntity<MCPToolResult> callTool(
        @PathVariable String toolName,
        @RequestBody Map<String, Object> params
    ) {
        String result = toolRegistry.executeTool(toolName, params);
        return ResponseEntity.ok(new MCPToolResult(toolName, result));
    }
    
    // List resources (read-only data: documents, configs, etc.)
    @GetMapping("/resources")
    public ResponseEntity<List<MCPResource>> listResources() {
        return ResponseEntity.ok(List.of(
            new MCPResource("conversations", "All conversations"),
            new MCPResource("documents", "Knowledge base documents")
        ));
    }
    
    // Read a resource
    @GetMapping("/resources/{resourceName}")
    public ResponseEntity<String> readResource(@PathVariable String resourceName) {
        String content = resourceRepository.getContent(resourceName);
        return ResponseEntity.ok(content);
    }
}

public record MCPTool(String name, String description, String schema) {}
public record MCPToolResult(String tool, String result) {}
public record MCPResource(String name, String description) {}
```

---

### **9.2 Phase 9 Project: Simple MCP Server**

**Build a Spring Boot app that exposes tools via MCP.**

**Requirements:**
1. Implement MCP protocol (HTTP-based)
2. Expose 3–5 tools
3. Expose 2–3 resources
4. Documented API

**Deliverables:**
1. MCPController with `/tools`, `/resources` endpoints
2. Tool registry wired in
3. API documentation (Swagger)
4. Test client (curl examples)

---

---

# **PHASE 10: Production Readiness**
**Duration:** 3–4 weeks | **Effort:** 18–25 coding sessions

### **10.1 Reliability Patterns**

```java
@Service
public class ResilientLLMService {
    
    private final ChatClient chatClient;
    private static final int MAX_RETRIES = 3;
    private static final Duration INITIAL_BACKOFF = Duration.ofSeconds(1);
    
    // Retry with exponential backoff
    public String chatWithRetry(String message) {
        for (int attempt = 0; attempt < MAX_RETRIES; attempt++) {
            try {
                return chatClient.prompt()
                    .user(message)
                    .call()
                    .content();
            } catch (ApiException ex) {
                if (attempt < MAX_RETRIES - 1) {
                    long delayMs = INITIAL_BACKOFF.toMillis() * (1L << attempt);  // 1s, 2s, 4s
                    Thread.sleep(delayMs);
                } else {
                    throw ex;
                }
            }
        }
        throw new RuntimeException("Failed after retries");
    }
    
    // Timeout
    public String chatWithTimeout(String message) {
        try {
            return CompletableFuture.supplyAsync(() ->
                chatClient.prompt().user(message).call().content()
            )
            .get(30, TimeUnit.SECONDS);  // 30 second timeout
        } catch (TimeoutException ex) {
            log.warn("LLM call timed out");
            return "Request timed out. Please try again.";
        }
    }
    
    // Fallback
    public String chatWithFallback(String message) {
        try {
            return chatClient.prompt().user(message).call().content();
        } catch (Exception ex) {
            log.error("LLM failed, using fallback", ex);
            return getFallbackResponse(message);
        }
    }
    
    private String getFallbackResponse(String message) {
        // Simple rule-based response
        if (message.toLowerCase().contains("weather")) {
            return "I'm unable to check weather right now. Please try again later.";
        }
        return "I'm currently unavailable. Please try again later.";
    }
    
    // Circuit breaker (prevent cascading failures)
    private AtomicInteger failureCount = new AtomicInteger(0);
    private AtomicLong lastFailureTime = new AtomicLong(0);
    
    public boolean isCircuitOpen() {
        if (failureCount.get() > 5) {
            // If more than 5 failures in last 60 seconds, open circuit
            long timeSinceLastFailure = System.currentTimeMillis() - lastFailureTime.get();
            return timeSinceLastFailure < 60_000;
        }
        return false;
    }
}
```

---

### **10.2 Security**

```java
@Configuration
public class SecurityConfig {
    
    // API key from secure vault (not hardcoded)
    @Bean
    public String openAiApiKey(@Value("${openai.api-key}") String key) {
        if (key.startsWith("${")) {  // Unresolved placeholder
            throw new IllegalArgumentException("API key not configured");
        }
        return key;
    }
    
    // JWT authentication
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/api/**").authenticated()
                .anyRequest().denyAll()
            )
            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(Customizer.withDefaults())
            )
            .cors(Customizer.withDefaults());
        
        return http.build();
    }
}

// Tool permission checking
@Component
public class ToolSecurityService {
    
    public boolean canUserExecuteTool(String userId, String toolName) {
        User user = userRepository.findById(userId).orElseThrow();
        
        // Check role-based permissions
        if ("delete_all_data".equals(toolName)) {
            return user.hasRole("ADMIN");
        }
        
        if ("send_email".equals(toolName)) {
            return user.hasEmailVerified();
        }
        
        return true;  // Default allow
    }
}

// Prompt injection prevention
@Component
public class PromptSanitizer {
    
    public String sanitize(String userInput) {
        // Remove common injection patterns
        return userInput
            .replaceAll("(?i)system:", "")
            .replaceAll("(?i)ignore previous", "")
            .replaceAll("(?i)forget", "");
    }
}
```

---

### **10.3 Observability**

```java
@Component
@Aspect
public class LLMObservability {
    
    private final MeterRegistry meterRegistry;
    
    @Around("execution(* com.example.ai..*.*(..)))")
    public Object traceAiCall(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = pjp.getSignature().getName();
        
        try {
            Object result = pjp.proceed();
            
            // Record latency
            long duration = System.currentTimeMillis() - startTime;
            meterRegistry.timer("ai.method.duration", "method", methodName)
                .record(duration, TimeUnit.MILLISECONDS);
            
            // Record success
            meterRegistry.counter("ai.method.success", "method", methodName)
                .increment();
            
            log.info("AI call {} completed in {}ms", methodName, duration);
            return result;
        } catch (Exception ex) {
            // Record failure
            meterRegistry.counter("ai.method.error", "method", methodName, "error", ex.getClass().getSimpleName())
                .increment();
            
            log.error("AI call {} failed", methodName, ex);
            throw ex;
        }
    }
    
    // Track token usage and costs
    @Component
    public class TokenUsageTracker {
        
        public void recordUsage(String model, int inputTokens, int outputTokens, double costPerMToken) {
            int totalTokens = inputTokens + outputTokens;
            double cost = (totalTokens / 1_000_000.0) * costPerMToken;
            
            meterRegistry.counter("ai.tokens.input", "model", model).increment(inputTokens);
            meterRegistry.counter("ai.tokens.output", "model", model).increment(outputTokens);
            meterRegistry.counter("ai.cost", "model", model).increment(cost);
            
            log.info("Model {} used {} tokens, cost: ${}", model, totalTokens, String.format("%.6f", cost));
        }
    }
}
```

---

### **10.4 Testing**

```java
@SpringBootTest
class IntegrationTests {
    
    @MockBean
    private ChatClient chatClient;
    
    @Test
    void testAgentCompletes() {
        // Mock LLM response
        when(chatClient.prompt().user(any()).call().content())
            .thenReturn("STOP");
        
        String result = agentService.executeAgent("Plan a trip");
        assertThat(result).isNotEmpty();
    }
}

@DataJpaTest
class RepositoryTests {
    
    @Test
    void testVectorSearch() {
        float[] embedding = new float[1536];
        Arrays.fill(embedding, 0.1f);
        
        Document doc = new Document();
        doc.setTitle("Exercise tips");
        doc.setContent("Push-ups strengthen arms");
        doc.setEmbedding(embedding);
        
        repository.save(doc);
        
        // Search with similar vector
        float[] queryVector = new float[1536];
        Arrays.fill(queryVector, 0.1f);
        
        List<Document> results = repository.searchSimilar(queryVector, 10);
        assertThat(results).hasSize(1);
    }
}
```

---

### **10.5 Deployment**

```dockerfile
# Dockerfile
FROM openjdk:21-jdk-slim

WORKDIR /app

# Copy JAR
COPY target/zeeplive-ai-*.jar app.jar

# Environment variables
ENV SPRING_PROFILES_ACTIVE=prod
ENV OPENAI_API_KEY=${OPENAI_API_KEY}
ENV DATABASE_URL=${DATABASE_URL}

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
```

```yaml
# docker-compose.yml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      OPENAI_API_KEY: ${OPENAI_API_KEY}
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/zeeplive
      SPRING_JPA_HIBERNATE_DDL_AUTO: validate
    depends_on:
      - postgres
      - redis
  
  postgres:
    image: pgvector/pgvector:pg15
    environment:
      POSTGRES_DB: zeeplive
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    volumes:
      - postgres_data:/var/lib/postgresql/data
  
  redis:
    image: redis:7-alpine
    volumes:
      - redis_data:/data

volumes:
  postgres_data:
  redis_data:
```

---

### **10.6 Phase 10 Project: Production AI Platform**

**Capstone: Deploy a complete AI system.**

**Requirements:**
1. All previous features (RAG, agents, tools)
2. Reliability (retries, timeouts, fallbacks)
3. Security (auth, tool permissions, sanitization)
4. Observability (logging, metrics, tracing)
5. Tests (unit + integration + E2E)
6. Dockerized deployment

**Deliverables:**
1. Complete Spring Boot application
2. Dockerfile + docker-compose
3. Observability dashboard (Prometheus + Grafana)
4. Production checklist:
   - API rate limiting
   - CORS configured
   - Error handling comprehensive
   - Audit logging
   - Database backups
   - Health checks (`/actuator/health`)
5. Deployment guide

---

---

# **Final Learning Path Timeline (5–6 Months)**

| Month | Week | Phase | Focus |
|-------|------|-------|-------|
| **Month 1** | 1–2 | Phase 0 | Java fundamentals, HTTP, concurrency |
| | 3–4 | Phase 1 (start) | Spring Core, DI, annotations |
| **Month 2** | 5–6 | Phase 1 | REST API, JPA, PostgreSQL |
| | 7–8 | Phase 2 | LLM concepts, tokenization, prompt engineering |
| **Month 3** | 9–10 | Phase 3 | Spring AI, ChatClient, first AI app |
| | 11–12 | Phase 4 | Conversation memory, summarization |
| **Month 4** | 13–14 | Phase 5–6 | Embeddings, RAG, pgvector |
| | 15–16 | Phase 7 | Tool calling, schema definitions |
| **Month 5** | 17–18 | Phase 8 | Agent loop, planning, multi-step execution |
| | 19–20 | Phase 9 | MCP protocol, external tool integration |
| **Month 6** | 21–22 | Phase 10 (start) | Reliability, security, observability |
| | 23–24 | Phase 10 | Testing, deployment, production readiness |

---

# **What You'll Have Built**

1. **Project #1: Spring Boot + PostgreSQL CRUD API** (Week 4)
2. **Project #2: AI Chat API** (Week 10)
3. **Project #3: Persistent AI Assistant** (Week 12)
4. **Project #4: RAG Knowledge Assistant** (Week 16)
5. **Project #5: Tool-Calling Agent** (Week 18)
6. **Project #6: Multi-Step Planning Agent** (Week 20)
7. **Project #7: MCP Server** (Week 22)
8. **Project #8: Production AI Platform** (Week 24)

---

# **Key Principles**

✅ **Code from Day 1** — No theory-only weeks  
✅ **Hands-on immersion** — 40 min coding per session  
✅ **Iterate projects** — Build incrementally, refactor  
✅ **Test as you go** — Unit + integration tests  
✅ **Document learning** — 10 min notes per session  
✅ **Bridge Android knowledge** — Map Kotlin/Android to Java/Spring  

---

**You're a native Android developer with strong fundamentals. This roadmap assumes that and accelerates you to production AI engineering in 6 months. Start coding immediately.**
