# AI Chat & Knowledge Assistant (Spring AI)

A production-minded AI engineering assistant built with **Java 21**, **Spring Boot**, and **Spring AI**. This project is developed incrementally from core LLM integration to stateful memory, Retrieval-Augmented Generation (RAG), and agentic tool calling.

---

## Features & Roadmap

- [x] **Milestone 1: Core Chat API**
  - Synchronous REST chat completions via `ChatClient`
  - Real-time token streaming using Server-Sent Events (SSE)
  - Strongly-typed structured outputs mapped directly to Java records
- [ ] **Milestone 2: Sessions, Memory & Advisors**
  - Multi-turn conversation memory scoped by session/conversation ID
  - Custom pre/post-call Advisors for logging, guardrails, and prompt hygiene
- [ ] **Milestone 3: Document RAG (Retrieval-Augmented Generation)**
  - ETL ingestion pipeline for Markdown, PDF, and text files
  - Embeddings and vector similarity search to ground answers in project documents
- [ ] **Milestone 4: Tool Calling & Model Context Protocol (MCP)**
  - Java function/tool registration and external MCP server integration
- [ ] **Milestone 5: Production Polish**
  - Integration tests, observability metrics, and Docker Compose setup

---

## Tech Stack

- **Java 21**
- **Spring Boot 4.x**
- **Spring AI 2.x**
- **Maven**
- **Project Reactor** (for SSE streaming)

---

## Getting Started

### Prerequisites

- JDK 21 or higher
- Maven 3.9+ (or use the included `./mvnw` wrapper)
- An OpenAI API key (or a local [Ollama](https://ollama.com/) instance)

### 1. Clone the Repository

```bash
git clone [https://github.com/Nagaraj471/Ai-chat-Assistant.git](https://github.com/Nagaraj471/Ai-chat-Assistant.git)
cd Ai-chat-Assistant
