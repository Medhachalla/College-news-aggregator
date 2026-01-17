# College News Aggregator

A full-stack news aggregation platform  built with Spring Boot (Backend) and React + Vite (Frontend).

## Quick Start with Docker

The easiest way to run this project is using Docker Compose. This will start all services (MongoDB, Backend, and Frontend) automatically.

### Prerequisites

- Docker and Docker Compose installed on your system
- For Docker installation instructions, visit: [https://docs.docker.com/get-docker/](https://docs.docker.com/get-docker/)

### Steps to Run

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd college-news-aggregator
   ```

2. **Start all services with Docker Compose**
   ```bash
   docker-compose up --build
   ```

   This command will:
   - Build the backend and frontend Docker images
   - Start MongoDB database
   - Start the Spring Boot backend API
   - Start the React frontend
   - Set up all necessary connections between services

3. **Access the application**
   - **Frontend**: Open your browser and go to [http://localhost:5173](http://localhost:5173)
   - **Backend API**: Available at [http://localhost:8080/api](http://localhost:8080/api)
   - **MongoDB**: Running on port 27017 (accessible from Docker network)

4. **Stop the services**
   ```bash
   docker-compose down
   ```
   
   To also remove volumes (database data):
   ```bash
   docker-compose down -v
   ```

## 📋 Project Structure

```
college-news-aggregator/
├── backend/              # Spring Boot backend application
│   ├── src/             # Java source code
│   ├── pom.xml          # Maven dependencies
│   └── Dockerfile       # Backend container configuration
├── frontend/            # React + Vite frontend application
│   ├── src/             # React source code
│   ├── package.json     # NPM dependencies
│   └── Dockerfile       # Frontend container configuration
└── docker-compose.yml   # Orchestrates all services
```

## Manual Setup (Without Docker)

If you prefer to run the services manually without Docker:

### Backend Setup

1. **Prerequisites**
   - Java 21 or higher
   - Maven 3.6+
   - MongoDB running locally or connection string

2. **Install dependencies and run**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```

3. **Configuration**
   - Backend runs on port `8080`
   - MongoDB connection can be configured in `src/main/resources/application.yml`
   - Default MongoDB URI: `mongodb://localhost:27017/cbitnews`

### Frontend Setup

1. **Prerequisites**
   - Node.js 18+ and npm

2. **Install dependencies and run**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

3. **Configuration**
   - Frontend runs on port `5173`
   - API URL is configured in `src/services/api.js`
   - Default API URL: `http://localhost:8080/api`

## 🔧 Environment Variables

### Backend (via docker-compose.yml)

- `MONGODB_URI`: MongoDB connection string (default: `mongodb://mongodb:27017/cbitnews`)
- `APP_SEED`: Whether to seed initial data (default: `false`)

### Frontend (via docker-compose.yml build args)

- `VITE_API_URL`: Backend API URL (default: `http://localhost:8080/api`)

To change these, edit the `docker-compose.yml` file.

## 📝 Features

- News aggregation and display
- User authentication and authorization
- Post creation and management
- Club and Alumni profiles
- Following system
- Admin verification system

##  Troubleshooting

### Port Already in Use

If you get an error that a port is already in use:

1. **Check what's using the port**
   ```bash
   # For Linux/Mac
   lsof -i :8080  # Backend
   lsof -i :5173  # Frontend
   lsof -i :27017 # MongoDB
   
   # For Windows
   netstat -ano | findstr :8080
   ```

2. **Stop the conflicting service or change ports in docker-compose.yml**

### Docker Build Fails

1. **Clean Docker cache**
   ```bash
   docker-compose down
   docker system prune -a
   docker-compose up --build
   ```

2. **Check Docker logs**
   ```bash
   docker-compose logs backend
   docker-compose logs frontend
   ```

### Frontend Can't Connect to Backend

- Ensure both services are running: `docker-compose ps`
- Check that the API URL in the frontend matches the backend URL
- Verify network connectivity: `docker network ls`

### Database Connection Issues

- Ensure MongoDB container is running: `docker-compose ps`
- Check MongoDB health: `docker-compose logs mongodb`
- Verify connection string matches the service name in docker-compose.yml


**Note**: This project uses Docker Compose for easy deployment. All services are containerized and will work consistently across different environments.
