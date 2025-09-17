#!/bin/bash

# Stop script for hexagonal orders application Docker services

echo "🛑 Stopping Hexagonal Orders Application Services"
echo "================================================"

# Navigate to docker directory
cd "$(dirname "$0")/docker"

# Stop Docker services
echo "🐳 Stopping Docker containers..."
docker compose down

echo "✅ All services stopped!"
echo ""
echo "💡 To start again, run: ./start-with-docker.sh"
echo "💡 To remove all data, run: docker compose down -v"