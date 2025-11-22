% === Rapport SOAP Spring Boot — version mise à jour ===
\documentclass[12pt,a4paper]{report}

\usepackage[utf8]{inputenc}
\usepackage[T1]{fontenc}
\usepackage[french]{babel}

\usepackage{geometry}
\geometry{margin=2.5cm}

\usepackage{hyperref}
\hypersetup{
    colorlinks=true,
    linkcolor=blue,
    urlcolor=blue,
    pdftitle={Rapport TP SOAP Spring Boot},
    pdfauthor={Léo Ponchon},
    pdfsubject={SOAP avec Spring Boot}
}

\usepackage{graphicx}
\usepackage{setspace}
\usepackage{enumitem}
\usepackage{array}
\usepackage{listings}
\usepackage{xcolor}
\onehalfspacing

\lstdefinestyle{code}{
  language=Java,
  basicstyle=\ttfamily\small,
  keywordstyle=\color{blue!70!black}\bfseries,
  commentstyle=\color{gray!70},
  stringstyle=\color{green!50!black},
  showstringspaces=false,
  frame=tb,
  framerule=0.3pt,
  columns=fullflexible,
  tabsize=2,
  breaklines=true
}

\setcounter{secnumdepth}{0}

\begin{document}

% Page de garde
\begin{titlepage}
    \centering
    \vspace*{2cm}

    \includegraphics[width=0.75\textwidth]{logo.png}\par\vspace{1cm}

    {\Huge {Rapport de TP}\par}
    \vspace{0.5cm}
    {\LARGE SOAP avec Spring Boot\par}
    \vspace{2cm}

    {\Large {Master GL}\\
    Faculté des Sciences\par}
    \vfill

    {Auteur :} Léo Ponchon\\
    {Date :} \today\\
    {Lien dépôt :} \href{https://github.com/LeoPonchon/Depot-TP-2-SOAP}{Depot TP SOAP}


    \vspace{1cm}
\end{titlepage}

\tableofcontents
\newpage

% -----------------
\section{Résumé du projet}

Ce projet consiste à développer une application SOAP complète pour gérer un système de réservation d'hôtels en ligne, en respectant les spécifications du TP. J'ai choisi d'organiser l'architecture en quatre projets Maven :

\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{common} : regroupe les interfaces partagées (PartnerHotelSoapService, AgenceService) ainsi que les classes de transfert de données (HotelOfferSearchResult, HotelReservationSnapshot, etc.)
  \item \textbf{hotel} : contient l'implémentation du service web SOAP pour chaque hôtel, qui gère les disponibilités, les réservations et les tarifs partenaires
  \item \textbf{agence} : le service web SOAP de l'agence de voyage qui agrège les offres des hôtels partenaires et propose des tarifs différenciés
  \item \textbf{client} : l'application cliente web qui permet aux utilisateurs finaux de rechercher et réserver des chambres via les agences
\end{itemize}

Mon implémentation couvre toutes les exigences du TP : services web SOAP pour la consultation des disponibilités et la réservation, gestion des tarifs différenciés par agence partenaire, intégration d'images dans les offres, base de données persistante et interface graphique web. J'ai décidé d'utiliser Spring Boot avec JAX-WS pour faciliter l'intégration SOAP, car ça simplifie beaucoup la configuration et la génération des stubs.

\newpage
% -----------------
\section{Étape 1 — Première version du service hôtel}

L'interface PartnerHotelSoapService regroupe les opérations distantes liées à un hôtel partenaire :

\begin{itemize}[left=0pt,itemsep=2pt]
  \item {retrievePartnerHotelInfo()} : récupération des informations de l'hôtel pour une agence authentifiée
  \item {searchAvailableRooms()} : consultation des disponibilités avec tarifs adaptés à l'agence
  \item {createReservationQuote()} : création d'un devis de réservation
  \item {confirmReservation()} : confirmation et finalisation d'une réservation
  \item {findReservationsByGuest()}, {findReservationById()} : consultation des réservations
  \item {checkReservationModification()}, {applyReservationModification()} : modification de réservation
  \item {cancelReservation()} : annulation d'une réservation
\end{itemize}

Toutes les méthodes déclarent des exceptions SOAP spécifiques (PartnerAuthenticationException, RoomAvailabilityException, InvalidStayPeriodException) pour gérer les erreurs métier de manière structurée, c'est nécessaire pour faire la différence entre les erreurs de validation, d'authentification et les problèmes de disponibilité.
  
HotelServiceImpl implémente PartnerHotelSoapService et est annoté avec @WebService pour exposer le service via SOAP. Chaque instance d'hôtel a sa propre configuration Spring Boot (profil) et son propre port, ce qui permet de déployer plusieurs hôtels indépendamment. Elle contient :

\begin{itemize}[left=0pt,itemsep=2pt]
  \item des données persistantes : chambres, réservations, agences partenaires stockées en base H2
  \item un service de réduction : calcul des tarifs différenciés selon l'agence partenaire
  \item des validations : vérification des dates de séjour, disponibilité des chambres
  \item gestion des images : chaque chambre a une URL d'image retournée dans les offres
\end{itemize}

Pour la sécurité, j'ai implémenté un système d'authentification par token pour les agences partenaires. Chaque agence a un identifiant et un mot de passe qui lui permettent d'accéder aux services de l'hôtel. Le token est vérifié à chaque appel SOAP pour garantir que seules les agences autorisées peuvent consulter les disponibilités et effectuer des réservations.

La classe HotelOfferSearchResult est une classe de transfert de données (DTO) qui circule entre les services via SOAP. Elle contient toutes les informations nécessaires pour présenter une offre : identifiant de chambre, nombre de lits, superficie, prix de base, prix final avec réduction, et URL de l'image. Cette structure montre bien comment SOAP permet de transmettre des objets complexes entre services distants de manière standardisée.

Cette architecture montre bien les deux niveaux de services SOAP. Quand une agence demande une disponibilité, elle reçoit une liste d'offres complètes avec tous les détails nécessaires. Par contre, quand elle confirme une réservation, elle doit passer par deux étapes : d'abord créer un devis (createReservationQuote), puis confirmer avec les informations de paiement (confirmReservation). Ainsi, les données de recherche sont immédiatement disponibles, tandis que les réservations nécessitent une validation en deux temps pour garantir la disponibilité réelle.

\newpage
% -----------------
\section{Étape 2 — Service agence de voyage centralisé}

L'interface AgenceService regroupe les principales opérations de gestion des réservations pour les clients finaux :

\begin{itemize}[left=0pt,itemsep=2pt]
  \item {searchAvailableOffers()} : recherche d'offres auprès de tous les hôtels partenaires avec filtres (ville, dates, prix, étoiles, nombre de personnes)
  \item {bookRoom()} : réservation d'une chambre via un hôtel partenaire
  \item {findReservationsByGuest()}, {findReservationById()} : consultation des réservations d'un client
  \item {checkReservationModification()}, {applyReservationModification()} : modification d'une réservation existante
  \item {cancelReservation()} : annulation d'une réservation
\end{itemize}

Pour stocker les clients et leurs réservations, j'ai utilisé JPA avec H2 (ClientEntity, ReservationClientEntity, OffreClientEntity). Ça permet de garder une trace de toutes les transactions même si les services hôtels sont temporairement indisponibles. Pour gérer les appels SOAP vers les hôtels partenaires, j'ai créé un composant HotelPartenaireStubs qui maintient un cache des stubs JAX-WS pour chaque hôtel, ce qui évite de recréer les clients SOAP à chaque appel.

Les tarifs différenciés sont calculés côté hôtel en fonction du token de l'agence. Chaque agence partenaire a un pourcentage de réduction qui lui est propre, stocké dans la base de données de l'hôtel. Quand l'agence demande des disponibilités, l'hôtel applique automatiquement la réduction correspondante au prix de base de la chambre. Ainsi, différentes agences peuvent proposer les mêmes chambres à des prix différents, ce qui permet une stratégie commerciale flexible.

Côté serveur, j'expose le service AgenceService via JAX-WS avec Spring Boot. La configuration se fait via @WebService et @WebMethod, et Spring Boot génère automatiquement le WSDL et configure l'endpoint SOAP. Le service est accessible via HTTP sur le port configuré (8080, 8081 ou 8082 selon le profil d'agence).

Côté client, j'utilise JAX-WS pour générer les stubs à partir des WSDL des agences. Ça permet d'appeler les méthodes comme si c'étaient des objets locaux, ce qui cache toute la complexité de la sérialisation XML et des appels HTTP. C'est précisément le principe vu en cours d'avoir un framework pour rendre SOAP plus simple à manipuler.

\subsection*{Architecture interface utilisateur : application web Thymeleaf}

Pour l'interface utilisateur, j'ai choisi Thymeleaf avec Spring MVC, un framework web qui s'intègre bien avec Spring Boot. L'interface utilisateur web (templates HTML) permet aux clients finaux de rechercher des offres, réserver des chambres, consulter leurs réservations et les modifier, sans toucher au back-end SOAP.

\newpage
% -----------------
\section{Étape 3 — Interface web et interaction client}

Pour l'interface utilisateur, j'ai choisi Thymeleaf, un moteur de templates qui s'intègre bien avec Spring Boot. J'utilise des contrôleurs Spring MVC (@Controller) pour gérer les routes et les interactions avec les services SOAP.

\subsection*{Composants principaux}

\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{Page de sélection d'agence} : liste des agences disponibles avec sélection
  \item \textbf{Formulaire de recherche} : champs pour ville, dates d'arrivée/départ, intervalle de prix, catégorie d'hôtel (étoiles), nombre de personnes
  \item \textbf{Affichage des offres} : grille de cartes avec image de chambre, nom de l'hôtel, adresse complète (pays, ville, rue, coordonnées GPS), prix final, nombre d'étoiles, nombre de lits, et indication de réduction si applicable
  \item \textbf{Formulaire de réservation} : saisie du nom, prénom, numéro de téléphone et informations de carte de crédit
  \item \textbf{Liste des réservations} : affichage de toutes les réservations d'un client avec possibilité de modification ou annulation
  \item \textbf{Formulaire de modification} : changement des dates ou du nombre de personnes avec vérification de disponibilité
\end{itemize}

\subsection*{Fonctionnalités SOAP intégrées}

\textbf{Gestion des erreurs SOAP :} J'ai mis chaque appel SOAP dans un try/catch pour attraper les exceptions spécifiques (PartnerAuthenticationException, RoomAvailabilityException, etc.). Les erreurs s'affichent via des messages d'erreur dans l'interface, comme ça l'utilisateur voit directement s'il y a un problème de disponibilité, d'authentification ou de validation.

\textbf{Recherche multi-hôtels :} L'interface interroge l'agence SOAP qui elle-même agrège les résultats de tous les hôtels partenaires. Les offres sont affichées avec leurs images, leurs tarifs différenciés et toutes les informations requises (adresse complète, coordonnées GPS, nombre de lits).

\textbf{Réservation en deux étapes :} Quand un client choisit une offre, l'application crée d'abord un devis via createReservationQuote(), puis demande les informations de paiement. Une fois le paiement validé, la réservation est confirmée via confirmReservation(). Cela montre bien comment on peut orchestrer plusieurs appels SOAP depuis une interface web.

\subsection*{Avantages de l'approche Thymeleaf}

Cette architecture montre bien la flexibilité de SOAP : le même service distant peut être utilisé par différents types de clients (interface web, tests automatiques, autres services). Thymeleaf apporte une expérience utilisateur moderne avec un rendu côté serveur, ce qui simplifie l'intégration avec les services SOAP backend.

\newpage
% -----------------
\section{Étape 4 — Intégration d'images dans les offres}

J'ai modifié le service de consultation des disponibilités pour qu'il retourne une URL d'image pour chaque chambre proposée. Chaque chambre a une propriété imageUrl qui pointe vers une image stockée dans le répertoire static/images du service hôtel.

Ce mécanisme montre bien comment SOAP peut transmettre des références à des ressources externes (images) plutôt que les données binaires elles-mêmes. Le client web récupère l'URL via SOAP, puis charge l'image directement depuis le serveur hôtel via HTTP classique. C'est plus efficace que d'encoder l'image en base64 dans le message SOAP.

\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{Stockage} : images dans {src/main/resources/static/images} de chaque service hôtel
  \item \textbf{URL} : génération d'URLs relatives ou absolues selon la configuration
  \item \textbf{Affichage} : l'interface web charge les images directement depuis les serveurs hôtels
  \item \textbf{Gestion d'erreur} : fallback vers une image placeholder si l'image n'est pas disponible
\end{itemize}

Cette configuration permet aux clients de visualiser les chambres avant de réserver, ce qui améliore l'expérience utilisateur. Le service SOAP retourne simplement l'URL, et le client décide comment l'utiliser, ce qui illustre bien le principe de séparation des responsabilités dans une architecture SOAP.

\newpage
% -----------------
\section{Étape 5 — Base de données persistante}

J'ai intégré une base de données H2 pour stocker toutes les données persistantes : chambres, réservations, agences partenaires, clients. Chaque service (hôtel et agence) a sa propre base de données indépendante.

\subsection*{Modèle de données hôtel}

\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{Chambre} : numéro, nombre de lits, superficie, terrasse, prix par nuit, URL image
  \item \textbf{AgencePartenaire} : nom, token d'authentification, pourcentage de réduction
  \item \textbf{Reservation} : dates, nombre de personnes, client, chambre, prix, statut
  \item \textbf{PreReservation} : devis temporaire avant confirmation
\end{itemize}

\subsection*{Modèle de données agence}

\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{Client} : nom, prénom, numéro de téléphone
  \item \textbf{HotelPartenaire} : nom, URL du service SOAP, token d'authentification
  \item \textbf{OffreClient} : offre proposée à un client avec identifiant unique et expiration
  \item \textbf{ReservationClient} : réservation confirmée avec référence hôtel
\end{itemize}

\subsection*{Initialisation des données}

J'ai créé un DatabaseInitializer qui charge les données de base au démarrage : chambres pour chaque hôtel, agences partenaires avec leurs tokens, et quelques réservations de test. Ça permet de démarrer rapidement sans avoir à configurer manuellement chaque instance.

\subsection*{Persistance JPA}

J'utilise JPA/Hibernate pour la persistance, avec des entités annotées @Entity et des repositories Spring Data. Les relations entre entités (Reservation → Chambre, Reservation → AgencePartenaire) sont gérées via @ManyToOne et @OneToMany, ce qui simplifie les requêtes et garantit l'intégrité référentielle.

\newpage
% -----------------
\section{Configuration multi-instances et profils Spring}

\subsection*{Configuration par profils}

Chaque hôtel et chaque agence est configuré via un profil Spring Boot distinct. Les fichiers application-{profil}.properties contiennent les paramètres spécifiques : port, nom de l'hôtel/agence, URL de la base de données, etc.

\subsection*{Déploiement des hôtels}

Pour déployer plusieurs hôtels, il suffit de lancer le service hotel avec différents profils :
\begin{lstlisting}[style=code]
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=novotel_paris_les_halles"
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=mercure_montpellier_centre_comedie"
\end{lstlisting}

Chaque instance écoute sur un port différent (9001, 9002, etc.) et a sa propre base de données H2.

\subsection*{Déploiement des agences}

De même, les agences sont déployées avec leurs profils respectifs :
\begin{lstlisting}[style=code]
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=voyages_etoiles"
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=horizon_bleu"
\end{lstlisting}

Chaque agence connaît la liste de ses hôtels partenaires et leurs URLs SOAP, configurées dans sa base de données.

\newpage
% -----------------
\section{Sécurité SOAP et authentification}

\subsection*{Système d'authentification par token}

Chaque agence partenaire possède un identifiant et un mot de passe stockés dans la base de données de l'hôtel. Quand l'agence appelle un service SOAP de l'hôtel, elle doit fournir son token dans la requête. L'hôtel vérifie le token et applique le pourcentage de réduction correspondant.

\subsection*{Gestion des exceptions SOAP}

J'ai créé des exceptions SOAP personnalisées qui sont transmises dans les fautes SOAP :
\begin{itemize}[left=0pt,itemsep=2pt]
  \item \textbf{PartnerAuthenticationException} : agence non autorisée ou token invalide
  \item \textbf{RoomAvailabilityException} : chambre non disponible aux dates demandées
  \item \textbf{InvalidStayPeriodException} : dates invalides (début après fin, dates passées, etc.)
  \item \textbf{ReservationOperationException} : problème lors d'une opération de réservation
\end{itemize}

Ces exceptions sont déclarées dans les interfaces @WebService et sont automatiquement sérialisées dans les messages SOAP Fault, ce qui permet au client de comprendre précisément ce qui s'est mal passé.

\newpage
% -----------------
\section{Perspectives}
\begin{itemize}[left=0pt,itemsep=3pt]
  \item Ajouter un système de cache pour les offres afin de réduire les appels SOAP vers les hôtels.
  \item Étendre l'interface web pour gérer plusieurs agences simultanément avec comparaison des offres.
\end{itemize}

\newpage
% -----------------
\section{Conclusion}

Ce projet a permis de mettre en pratique les concepts d'architecture SOA via SOAP, en développant un système distribué où hôtels, agences et clients interagissent via des services web standardisés. L'implémentation des tarifs différenciés par agence partenaire et l'intégration d'images dans les offres illustrent la flexibilité que SOAP offre pour gérer des relations commerciales complexes. L'utilisation de JAX-WS avec Spring Boot a simplifié le développement grâce à la génération automatique des stubs et la gestion des exceptions SOAP, cependant la configuration multi-instances et la synchronisation des données entre services représentent des défis pour un déploiement en production. Cette expérience démontre à la fois les avantages de SOAP (standardisation, typage fort) et ses contraintes (verbosité XML, complexité), et il sera intéressant de comparer ce projet à l'approche REST prévue dans le prochain TP.

\end{document}
