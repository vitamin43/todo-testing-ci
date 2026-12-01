# To-do App – Automated Testing & CI/CD

A full-stack task management application focused on **automated testing, code quality, and CI/CD**. Developed as a team university project.

## Tech Stack

| Area | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot, Spring Security, Maven |
| Frontend | Next.js, React, TypeScript |
| Database | H2 |
| Backend testing | JUnit 5, Mockito |
| Frontend testing | Jest, React Testing Library |
| Code quality | JaCoCo, SonarQube Cloud, Checkstyle, ESLint, Prettier |
| CI/CD | GitLab CI, GitHub Actions |

## Testing & CI/CD

- **JUnit & Mockito:** Backend unit tests covering application logic, error handling, and access control.
- **Jest & React Testing Library:** Frontend component and interaction tests.
- **JaCoCo:** Backend code coverage measurement with an HTML report uploaded as a GitHub Actions artifact.
- **Checkstyle, ESLint & Prettier:** Automated static checks and formatting validation.
- **SonarQube Cloud:** Code analysis integrated into GitHub Actions, including JaCoCo coverage results.
- **GitLab CI:** Original pipeline for builds, tests, formatting, linting, and SonarQube analysis.
- **GitHub Actions:** Backend and frontend builds, automated tests, code checks, coverage reporting, and SonarQube analysis.

**Explore the implementation:**

- [Backend tests](Backend/src/test/)
- [Frontend tests](frontend/__tests__/)
- [Original GitLab CI configuration](.gitlab-ci.yml)
- [GitHub Actions workflow](.github/workflows/ci.yml)
- [SonarQube Cloud analysis](https://sonarcloud.io/project/overview?id=vitamin43_todo-testing-ci)

## Project Structure

```text
Backend/            Spring Boot application and tests
frontend/           Next.js application and tests
.github/workflows/  GitHub Actions configuration
.gitlab-ci.yml      Original GitLab CI pipeline
```

## Run Tests Locally

Requires Java 21, Maven, Node.js 22, and npm.

**Backend (JUnit and JaCoCo):**

```bash
cd Backend
./mvnw clean verify
```

The local JaCoCo HTML report is generated at `Backend/target/site/jacoco/index.html` (relative to the repository root).

**Frontend (Jest):**

```bash
cd frontend
npm ci
npm test -- --ci --watch=false --runInBand
```

## Start the Application

**Backend:**

```bash
cd Backend
./mvnw spring-boot:run
```

**Frontend (in another terminal):**

```bash
cd frontend
npm ci
npm run dev
```

Frontend: `http://localhost:3000` · Backend: `http://localhost:8080`

**Note:** The repository uses a local demo configuration. Configure a strong `JWT_SECRET` before deploying it outside a local development environment.
