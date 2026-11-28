# KMS Scrum – To-do-Anwendung mit automatisierten Tests

Hochschulprojekt aus **Konzepte moderner Softwareentwicklung (KMS)**, Wintersemester 2024/25. Im Mittelpunkt dieser Übung standen **automatisierte Tests, Codequalität und CI/CD**. Die Anwendung ist eine Aufgabenverwaltung mit Anmeldung und persönlichen To-dos.

## Funktionen

- Registrierung und Anmeldung
- Aufgaben erstellen, bearbeiten und löschen
- Aufgaben sortieren und priorisieren (Prioritätsmarkierung in der damaligen Version nur clientseitig)

## Technologien

| Bereich | Verwendet |
| --- | --- |
| Backend | Java 21, Spring Boot 3.3.5, Maven, H2, Spring Security / JWT |
| Frontend | Next.js 15, React 18, TypeScript |
| Backend-Tests | JUnit 5, Mockito |
| Frontend-Tests | Jest, React Testing Library |
| Testabdeckung | JaCoCo im Maven-Build konfiguriert |
| Codequalität | Checkstyle, ESLint, Prettier, SonarQube in der ursprünglichen GitLab-CI-Konfiguration |
| CI/CD | Originale `.gitlab-ci.yml`; ergänzter GitHub-Actions-Workflow |

## Testschwerpunkte

**Backend:** `Backend/src/test/` enthält Tests der Aufgabenlogik, darunter Anlegen, Bearbeiten, Sortieren und Zugriffskontrolle bei nicht berechtigten Nutzern. Repositories werden mit Mockito gemockt. Ein weiterer Test prüft den Spring-Anwendungskontext.

**Frontend:** `frontend/__tests__/` enthält Komponenten- und Interaktionstests für Login, Registrierung, Aufgabenpriorisierung und -sortierung. Externe Anfragen und Browserfunktionen werden für Tests gemockt.

## Tests lokal ausführen

**Voraussetzungen:** JDK 21, Maven und Node.js 22 mit npm.

Backend:

```bash
cd Backend
./mvnw clean verify
```

Frontend (in einem zweiten Terminal):

```bash
cd frontend
npm ci
npm test -- --ci --watch=false --runInBand
```

Die Maven-Konfiguration enthält JaCoCo; nach erfolgreichem `verify` ist der Coverage-Report unter `Backend/target/site/jacoco/index.html` zu finden.

## Lokal starten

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

Frontend: <http://localhost:3000> · Backend: <http://localhost:8080>

Die lokale H2-Datenbank wird neu angelegt. Das ursprüngliche Datenbankabbild ist aus dieser öffentlichen Kopie entfernt. Das Backend enthält einen **nur für die lokale Demo** vorgesehenen JWT-Standardschlüssel; für jede echte Bereitstellung muss `JWT_SECRET` mit einem eigenen starken Wert gesetzt werden.

## CI/CD

- **GitLab:** `.gitlab-ci.yml` stammt aus der Hochschulübung und beschreibt Build, Formatierung, Linting, Tests und SonarQube-Analyse. Einzelne Jobs waren auf `master` beschränkt bzw. durften fehlschlagen.
- **GitHub Actions:** `.github/workflows/ci.yml` wurde für die öffentliche Projektpräsentation ergänzt und führt Backend-Build/Tests sowie Frontend-Jest-Tests aus.

Die Konfiguration beschreibt die vorgesehenen Prüfungen. Ein erfolgreicher GitHub-Run sollte nach dem Hochladen unter **Actions** überprüft werden.

## Einordnung

Dies ist ein **gemeinschaftlich entwickeltes Hochschulprojekt**, keine produktiv betriebene Anwendung. Der Quellcode dokumentiert die damalige Umsetzung; die GitHub-Action und diese README wurden für die öffentliche Präsentation ergänzt. Die Projektarbeit wurde von mehreren Studierenden gemeinsam durchgeführt.
