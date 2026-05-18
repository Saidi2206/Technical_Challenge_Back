# Nomow Internship - Backend

A Spring Boot REST API application for the Nomow Internship project, built with Java 17, Spring Data JPA, and PostgreSQL. Includes AI-powered company information retrieval using the Groq API.

## 📋 Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **PostgreSQL 13+** (or Docker)
- **Docker** and **Docker Compose** (optional, for containerized setup)
- **Groq API Key** (for AI features) - [.env](https://console.groq.com)

## 🚀 How to Run the Project

### Option 1: Run with Docker Compose (Recommended)

This will start both PostgreSQL database and the Spring Boot application in Docker containers.

```bash
cd Nomow_Internship_Back
docker-compose up -d
```

The API will be available at: `http://localhost:8085`

To stop the services:
```bash
docker-compose down
```

### Option 2: Run Locally with Maven

#### 1. Database Setup

First, ensure PostgreSQL is running. You can either:
- Use a local PostgreSQL installation
- Or start a PostgreSQL container:
  ```bash
  docker run -d \
    --name postgres_db \
    -e POSTGRES_DB=mydb \
    -e POSTGRES_USER=myuser \
    -e POSTGRES_PASSWORD=mypassword \
    -p 5432:5432 \
    postgres:17
  ```

#### 2. Configure Environment Variables

Create or update `src/main/resources/application.properties`:
```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/mydb
spring.datasource.username=myuser
spring.datasource.password=mypassword
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Groq API Configuration
groq.api.key=YOUR_GROQ_API_KEY_HERE(.env)
```

#### 3. Build and Run

```bash
cd Nomow_Internship_Back

# Compile the project
mvn clean compile

# Run the application
mvn spring-boot:run
```

The API will be available at: `http://localhost:8085`

## 🔧 Technical Choices

### Backend Stack
- **Framework**: Spring Boot 4.0.6 - Modern Java web framework with built-in REST support
- **Language**: Java 17 - Latest LTS version with enhanced features and performance
- **ORM**: Spring Data JPA - Simplifies database operations with Hibernate
- **Database**: PostgreSQL 13+ - Robust relational database
- **Build Tool**: Maven - Reliable dependency management and project build
- **Additional Libraries**:
  - **Lombok** - Reduces boilerplate code with annotations
  - **Spring Web MVC** - RESTful web services

### Design Pattern
- **Layered Architecture**:
  - `Controllers/` - Handles HTTP requests and responses
  - `Service/` - Business logic and data processing
  - `Repository/` - Data access layer (Spring Data JPA)
  - `Entity/` - Domain models mapped to database tables

## AI Tools Used

### Groq API Integration
- **Provider**: Groq Cloud
- **Model**: llama-3.3-70b-versatile
- **Purpose**: Question-answering about companies using the `AiService`
- **Endpoint**: `/Company/ask/{id}` - POST request with company ID and question
- **Features**:
  - Contextual responses based on company data (name, sector, country, employees, description)
  - Fast inference using Groq's optimized LLM infrastructure
  - Brief 2-3 sentence responses for concise answers

**Example Request**:
```bash
curl -X POST http://localhost:8085/Company/ask/1 \
  -H "Content-Type: application/json" \
  -d '{"question": "What does this company do?"}'
```

## 📍 Project Structure

```
src/
├── main/
│   ├── java/com/example/nomow_internship_back/
│   │   ├── Controllers/
│   │   │   └── CompanyController.java         # REST API endpoints
│   │   ├── Entity/
│   │   │   └── Company.java                   # JPA entity (database model)
│   │   ├── Repository/
│   │   │   └── CompanyRepository.java         # Data access using Spring Data JPA
│   │   └── Service/
│   │       ├── CompanyService.java            # Business logic for companies
│   │       ├── AiService.java                 # AI integration with Groq API
│   │       └── ICompanyService.java           # Service interface
│   └── resources/
│       └── application.properties             # Configuration
└── test/
    └── java/                                  # Unit tests
```

## API Endpoints

### Company Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/Company` | Get all companies |
| GET | `/Company/getbyid/{id}` | Get company by ID |
| POST | `/Company/add` | Create new company |
| GET | `/Company/search?name=&sector=` | Search by name/sector |
| DELETE | `/Company/delete/{id}` | Delete company |

### AI Features
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/Company/ask/{id}` | Ask AI question about company |

**Request Body for Add Company**:
```json
{
  "name": "Company Name",
  "sector": "Technology",
  "country": "France",
  "description": "Company description",
  "foundedYear": 2020,
  "employeeCount": 50
}
```

## ⚙️ Building a Docker Image

```bash
docker build -t nomow-backend:latest .
```

Then run it:
```bash
docker run -p 8085:8085 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/mydb \
  -e SPRING_DATASOURCE_USERNAME=myuser \
  -e SPRING_DATASOURCE_PASSWORD=mypassword \
  -e GROQ_API_KEY=YOUR_GROQ_API_KEY \
  nomow-backend:latest
```

## ⚠️ Troubleshooting

- **Connection refused on port 5432**: Ensure PostgreSQL is running
- **Port 8085 already in use**: Change the port in `application.properties` or kill the process using the port
- **Maven build fails**: Run `mvn clean install` to refresh dependencies

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
