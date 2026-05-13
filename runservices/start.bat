@echo off

set JAVA17="C:\Program Files\Java\jdk-17\bin\java.exe"
echo Starting Eureka Server...
start "" /b %JAVA17% -jar eureka-server-0.0.1-SNAPSHOT.jar


timeout /t 15

echo Starting Product Service...
start "" /b %JAVA17% -jar product-service-0.0.1-SNAPSHOT.jar

timeout /t 10

echo Starting Inventory Service...
start "" /b %JAVA17% -jar inventory-service-0.0.1-SNAPSHOT.jar

timeout /t 10

echo Starting Order Service...
start "" /b %JAVA17% -jar order-service-0.0.1-SNAPSHOT.jar

timeout /t 10

echo Starting API Gateway...
start "" /b %JAVA17% -jar api-gateway-0.0.1-SNAPSHOT.jar

echo All services in one  command window.