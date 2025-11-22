# Service Hôtel

Ce service gère les instances d'hôtels partenaires. Chaque instance d'hôtel est configurée via un profil Spring Boot.

## Configuration par profils

Les informations de chaque hôtel sont stockées dans des fichiers de configuration dédiés situés dans `src/main/resources/` :

- `application-novotel_paris_les_halles.properties` - Port 9001
- `application-maison_albar_hotels_le_pont_neuf.properties` - Port 9002
- `application-hotel_ducs_de_bourgogne.properties` - Port 9003
- `application-mercure_montpellier_centre_comedie.properties` - Port 9004
- `application-citadines_antigone_montpellier.properties` - Port 9005
- `application-residence_les_consuls_de_la_mer.properties` - Port 9006

## Démarrage des instances

Pour démarrer une instance d'hôtel avec un profil spécifique, utilisez la commande suivante :

### Novotel Paris Les Halles (Port 9001)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=novotel_paris_les_halles"
```

### Maison Albar Hotels Le Pont-Neuf (Port 9002)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=maison_albar_hotels_le_pont_neuf"
```

### Hotel Ducs de Bourgogne (Port 9003)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=hotel_ducs_de_bourgogne"
```

### Mercure Montpellier Centre Comedie (Port 9004)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=mercure_montpellier_centre_comedie"
```

### Citadines Antigone Montpellier (Port 9005)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=citadines_antigone_montpellier"
```

### Residence Les Consuls de la Mer (Port 9006)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=residence_les_consuls_de_la_mer"
```
