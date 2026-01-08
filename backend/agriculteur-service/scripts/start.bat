@echo off
echo Starting agriculteur-service with Docker Compose...
docker-compose up -d
echo Services started:
echo - MySQL: localhost:3307
echo - Agriculteur Service: localhost:8089
pause