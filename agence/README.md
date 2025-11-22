# Service Agence

Ce service gère les instances d'agences de voyage. Chaque instance d'agence est configurée via un profil Spring Boot.

## Configuration par profils

Les informations de chaque agence sont stockées dans des fichiers de configuration dédiés situés dans `src/main/resources/` :

- `application-voyages_etoiles.properties` - Port 8080
- `application-horizon_bleu.properties` - Port 8081
- `application-destinations_privilege.properties` - Port 8082

## Démarrage des instances

Pour démarrer une instance d'agence avec un profil spécifique, utilisez la commande suivante :

### Voyages Etoiles (Port 8080)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=voyages_etoiles"
```

### Horizon Bleu (Port 8081)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=horizon_bleu"
```

### Destinations Privilège (Port 8082)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=destinations_privilege"
```