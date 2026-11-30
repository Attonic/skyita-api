# 🚀 Onboarding Guide: How to run Skylta locally

Welcome to Skylta! This guide will help you set up your development environment and run the project locally in under 30 minutes.

## 📋 Prerequisites

Before you start, please ensure you have the following installed:
*   **Java 21**: (Required by the project. You can download it via IDE or from Oracle/Adoptium).
*   **Docker Desktop**: (Required to run the database).

## 🛠️ Step-by-step Setup

### 1. Clone the Repository
```bash
git clone https://github.com/dayday-1/skyita-api.git
cd skyita-api
```
💡 Note: Replace dayday-1 with your own GitHub username.
### 2. Start the Database (Docker)
We use Docker Compose to spin up the PostgreSQL database.
```bash
docker compose up -d db
```
Tip: If you encounter network timeouts (especially in China), configure a Docker registry mirror.

### 3. Run the Application
   You can run the application directly using the Maven wrapper:
```bash
./mvnw spring-boot:run
```
✅ Verify the Environment
Once the application is running, verify it by accessing these endpoints:
Health Check: Open http://localhost:8080/actuator/health in your browser. It should return {"status":"UP"}.
![img.png](images/img.png)
Swagger UI: Open http://localhost:8080/swagger-ui.html to see the API documentation.
![img_1.png](images/img_1.png)

🚧 Common Issues & Troubleshooting
Issue1: Fatal error compiling: 错误: 不支持发行版本 21 
- Confirm that the JDK versions are consistent across the three locations of "idea" and are set to version 21
![JDK配置截图.png](images/img_2.png)
![JDK配置截图2.png](images/img_3.png)

Solution: Make sure you set the Project SDK in your IDE to JDK 21. If using the terminal, you may need to temporarily change JAVA_HOME:
```bash
$env:JAVA_HOME="C:\Path\To\Your\jdk-21"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
```
Issue2: Docker pull timeout
Solution: Configure Docker Desktop registry-mirrors to use a domestic mirror.
![Docker配置截图](images/img_4.png)