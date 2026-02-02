# Health Advisor AI 🏥💻

A comprehensive, secure, and smart health advisory platform built with Spring Boot, Java, and Gemini AI.

## Features
- **Smart AI Advisor**: Integrated with Google Gemini for natural language health support.
- **MCP Plugin System**: Modular tool-use architecture featuring:
  - `Advice Database`: 50+ curated health tips.
  - `Prescription Expert`: Interpretation of medical prescriptions for patient care.
- **Premium Web Interface**: Stunning glassmorphism-styled chat UI.
- **Enterprise Security**: JWT-based authentication with role-based access control.
- **Full Observability**: Integrated with Prometheus, Grafana, and ELK Stack for real-time monitoring.

## Tech Stack
- **Backend**: Spring Boot 3.x, Spring Security, JPA/H2.
- **AI**: Gemini AI (via Direct REST Integration).
- **Frontend**: Vanilla HTML/CSS/JS (Modern Design).
- **DevOps**: Docker, Docker Compose, Jenkins, Terraform.

## Getting Started

### Prerequisites
- JDK 17+
- Maven
- Docker & Docker Compose
- Gemini API Key

### Setup
1. **Clone the Repo**:
   ```bash
   git clone https://github.com/yourusername/health-advisor.git
   cd health-advisor
   ```
2. **Configure Environment**:
   Create a `.env` file in the root directory (this file is ignored by Git).
   Add your Gemini API key:
   ```env
   GEMINI_API_KEY=your_actual_key_here
   ```
   *Note: If no key is provided, the advisor will run in 'Local Mode' using the internal Knowledge Base.*
3. **Run with Docker**:
   ```bash
   docker-compose up -d
   ```
4. **Access the App**:
   Open [http://localhost:8081](http://localhost:8081)

## Architecture
```mermaid
graph TD
    A[User] -->|Browser| B[Spring Boot Web UI]
    B -->|REST| C[Security Layer - JWT]
    C -->|Auth Success| D[AiAdvisorService]
    D -->|Tool Selection| E{MCP Plugins}
    E -->|Database| F[AdvicePlugin]
    E -->|Prescription| G[PrescriptionPlugin]
    D -->|Augmented Content| H[Gemini LLM]
    H -->|Response| A
```

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
[MIT](https://choosealicense.com/licenses/mit/)
