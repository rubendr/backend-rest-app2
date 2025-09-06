# Start Eureka Server Cluster
Write-Host "Starting Eureka Server Cluster..." -ForegroundColor Green
Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd eureka-server && mvn spring-boot:run"
# Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd eureka-server-2 && mvn spring-boot:run"
# Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd eureka-server-3 && mvn spring-boot:run"

# Wait for Eureka servers to start
Write-Host "Waiting for Eureka servers to initialize..." -ForegroundColor Yellow
Start-Sleep -Seconds 10

# Start Config Server
Write-Host "Starting Config Server..." -ForegroundColor Green
Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd config-server && mvn spring-boot:run"

# Wait for Config Server to start
Start-Sleep -Seconds 5

# Start API Gateway
Write-Host "Starting API Gateway..." -ForegroundColor Green
Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd api-gateway && mvn spring-boot:run"

# Start Microservices
Write-Host "Starting Microservices..." -ForegroundColor Green
Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd user-service && mvn spring-boot:run"
Start-Process -NoNewWindow -FilePath "cmd.exe" -ArgumentList "/c cd order-service && mvn spring-boot:run"

Write-Host "All services are starting in separate windows..." -ForegroundColor Cyan
Write-Host "Eureka Dashboard: http://localhost:8761" -ForegroundColor Yellow
Write-Host "API Gateway: http://localhost:8080" -ForegroundColor Yellow
Write-Host "User Service: http://localhost:8081" -ForegroundColor Yellow
Write-Host "Order Service: http://localhost:8082" -ForegroundColor Yellow
