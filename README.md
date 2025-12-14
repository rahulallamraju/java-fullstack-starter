
# Java Full-Stack Starter (Backend + Frontend + PostgreSQL + Docker + GitHub Actions)

This starter provides a minimal, production-style setup:

- **Backend**: Java Spring Boot (REST API) with JPA/Hibernate
- **Database**: PostgreSQL
- **Frontend**: Nginx serving a simple static page + JS, proxying `/api/*` to the backend
- **Docker**: Multi-stage Dockerfiles + `docker-compose.yml`
- **CI**: GitHub Actions workflows for backend build/test and Docker image build

## Quick start (Docker Compose)
```bash
docker compose up --build
```
- Frontend: http://localhost:8081
- Backend health: http://localhost:8080/api/health
- Todos: GET http://localhost:8080/api/todos

## Local development
1. Start PostgreSQL locally or via Docker:
   ```bash
   docker run -d --name pg -e POSTGRES_DB=todosdb -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 postgres:16
   ```
2. Run backend:
   ```bash
   cd backend
   ./mvnw spring-boot:run
   # or: mvn spring-boot:run
   ```
3. Open frontend (served by nginx in Docker):
   ```bash
   cd frontend
   docker build -t demo-frontend . && docker run -p 8081:80 --link pg demo-frontend
   ```

## Project structure
```
java-fullstack-starter/
├── backend/                # Spring Boot app
├── frontend/               # Nginx + static JS app, proxies /api to backend
├── docker-compose.yml
├── .github/workflows/
└── README.md
```

## Notes
- The backend seeds a couple of TODOs on startup.
- Nginx proxies requests from `/api/*` to the backend service so the browser avoids CORS.
- Update credentials in `docker-compose.yml` if needed.

## Common commands
- Tear down: `docker compose down -v` (removes containers + volumes)
- Rebuild only backend: `docker compose build backend && docker compose up backend`

