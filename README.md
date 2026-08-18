# TP 2 — Architecture SOAP

Travail pratique consacré aux **services web SOAP** et à la communication entre plusieurs composants d'une architecture distribuée.

Le cas d'étude est organisé autour d'un système d'agence/hôtel avec un client et un module commun.

## Structure

```text
.
├── agence/             # composant agence
├── client/             # client consommant les services
├── common/             # éléments partagés
├── hotel/              # composant/service hôtel
├── RAPPORT TP2 ARCHI.md
└── Rapport TP2 ...pdf  # version PDF du compte rendu
```

## Objectif

Le dépôt permet d'étudier :

- la définition et l'exposition de services SOAP ;
- l'échange de données entre composants ;
- la séparation des responsabilités entre client, agence et hôtel ;
- le fonctionnement d'une petite architecture distribuée.

## Documentation

Le fichier `RAPPORT TP2 ARCHI.md` et sa version PDF constituent la documentation détaillée du TP : architecture, étapes de mise en place et résultats.

Pour exécuter le projet, ouvrez les modules concernés dans votre environnement Java et suivez l'ordre de lancement indiqué dans le rapport.
