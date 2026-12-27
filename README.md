# TP 15 — Spring Boot avec Docker et MySQL

Cette application enregistre des visites et affiche leur nombre. Elle utilise H2 en mémoire pour les essais sans MySQL et MySQL 8 avec Docker Compose.

Prérequis : Java 17, Maven et Docker avec Compose.

## 1. Compiler et lancer le JAR

```bash
mvn clean package
java -jar target/springdocker-0.0.1-SNAPSHOT.jar
```

Ouvrir [localhost:8080](http://localhost:8080), puis arrêter avec Ctrl+C pour libérer le port.

## 2. Construire et tester l’image

Le Dockerfile copie le JAR dans /app et lance Java 17 sur le port 8080.

```bash
docker build -t ens/springdocker:1.0 .
docker images
docker run -d -p 8080:8080 --name spring-app ens/springdocker:1.0
docker logs -f spring-app
```

Quitter les logs avec Ctrl+C, puis supprimer le conteneur de test.

```bash
docker stop spring-app
docker rm spring-app
```

## 3. Démarrer avec MySQL

Copier .env.example vers .env et renseigner les deux mots de passe avec des valeurs distinctes. Compose attend que MySQL accepte les requêtes avant de lancer Spring Boot.

```bash
docker compose up -d
docker compose ps
docker compose logs -f
```

## 4. Vérifier la persistance

Ouvrir [localhost:8080](http://localhost:8080). Vérifier que MySQL apparaît, cliquer sur **Enregistrer une visite** et relever le compteur. MySQL est accessible localement sur le port 3306.

```bash
docker compose down
docker compose up -d
```

Actualiser la page. Le compteur doit garder sa valeur grâce au volume mysql-data. Utiliser `docker compose down` pour arrêter les services en conservant le volume.

## Capture du lancement

Capture réelle prise dans Chrome après la recréation des conteneurs. La visite enregistrée avant l’arrêt est toujours présente dans MySQL.

![Application Spring Boot connectée à MySQL](lancement.png)

[Consulter le test Docker sur GitHub Actions](https://github.com/ilhamayouchi/tp15Security/actions/runs/52125741932)
