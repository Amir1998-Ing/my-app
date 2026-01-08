@echo off
echo Building agriculteur-service Docker image...
docker build -t agriculteur-service:latest .
echo Build completed!
pause