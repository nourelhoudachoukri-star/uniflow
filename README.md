# UniFlow - Gestion des étudiants et des formations

API REST Java 21 / Spring Boot avec PostgreSQL. Trois entités liées : Etudiant ← Inscription → Formation.

## Prérequis
Git, Docker Desktop, Java 21, Maven, Google Chrome (tests Selenium) et Minikube (Kubernetes).

## Lancement avec Docker Compose
```powershell
git clone https://github.com/nourelhoudachoukri-star/uniflow.git
cd uniflow
Copy-Item .env.example .env   # puis modifier DB_PASSWORD
docker compose up --build -d
```
- Application : http://localhost:8080
- Swagger : http://localhost:8080/swagger-ui/index.html
- Logs : `docker compose logs web`
- Arrêt (les données sont conservées) : `docker compose down`

## Recherche
- Par nom : `GET /api/etudiants?nom=lina`
- Par formation : `GET /api/etudiants?formation=cyber`

## Tests
```powershell
mvn -B test
```
Tests JUnit, Cucumber et Selenium. Rapport : `target/cucumber-report.html`.

## Kubernetes
Les commandes complètes sont dans [kubernetes/README.md](kubernetes/README.md).

## Intégration continue
GitHub Actions (`.github/workflows/ci.yml`) lance les tests à chaque push et pull request.