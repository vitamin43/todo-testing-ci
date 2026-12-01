# To-do App – Automated Testing & CI/CD

Full-Stack-To-do-Anwendung mit Schwerpunkt auf **automatisierten Tests, Codequalität und CI/CD**. Entwickelt als Hochschulprojekt im Team.

## Tech-Stack

| Bereich | Technologien |
|---|---|
| Backend | Java 21, Spring Boot, Spring Security, Maven |
| Frontend | Next.js, React, TypeScript |
| Datenbank | H2 |
| Backend-Testing | JUnit 5, Mockito |
| Frontend-Testing | Jest, React Testing Library |
| Codequalität | JaCoCo, SonarQube, Checkstyle, ESLint, Prettier |
| CI/CD | GitLab CI, GitHub Actions |

## Testing & CI/CD

Im Projekt wurden automatisierte Backend- und Frontend-Tests sowie verschiedene Verfahren zur Qualitätssicherung eingesetzt.

- **JUnit & Mockito:** Unit-Tests für die Anwendungslogik, einschließlich Fehlerfällen und Zugriffsrechten
- **Jest & React Testing Library:** Komponenten- und Interaktionstests im Frontend
- **JaCoCo:** Messung und Auswertung der Backend-Testabdeckung
- **Checkstyle, ESLint & Prettier:** Statische Codeprüfungen und Formatierung
- **SonarQube:** Codequalitätsanalyse in der ursprünglichen GitLab-CI-Konfiguration
- **GitLab CI:** Automatisierte Builds, Tests und Qualitätsprüfungen
- **GitHub Actions:** Automatisierte Backend- und Frontend-Tests bei Pushes und Pull Requests

**Technische Einblicke:**

- [Backend-Tests](Backend/src/test/)
- [Frontend-Tests](frontend/__tests__/)
- [GitLab-CI-Konfiguration](.gitlab-ci.yml)
- [GitHub-Actions-Workflow](.github/workflows/ci.yml)

## Projektstruktur

```text
Backend/           Spring-Boot-Anwendung
frontend/          Next.js-Anwendung
.github/workflows/ GitHub Actions
.gitlab-ci.yml     Ursprüngliche CI/CD-Pipeline
```

## Lokal ausführen

**Backend**

Voraussetzungen: Java 21 und Maven.

```bash
cd Backend
./mvnw clean verify
```

**Frontend**

Voraussetzungen: Node.js 22 und npm.

```bash
cd frontend
npm ci
npm test -- --ci --watch=false --runInBand
```

### Anwendung starten

Backend:

```bash
cd Backend
./mvnw spring-boot:run
```

Frontend:

```bash
cd frontend
npm ci
npm run dev
```

Die Anwendung ist anschließend unter `http://localhost:3000` erreichbar. Das Backend verwendet standardmäßig Port `8080`.

**Hinweis:** Das Repository enthält eine lokale Demo-Konfiguration. Für den produktiven Einsatz sind unter anderem eigene JWT-Zugangsdaten erforderlich.
