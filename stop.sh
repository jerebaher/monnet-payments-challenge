#!/bin/bash

echo "🛑 Stopping Digital Art Gallery API..."
echo "===================================="

# Stop and remove containers
if command -v docker-compose &> /dev/null; then
    docker-compose down --volumes
else
    docker compose down --volumes
fi

echo "✅ Digital Art Gallery API has been stopped and containers removed."
echo ""
echo "To start the application again, run: ./start.sh"