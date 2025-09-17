#!/bin/bash

# Startup script for hexagonal orders application with Docker MySQL

echo "🚀 Starting Hexagonal Orders Application with Docker MySQL"
echo "================================================="

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker is not running. Please start Docker first."
    exit 1
fi

# Navigate to docker directory
cd "$(dirname "$0")/docker"

# Check if .env file exists, if not create from example
if [ ! -f .env ]; then
    echo "📝 Creating .env file from .env.example"
    cp .env.example .env
    echo "✅ Created .env file. You can modify it if needed."
fi

# Start MySQL container
echo "🐳 Starting MySQL container..."
docker compose up -d

# Wait for MySQL to be ready
echo "⏳ Waiting for MySQL to be ready..."
sleep 10

# Check if MySQL is healthy
if docker compose exec mysql mysqladmin ping -u root -proot --silent; then
    echo "✅ MySQL is ready!"
else
    echo "❌ MySQL is not responding. Check logs with: docker compose logs mysql"
    exit 1
fi

# Go back to project root
cd ..

echo "🌐 Services available:"
echo "  - MySQL: localhost:3306"
echo "  - phpMyAdmin: http://localhost:8081"
echo ""
echo "🔑 Database credentials:"
echo "  - Root: root/root"
echo "  - App User: orders_app/secure_password"
echo "  - Database: orders_db"
echo ""
echo "🏃 Starting Spring Boot application..."
echo "================================================="

# Start the Spring Boot application
./mvnw spring-boot:run