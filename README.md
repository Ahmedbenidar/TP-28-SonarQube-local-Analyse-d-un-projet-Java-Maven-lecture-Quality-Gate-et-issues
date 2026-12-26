# TP 28 — SonarQube local : analyse d'un projet Java Maven

Installation de **SonarQube** sous Docker, création du projet et du token, analyse du projet
Maven (`mvn clean verify sonar:sonar`) avec couverture **JaCoCo**, puis lecture du **Quality Gate**
et des issues.

## Quality Gate — Passed

0 bug, 0 vulnérabilité, 0 code smell, couverture 78.7 %, 0 % de duplication.

![Quality Gate](screenshots/01-quality-gate.png)

## Analyse Maven + exécution de l'application

![Build et exécution](screenshots/02-build-analyse-execution.png)

## Issues du projet

![Issues](screenshots/03-issues.png)

## Contenu du projet

```text
tp28-sonarqube-quality-gate
├── pom.xml                                    # Spring Boot 3.3 + JaCoCo + config sonar.*
├── src/main/java/com/emsi/tp28/               # DistributionApplication, NoteController, NoteService
├── src/test/java/com/emsi/tp28/               # NoteServiceTest (4 tests)
└── screenshots/
```

## Exécution

```bash
docker run -d --name sonarqube -p 9000:9000 \
  -v sonarqube_data:/opt/sonarqube/data \
  -v sonarqube_logs:/opt/sonarqube/logs \
  -v sonarqube_extensions:/opt/sonarqube/extensions \
  sonarqube:lts-community

mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=<TOKEN>
java -jar target/tp28-sonarqube-1.0.0.jar
```
