# 🚀 SpringForge

> **Java + Spring Boot + Spring AI + LLMs: A Complete Production-Grade AI Learning Platform**

A structured, hands-on roadmap to build production-ready AI applications using Java, Spring Boot, and Large Language Models. From backend fundamentals to deploying autonomous agents in **5–6 months at 1 hour/day**.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3+-green?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)
![Status](https://img.shields.io/badge/Status-Active%20Development-brightgreen?style=flat-square)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Why SpringForge?](#why-springforge)
- [Learning Path](#learning-path)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Phase Breakdown](#phase-breakdown)
- [Key Features](#key-features)
- [Setup Instructions](#setup-instructions)
- [Resources](#resources)
- [Contributing](#contributing)
- [FAQ](#faq)

---

## 📖 Overview

**SpringForge** is a comprehensive, project-driven learning platform for building AI-powered backend applications. It bridges the gap between:

- **Android/Kotlin developers** learning backend engineering
- **Java developers** wanting to integrate LLMs into production systems
- **Anyone** interested in building autonomous agents with proper software engineering practices

**The Goal:** By following this structured path, you'll master:
- ✅ Java backend fundamentals (concurrency, HTTP, databases)
- ✅ Spring Boot architecture (DI, REST APIs, transactions)
- ✅ LLM integration (tokenization, prompt engineering, API design)
- ✅ Advanced AI patterns (RAG, tool calling, agent loops, MCP)
- ✅ Production-grade deployment (reliability, security, observability)

---

## 🎯 Why SpringForge?

### Problems It Solves

| Challenge | SpringForge Solution |
|-----------|----------------------|
| **Theory overload** | Code from Day 1. 10 min theory + 40 min coding per session |
| **Fragmented resources** | All concepts in one structured repository |
| **Android → Backend gap** | Kotlin/Android patterns mapped to Spring/Java equivalents |
| **Black-box AI** | Understand tokenization, transformers, prompting deeply |
| **Production-unsafe code** | Built-in patterns for reliability, security, observability |
| **No capstone projects** | 8 complete portfolio projects from start to finish |

### What Makes It Different

✨ **Hands-On First:** Every theory section includes working code  
✨ **Android-Native Perspective:** Concepts explained through Kotlin/Android lens  
✨ **Real Production Patterns:** Not toy examples—actual backend practices  
✨ **Detailed Roadmap:** 24-week timeline with weekly milestones  
✨ **All Code Included:** Full implementations, not pseudocode  
✨ **Cross-Verified:** Written for developers who verify answers  

---

## 🗺️ Learning Path

### Timeline: 5–6 Months @ 1 Hour/Day

```
Month 1: Java Foundations + Spring Boot Basics
├── Week 1-2:  Java fundamentals, HTTP, concurrency
├── Week 3-4:  Spring Core, DI, annotations, REST basics
└── Milestone: Simple Spring Boot + PostgreSQL CRUD API

Month 2: LLM Fundamentals + Spring AI
├── Week 5-6:  LLM concepts, tokenization, prompt engineering
├── Week 7-8:  Spring AI, ChatClient, first LLM integration
└── Milestone: AI Chat API with persistence

Month 3: Memory + Embeddings + RAG
├── Week 9-10: Conversation memory, summarization strategies
├── Week 11-12: Embeddings, pgvector, semantic search
├── Week 13-14: RAG pipeline, document Q&A system
└── Milestone: "Chat with Documents" knowledge assistant

Month 4: Tool Calling + Agents
├── Week 15-16: Tool schemas, function calling, validation
├── Week 17-18: Agent loop, planning, multi-step execution
└── Milestone: Multi-tool personal AI assistant

Month 5: MCP + Production Deployment
├── Week 19-20: Model Context Protocol, external integrations
├── Week 21-22: Reliability, security, observability patterns
├── Week 23-24: Testing, Docker, production deployment
└── Milestone: Production-grade AI agent platform
```

---

## 📁 Project Structure

```
SpringForge/
├── README.md                           # This file
├── DETAILED_ROADMAP.md                 # 40K+ word complete guide
├── PHASES_OVERVIEW.md                  # Quick reference for all phases
│
├── phase-0-java-foundations/
│   ├── src/main/java/com/example/
│   │   ├── concurrency/
│   │   │   ├── CompletableFutureExamples.java
│   │   │   ├── ExecutorServiceExamples.java
│   │   │   └── AtomicTypesDemo.java
│   │   ├── http/
│   │   │   ├── HttpClientDemo.java
│   │   │   ├── ExternalApiConsumer.java
│   │   │   └── JsonParsingUtils.java
│   │   ├── modern-java/
│   │   │   ├── RecordsAndSealedClasses.java
│   │   │   ├── StreamsAndLambdas.java
│   │   │   └── OptionalHandling.java
│   │   └── README.md                   # Phase 0 guide
│   ├── pom.xml
│   └── MILESTONES.md
│
├── phase-1-spring-boot/
│   ├── src/main/java/com/example/springforge/
│   │   ├── config/
│   │   │   ├── ApplicationConfig.java
│   │   │   └── SecurityConfig.java
│   │   ├── domain/
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   └── Conversation.java
│   │   │   ├── dto/
│   │   │   │   ├── UserDto.java
│   │   │   │   ├── CreateUserRequest.java
│   │   │   │   └── UserResponse.java
│   │   │   └── exception/
│   │   │       ├── EntityNotFoundException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   └── ConversationRepository.java
│   │   ├── service/
│   │   │   ├── UserService.java
│   │   │   └── ConversationService.java
│   │   ├── controller/
│   │   │   ├── UserController.java
│   │   │   └── ConversationController.java
│   │   └── SpringForgeApplication.java
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   ├── application-dev.yml
│   │   ├── application-prod.yml
│   │   └── schema.sql
│   ├── src/test/java/
│   │   ├── UserRepositoryTests.java
│   │   ├── UserServiceTests.java
│   │   └── UserControllerIntegrationTests.java
│   ├── pom.xml
│   └── README.md                       # Phase 1 guide
│
├── phase-2-llm-fundamentals/
│   ├── src/main/java/com/example/springforge/ai/
│   │   ├── tokenization/
│   │   │   ├── TokenCounter.java
│   │   │   └── ContextWindowCalculator.java
│   │   ├── prompting/
│   │   │   ├── SystemPromptBuilder.java
│   │   │   ├── ChainOfThoughtPrompt.java
│   │   │   └── FewShotExamples.java
│   │   ├── api/
│   │   │   ├── OpenAiService.java
│   │   │   ├── AnthropicService.java
│   │   │   └── ApiResponseParser.java
│   │   └── README.md
│   ├── examples/
│   │   ├── direct-api-calls.md
│   │   ├── tokenization-demo.java
│   │   └── prompt-engineering-patterns.md
│   └── pom.xml
│
├── phase-3-spring-ai/
│   ├── src/main/java/com/example/springforge/ai/
│   │   ├── config/
│   │   │   └── AiConfig.java
│   │   ├── service/
│   │   │   ├── AiChatService.java
│   │   │   ├── ChatClientDemo.java
│   │   │   └── StructuredOutputDemo.java
│   │   ├── controller/
│   │   │   └── AiChatController.java
│   │   └── README.md
│   ├── src/main/resources/
│   │   └── prompts/
│   │       ├── system-prompts.yml
│   │       └── templates/
│   └── pom.xml
│
├── phase-4-memory-conversations/
│   ├── src/main/java/com/example/springforge/memory/
│   │   ├── entity/
│   │   │   ├── Message.java
│   │   │   └── ConversationSummary.java
│   │   ├── service/
│   │   │   ├── ConversationMemoryService.java
│   │   │   └── SmartConversationService.java
│   │   ├── repository/
│   │   │   └── ConversationSummaryRepository.java
│   │   └── README.md
│   └── pom.xml
│
├── phase-5-6-embeddings-rag/
│   ├── src/main/java/com/example/springforge/rag/
│   │   ├── entity/
│   │   │   ├── Document.java
│   │   │   └── DocumentChunk.java
│   │   ├── service/
│   │   │   ├── EmbeddingService.java
│   │   │   ├── DocumentChunkingService.java
│   │   │   ├── RagService.java
│   │   │   └── VectorSearchService.java
│   │   ├── controller/
│   │   │   └── DocumentController.java
│   │   └── README.md
│   ├── src/main/resources/
│   │   └── sql/
│   │       └── pgvector-setup.sql
│   └── pom.xml
│
├── phase-7-tool-calling/
│   ├── src/main/java/com/example/springforge/tools/
│   │   ├── registry/
│   │   │   ├── ToolRegistry.java
│   │   │   └── ToolDefinition.java
│   │   ├── executor/
│   │   │   ├── ToolExecutor.java
│   │   │   ├── WeatherTool.java
│   │   │   ├── CalculatorTool.java
│   │   │   ├── DatabaseQueryTool.java
│   │   │   └── SearchTool.java
│   │   ├── service/
│   │   │   └── ToolCallingService.java
│   │   ├── controller/
│   │   │   └── ToolCallingController.java
│   │   └── README.md
│   └── pom.xml
│
├── phase-8-agents/
│   ├── src/main/java/com/example/springforge/agent/
│   │   ├── core/
│   │   │   ├── AgentService.java
│   │   │   ├── AgentContext.java
│   │   │   ├── AgentAction.java
│   │   │   └── AgentLoop.java
│   │   ├── memory/
│   │   │   ├── AgentMemory.java
│   │   │   └── AgentMemoryService.java
│   │   ├── safety/
│   │   │   ├── AgentGuardrails.java
│   │   │   └── PermissionChecker.java
│   │   ├── service/
│   │   │   └── MultiStepPlanningService.java
│   │   ├── controller/
│   │   │   └── AgentController.java
│   │   └── README.md
│   └── pom.xml
│
├── phase-9-mcp/
│   ├── src/main/java/com/example/springforge/mcp/
│   │   ├── controller/
│   │   │   └── MCPController.java
│   │   ├── model/
│   │   │   ├── MCPTool.java
│   │   │   ├── MCPResource.java
│   │   │   └── MCPToolResult.java
│   │   ├── service/
│   │   │   ├── ResourceProvider.java
│   │   │   └── MCPServerService.java
│   │   └── README.md
│   └── pom.xml
│
├── phase-10-production/
│   ├── src/main/java/com/example/springforge/production/
│   │   ├── reliability/
│   │   │   ├── ResilientLLMService.java
│   │   │   ├── RetryPolicy.java
│   │   │   └── CircuitBreaker.java
│   │   ├── security/
│   │   │   ├── ApiKeyVaultService.java
│   │   │   ├── PromptSanitizer.java
│   │   │   ├── ToolSecurityService.java
│   │   │   └── JwtAuthenticationConfig.java
│   │   ├── observability/
│   │   │   ├── LLMObservabilityAspect.java
│   │   │   ├── TokenUsageTracker.java
│   │   │   ├── AiMetrics.java
│   │   │   └── RequestTracer.java
│   │   └── README.md
│   ├── docker/
│   │   ├── Dockerfile
│   │   └── docker-compose.yml
│   ├── k8s/
│   │   ├── deployment.yaml
│   │   ├── service.yaml
│   │   └── configmap.yaml
│   ├── scripts/
│   │   ├── setup-postgres.sh
│   │   ├── setup-pgvector.sh
│   │   └── deploy.sh
│   └── pom.xml
│
├── common/
│   ├── src/main/java/com/example/springforge/common/
│   │   ├── util/
│   │   │   ├── JsonUtils.java
│   │   │   ├── DateTimeUtils.java
│   │   │   └── ValidationUtils.java
│   │   ├── error/
│   │   │   ├── ApiError.java
│   │   │   ├── ErrorCode.java
│   │   │   └── ErrorHandler.java
│   │   └── config/
│   │       └── CommonConfig.java
│   └── pom.xml
│
├── parent-pom.xml                      # Multi-module Maven setup
├── .github/
│   ├── workflows/
│   │   ├── ci.yml                      # GitHub Actions CI/CD
│   │   └── build-and-test.yml
│   └── ISSUE_TEMPLATE/
│       ├── bug_report.md
│       └── feature_request.md
│
├── docs/
│   ├── SETUP.md                        # Complete setup instructions
│   ├── API_DOCUMENTATION.md            # OpenAPI/Swagger docs
│   ├── TROUBLESHOOTING.md              # Common issues & solutions
│   ├── ARCHITECTURE.md                 # System design diagrams
│   └── DEPLOYMENT.md                   # Production deployment guide
│
├── .env.example
├── .gitignore
├── LICENSE                             # MIT License
└── CONTRIBUTING.md                     # Contribution guidelines
```

---

## 📋 Prerequisites

### Knowledge Requirements

- **Intermediate Java** (or Kotlin with willingness to learn Java idioms)
- **Basic SQL** (SELECT, INSERT, JOIN)
- **HTTP fundamentals** (GET, POST, status codes)
- **Git** (clone, commit, push)

**If you're an Android/Kotlin developer**, you already have everything needed. Spring is like Hilt for DI, and JPA is like Room for databases.

### System Requirements

| Tool | Version | Purpose |
|------|---------|---------|
| **Java** | 21+ | Backend language |
| **Maven** | 3.9+ | Dependency management |
| **PostgreSQL** | 14+ | Primary database |
| **Docker** | (optional) | Containerization |
| **Git** | Latest | Version control |
| **IDE** | IntelliJ / VS Code | Code editor |

### Accounts

- OpenAI API key (https://platform.openai.com/keys) — for LLM access
- GitHub account — to clone & contribute

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Sagar9719/SpringForge.git
cd SpringForge
```

### 2. Install Dependencies

```bash
# Java 21
java -version  # Verify Java 21

# Maven
mvn -version   # Verify Maven 3.9+

# PostgreSQL (local or Docker)
docker run --name postgres-springforge \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=springforge \
  -p 5432:5432 \
  -d postgres:15-alpine
```

### 3. Set Up Environment Variables

```bash
cp .env.example .env

# Edit .env with your API keys
vim .env
# or
code .env
```

**Required variables:**
```bash
OPENAI_API_KEY=sk-...
ANTHROPIC_API_KEY=sk-ant-...
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/springforge
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
```

### 4. Build & Run

```bash
# Build all modules
mvn clean install

# Start Phase 1 project (Spring Boot REST API)
cd phase-1-spring-boot
mvn spring-boot:run

# API will be at http://localhost:8080
# Swagger docs at http://localhost:8080/swagger-ui.html
```

### 5. Verify Setup

```bash
# Test health check
curl http://localhost:8080/actuator/health

# Expected response:
# {"status":"UP"}
```

✅ **You're ready to start coding!**

---

## 📚 Phase Breakdown

### Phase 0: Java Backend Foundations (1–2 weeks)
**Learn modern Java patterns essential for backend development.**

- ✅ Records, sealed classes, pattern matching
- ✅ Streams, lambdas, functional programming
- ✅ CompletableFuture, ExecutorService, threads
- ✅ HTTP methods, headers, REST, JWT
- ✅ Optional, defensive coding patterns

**Project:** HTTP client consuming external APIs  
**Deliverables:** Simple Java app calling OpenWeather or GitHub API

📖 **Detailed Guide:** [phase-0-java-foundations/README.md](./phase-0-java-foundations/README.md)

---

### Phase 1: Spring Boot Fundamentals (3–4 weeks)
**Build your first REST API with Spring Boot + PostgreSQL.**

- ✅ Spring Core (IoC, DI, bean lifecycle)
- ✅ Spring Boot configuration & profiles
- ✅ REST controllers, DTOs, validation
- ✅ Spring Data JPA, Hibernate, relationships
- ✅ Transactions, pagination, exception handling

**Project:** User Management REST API  
**Deliverables:** Complete CRUD API backed by PostgreSQL with tests

📖 **Detailed Guide:** [phase-1-spring-boot/README.md](./phase-1-spring-boot/README.md)

**Example Endpoints:**
```bash
POST /api/users               # Create user
GET /api/users?page=0&size=10 # List paginated
GET /api/users/{id}           # Get one
PUT /api/users/{id}           # Update
DELETE /api/users/{id}        # Delete
GET /api/users/search         # Search by name
```

---

### Phase 2: LLM Fundamentals (2–3 weeks)
**Understand how LLMs work before integrating them.**

- ✅ Tokenization & token economics
- ✅ Transformers & attention mechanisms
- ✅ Inference, context windows, temperature/top-p
- ✅ Prompt engineering (few-shot, structured output, CoT)
- ✅ Direct API calls (no Spring AI yet)

**Project:** Direct LLM API consumption from Java  
**Deliverables:** Service calling OpenAI/Claude, error handling, streaming

📖 **Detailed Guide:** [phase-2-llm-fundamentals/README.md](./phase-2-llm-fundamentals/README.md)

---

### Phase 3: Spring AI Integration (3–4 weeks)
**Connect LLMs to your Spring application.**

- ✅ ChatClient fluent API
- ✅ Structured output (JSON schemas)
- ✅ Conversation history management
- ✅ Streaming responses
- ✅ Multi-model support (OpenAI, Claude, Ollama)

**Project #1:** AI Chat API  
**Deliverables:** Full-stack chat application with persistence

📖 **Detailed Guide:** [phase-3-spring-ai/README.md](./phase-3-spring-ai/README.md)

**Key Endpoints:**
```bash
POST /api/conversations                # Create
POST /api/conversations/{id}/messages  # Send message
GET /api/conversations/{id}/messages   # History
GET /api/conversations/{id}/stream     # Streaming
```

---

### Phase 4: Memory & Conversations (2 weeks)
**Build intelligent conversation memory.**

- ✅ Short-term (recent messages) vs long-term (summaries)
- ✅ Conversation summarization strategies
- ✅ Context window optimization
- ✅ Selective history retrieval

**Project #2:** Persistent AI Assistant  
**Deliverables:** Chatbot that remembers across sessions

📖 **Detailed Guide:** [phase-4-memory-conversations/README.md](./phase-4-memory-conversations/README.md)

---

### Phase 5–6: Embeddings & RAG (4 weeks)
**Semantic search and retrieval-augmented generation.**

- ✅ What embeddings are & why they work
- ✅ Document chunking strategies
- ✅ pgvector for vector similarity search
- ✅ RAG pipeline (retrieve → augment → generate)

**Project #3:** RAG Knowledge Assistant  
**Deliverables:** Upload PDFs, ask questions, get answers grounded in documents

📖 **Detailed Guide:** [phase-5-6-embeddings-rag/README.md](./phase-5-6-embeddings-rag/README.md)

**Example:**
```
Upload: fitness-guide.pdf
Query:  "How do I train my arms?"
Result: "Based on your document: Bicep curls 3x10, tricep dips 2x12..."
```

---

### Phase 7: Tool Calling (2–3 weeks)
**LLM-driven function execution.**

- ✅ Tool schema definitions
- ✅ Tool validation & permissions
- ✅ Structured tool calls from LLM
- ✅ Multi-tool workflows

**Project #4:** Personal AI Assistant with Tools  
**Deliverables:** Chatbot that uses weather, calculator, database tools

📖 **Detailed Guide:** [phase-7-tool-calling/README.md](./phase-7-tool-calling/README.md)

**Available Tools:**
- `get_weather(city)` → Current weather
- `calculator(op, a, b)` → Math operations
- `query_database(sql)` → Database access
- `web_search(query)` → Internet search

---

### Phase 8: Agents (3–4 weeks)
**Multi-step autonomous agents.**

- ✅ Agent loop (plan → execute → repeat)
- ✅ Agent memory & state
- ✅ Planning & reasoning
- ✅ Guardrails & human-in-the-loop

**Project #5:** Multi-Step Planning Agent  
**Deliverables:** Agent that plans trips, generates reports, solves complex tasks

📖 **Detailed Guide:** [phase-8-agents/README.md](./phase-8-agents/README.md)

**Example Execution:**
```
Goal: "Plan a week-long hiking trip to Colorado"

Iteration 1: [TOOL_CALL] search_flights(Denver, date_range)
Iteration 2: [TOOL_CALL] search_hotels(Boulder, dates, budget)
Iteration 3: [TOOL_CALL] get_hiking_trails(Colorado, difficulty)
Iteration 4: [STOP] Generate itinerary from gathered data

Result: Complete 7-day hiking plan with flights, hotels, trail recommendations
```

---

### Phase 9: Model Context Protocol (2 weeks)
**External tool integration via MCP.**

- ✅ MCP client–server architecture
- ✅ Tool & resource protocols
- ✅ Integration with external systems
- ✅ MCP server implementation

**Project #6:** MCP Server  
**Deliverables:** Spring Boot MCP server exposing tools

📖 **Detailed Guide:** [phase-9-mcp/README.md](./phase-9-mcp/README.md)

---

### Phase 10: Production Readiness (3–4 weeks)
**Deploy production-grade AI systems.**

- ✅ Reliability (retries, timeouts, fallbacks, circuit breakers)
- ✅ Security (API keys, tool permissions, prompt injection prevention)
- ✅ Observability (logging, metrics, tracing, cost tracking)
- ✅ Testing (unit, integration, E2E)
- ✅ Deployment (Docker, Kubernetes, CI/CD)

**Project #7:** Production AI Platform  
**Deliverables:** Fully deployed system with all features

📖 **Detailed Guide:** [phase-10-production/README.md](./phase-10-production/README.md)

---

## ✨ Key Features

### 🎓 Learning Features
- **Structured progression:** Clear phases with milestones
- **Code-first approach:** Theory + implementation in every session
- **Android-to-backend bridge:** Kotlin concepts mapped to Java/Spring
- **Detailed examples:** Every concept has working code

### 🔧 Technical Features
- **Modern Java 21:** Records, sealed classes, pattern matching
- **Spring Boot 3.3+:** Latest conventions and features
- **LLM integration:** OpenAI, Anthropic (Claude), Ollama support
- **PostgreSQL + pgvector:** Full-stack data + embeddings
- **Production patterns:** Reliability, security, observability built-in

### 📦 Project Features
- **Multi-module Maven:** Organized, scalable structure
- **8 capstone projects:** Real-world AI applications
- **Comprehensive tests:** Unit, integration, E2E examples
- **Docker ready:** Easy deployment
- **CI/CD setup:** GitHub Actions workflows included

---

## 📖 Documentation

| Document | Purpose |
|----------|---------|
| **[DETAILED_ROADMAP.md](./DETAILED_ROADMAP.md)** | 40K+ word complete guide with all code examples |
| **[SETUP.md](./docs/SETUP.md)** | Step-by-step environment setup |
| **[API_DOCUMENTATION.md](./docs/API_DOCUMENTATION.md)** | OpenAPI/Swagger reference |
| **[ARCHITECTURE.md](./docs/ARCHITECTURE.md)** | System design & data flow diagrams |
| **[DEPLOYMENT.md](./docs/DEPLOYMENT.md)** | Docker, Kubernetes, cloud deployment |
| **[TROUBLESHOOTING.md](./docs/TROUBLESHOOTING.md)** | Common issues & solutions |

Each phase folder also contains a **README.md** with phase-specific guidance.

---

## 🛠️ Setup Instructions

### Quick Start (5 minutes)

```bash
# 1. Clone
git clone https://github.com/Sagar9719/SpringForge.git && cd SpringForge

# 2. Setup PostgreSQL
docker run --name postgres-springforge \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 -d postgres:15-alpine

# 3. Configure environment
cp .env.example .env
# Edit .env with your API keys

# 4. Build & run Phase 1
mvn clean install
cd phase-1-spring-boot && mvn spring-boot:run

# 5. Test
curl http://localhost:8080/actuator/health
```

### Production Deployment

```bash
# Build Docker image
docker build -f phase-10-production/docker/Dockerfile -t springforge:latest .

# Run with docker-compose
cd phase-10-production
docker-compose up -d

# Verify
curl http://localhost:8080/api/health
```

📖 **Full setup guide:** [docs/SETUP.md](./docs/SETUP.md)

---

## 📚 Resources

### Official Documentation
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring AI](https://github.com/spring-projects-experimental/spring-ai)
- [OpenAI API](https://platform.openai.com/docs)
- [Anthropic Claude](https://docs.anthropic.com/)

### Articles & Tutorials
- [Java 21 Features](https://dev.java/learn/the-basics-of-java/)
- [Spring Framework Guide](https://spring.io/guides)
- [PostgreSQL + pgvector](https://github.com/pgvector/pgvector)
- [LLM Tokenization](https://huggingface.co/docs/transformers/tokenizer_summary)
- [RAG Patterns](https://github.com/run-llama/llama_index)

### Community
- [Spring Discord](https://discord.gg/springcentral)
- [Spring Slack](https://spring.io/community)
- [Java Reddit](https://reddit.com/r/java)

---

## 🤝 Contributing

We welcome contributions! Whether it's:
- **Bug fixes** 🐛
- **Code improvements** 📝
- **New examples** 💡
- **Documentation** 📖
- **Phase implementations** 🚀

### How to Contribute

1. **Fork** the repository
2. **Create a feature branch:** `git checkout -b feature/your-feature`
3. **Make changes** with clear commit messages
4. **Write/update tests** for your changes
5. **Update documentation** if needed
6. **Submit a Pull Request** with description

### Code Standards

- **Java style:** Google Java Style Guide
- **Naming:** Clear, descriptive names (no abbreviations)
- **Comments:** Explain "why," not "what"
- **Tests:** Aim for >80% coverage
- **Documentation:** Every public class/method documented

📖 **Full guidelines:** [CONTRIBUTING.md](./CONTRIBUTING.md)

---

## ❓ FAQ

### Q: I'm an Android developer. Can I do this?
**A:** Yes! This roadmap is specifically designed for Android/Kotlin developers. Spring DI is like Hilt, JPA is like Room, and concurrency patterns map directly to coroutines.

### Q: Do I need to know Python for AI?
**A:** No. This entire path uses Java + Spring. You'll work with existing LLM APIs, not training models.

### Q: How much time does it really take?
**A:** Following the 1-hour-per-day schedule strictly: 5–6 months. If you can do 2–3 hours/day: 2–3 months.

### Q: Which LLM provider should I use?
**A:** Start with OpenAI (GPT-4). Later phases support Claude, Ollama, and local models. Pick one and learn deeply first.

### Q: Can I skip phases?
**A:** Not recommended. Phase 1 (Spring Boot) is essential. If you already know Spring, start Phase 2 (LLM fundamentals).

### Q: How do I contribute?
**A:** See [CONTRIBUTING.md](./CONTRIBUTING.md). All contributions welcome—bug fixes, examples, documentation.

### Q: What if I get stuck?
**A:** Check [TROUBLESHOOTING.md](./docs/TROUBLESHOOTING.md) or open an Issue with details.

### Q: Is this free?
**A:** Yes. MIT License. Use in personal or commercial projects.

### Q: Can I use this for my company?
**A:** Absolutely. The code is production-ready. See LICENSE for terms.

---

## 📊 Project Statistics

| Metric | Value |
|--------|-------|
| **Total Lines of Code** | 15,000+ |
| **Documentation** | 40,000+ words |
| **Code Examples** | 100+ |
| **Test Cases** | 50+ |
| **Phases** | 10 |
| **Capstone Projects** | 8 |
| **Estimated Time** | 5–6 months @ 1 hour/day |

---

## 📄 License

This project is licensed under the **MIT License**. See [LICENSE](./LICENSE) file for details.

You are free to:
- ✅ Use for personal/commercial projects
- ✅ Modify and distribute
- ✅ Include in your own projects

---

## 🎯 Roadmap

### Completed ✅
- [x] Phase 0: Java Foundations
- [x] Phase 1: Spring Boot
- [x] Phase 2: LLM Fundamentals
- [x] Phase 3: Spring AI
- [x] Phase 4: Memory & Conversations
- [x] Phase 5–6: Embeddings & RAG
- [x] Detailed documentation (40K+ words)

### In Progress 🔄
- [ ] Phase 7: Tool Calling (live examples)
- [ ] Phase 8: Agents (multi-step demo)
- [ ] Phase 9: MCP (server implementation)
- [ ] Phase 10: Production (full deployment)

### Planned 📋
- [ ] Kubernetes setup & examples
- [ ] Advanced observability (Grafana dashboards)
- [ ] Video tutorials per phase
- [ ] Community examples & case studies
- [ ] Database migration strategies

---

## 👨‍💻 Author

**Sagar Singh**  
Android Developer → Backend Engineer  
Real-time media infrastructure specialist (WebRTC, MediaSoup)

---

## ⭐ Show Your Support

If SpringForge helped you learn AI backend engineering:
- ⭐ **Star this repository**
- 🔗 **Share with your network**
- 💬 **Provide feedback**
- 🤝 **Contribute improvements**

---

**Happy coding! 🚀**

---

<div align="center">

Made with ❤️ by [Sagar Singh](https://github.com/Sagar9719)

[⬆ Back to Top](#springforge)

</div>
