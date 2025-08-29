#!/bin/bash

echo "🎨 Digital Art Gallery API - Docker Setup"
echo "========================================"

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker and try again."
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null && ! docker compose version &> /dev/null; then
    echo "❌ Docker Compose is not installed. Please install Docker Compose and try again."
    exit 1
fi

echo "✅ Docker and Docker Compose are installed"

# Stop and remove existing containers
echo "🧹 Cleaning up existing containers..."
docker-compose down --volumes --remove-orphans 2>/dev/null || docker compose down --volumes --remove-orphans 2>/dev/null

# Build and start the application
echo "🚀 Building and starting the Digital Art Gallery API..."
if command -v docker-compose &> /dev/null; then
    docker-compose up --build -d
else
    docker compose up --build -d
fi

# Wait for services to be ready
echo "⏳ Waiting for services to start..."
sleep 30

# Check if services are running
if docker ps | grep -q "digital-art-gallery-app"; then
    echo ""
    echo "🎉 Digital Art Gallery API is now running!"
    echo ""
    echo "📊 Available endpoints:"
    echo "   • API Base URL:       http://localhost:8080"
    echo "   • Swagger UI:         http://localhost:8080/swagger-ui.html"
    echo "   • API Docs (JSON):    http://localhost:8080/v3/api-docs"
    echo "   • Health Check:       http://localhost:8080/actuator/health"
    echo ""
    echo "🗄️  Database:"
    echo "   • MySQL Server:       localhost:3306"
    echo "   • Database:           digital_art_gallery"
    echo "   • Username:           gallery_user"
    echo "   • Password:           gallery_password"
    echo ""
    echo "📱 Quick Test Endpoints:"
    echo "   • Get all artists:    curl http://localhost:8080/api/artists"
    echo "   • Get all artworks:   curl http://localhost:8080/api/artworks"
    echo ""
    echo "To stop the application, run: ./stop.sh"
else
    echo "❌ Failed to start the application. Check logs with:"
    echo "   docker-compose logs"
    exit 1
fi