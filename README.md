# TP 15 : Conteneurisation avec Docker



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


