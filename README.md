# Hexagonal Orders Application

A Spring Boot application demonstrating hexagonal architecture (ports and adapters pattern) for order management.

## Architecture

This application follows the hexagonal architecture pattern with clear separation of concerns:

- **Domain Layer**: Core business logic and entities
- **Application Layer**: Use cases and service orchestration  
- **Infrastructure Layer**: External adapters (REST API, Database, etc.)
- **Shared Layer**: Common utilities and configurations

## Features

- ✅ Create orders with multiple items
- ✅ Confirm orders with payment processing
- ✅ Retrieve orders and order history
- ✅ Async payment processing simulation
- ✅ Email notification system
- ✅ REST API with proper error handling
- ✅ MySQL database with Flyway migrations

## Quick Start with Docker

The easiest way to run the application is using the provided Docker setup:

```bash
# Start MySQL and the application
./start-with-docker.sh

# Stop all services
./stop-docker.sh
```

This will:
1. Start MySQL container with phpMyAdmin
2. Wait for database to be ready
3. Start the Spring Boot application

**Services Available:**
- **Application**: http://localhost:8080/api/orders
- **phpMyAdmin**: http://localhost:8081 (root/root)

## Manual Setup

### Prerequisites

- Java 21+
- Maven 3.6+
- MySQL 8.0+ (or use Docker setup)

### Database Setup

#### Option 1: Use Docker (Recommended)
```bash
cd docker
docker-compose up -d
```

#### Option 2: Manual MySQL Installation
See [MYSQL_SETUP.md](MYSQL_SETUP.md) for detailed instructions.

### Running the Application

```bash
# Compile the application
./mvnw clean compile

# Run the application
./mvnw spring-boot:run

# Run with production profile
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

## API Endpoints

### Create Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer-123",
    "items": [
      {
        "productId": "product-1",
        "productName": "Laptop",
        "price": 999.99,
        "quantity": 1
      }
    ]
  }'
```

### Get All Orders
```bash
curl http://localhost:8080/api/orders
```

### Get Order by ID
```bash
curl http://localhost:8080/api/orders/{orderId}
```

### Confirm Order
```bash
curl -X POST http://localhost:8080/api/orders/{orderId}/confirm
```

## Project Structure

```
src/
├── main/java/com/example/orders/
│   ├── domain/                 # Domain entities and business logic
│   ├── application/           # Use cases and services
│   ├── infrastructure/        # External adapters
│   │   ├── adapter/
│   │   │   ├── in/web/       # REST controllers and DTOs
│   │   │   └── out/          # Database repositories
│   │   └── config/           # Spring configuration
│   └── shared/               # Common utilities
└── resources/
    ├── application.yml        # Development configuration
    ├── application-prod.yml   # Production configuration
    └── db/migration/         # Flyway SQL scripts
```

## Database Configuration

### Development (application.yml)
- Uses simple root/root credentials
- Auto-creates database
- Detailed logging enabled

### Production (application-prod.yml)
- Uses environment variables for security
- SSL enabled
- Optimized logging

**Environment Variables for Production:**
```bash
export DB_USERNAME=orders_app
export DB_PASSWORD=secure_password
```

## Docker Services

### MySQL Database
- **Port**: 3306
- **Database**: orders_db
- **Root Password**: root
- **App User**: orders_app/secure_password

### phpMyAdmin
- **Port**: 8081
- **URL**: http://localhost:8081

## Development

### Testing
```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=OrderServiceTest
```

### Build
```bash
# Clean and compile
./mvnw clean compile

# Package JAR
./mvnw clean package

# Skip tests during build
./mvnw clean package -DskipTests
```

## Technology Stack

- **Framework**: Spring Boot 3.5.5
- **Java**: 21
- **Build Tool**: Maven
- **Database**: MySQL 8.0
- **Migration**: Flyway
- **Container**: Docker & Docker Compose
- **Architecture**: Hexagonal (Ports & Adapters)

## Documentation

- [MySQL Setup Guide](MYSQL_SETUP.md)
- [Docker Setup Guide](docker/README.md)
- [Original Spring Boot Guide](HELP.md)

## Contributing

1. Follow hexagonal architecture principles
2. Keep domain logic isolated from infrastructure
3. Write tests for each layer
4. Use meaningful commit messages
5. Update documentation as needed

## License

This project is for educational purposes demonstrating hexagonal architecture patterns.