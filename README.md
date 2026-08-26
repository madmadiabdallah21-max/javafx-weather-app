# JavaFX Weather App 🌦️

Application météo développée en Java avec une interface graphique JavaFX.

Projet académique réalisé dans le cadre du bachelier Informatique - Développement d'applications à l'HE2B-ESI.

## Description

Cette application permet de rechercher une localisation et d'obtenir les prévisions météorologiques associées à une date donnée.

Le programme utilise :
- l'API **Nominatim OpenStreetMap** pour récupérer les coordonnées géographiques d'une localisation ;
- l'API **Open-Meteo** pour récupérer les données météorologiques.

Les données récupérées sont ensuite analysées et affichées dans une interface graphique JavaFX.

## Technologies utilisées

- Java 17
- JavaFX
- Maven
- JSON
- OpenStreetMap Nominatim API
- Open-Meteo API

## Fonctionnalités

- Recherche d'une localisation
- Conversion d'une adresse en coordonnées GPS
- Récupération des prévisions météo
- Affichage des températures minimales et maximales
- Affichage selon une date choisie

## Architecture

Le projet suit une architecture MVC :

### Model
Contient la logique métier et les objets représentant les données météorologiques.

### View
Interface graphique développée avec JavaFX.

### Controller
Gestion des interactions entre l'utilisateur, la vue et le modèle.

## Aperçu

![Application météo](screenshots/weather.png)

## Installation

### Prérequis

- JDK 17

### Cloner le dépôt

```bash
git clone https://github.com/madmadiabdallah21-max/meteo-app.git
```

Se placer dans le dossier du projet :

```bash
cd javafx-weather-app
```

### Lancer l'application

Windows :

```bash
mvnw.cmd javafx:run
```

Linux / macOS :

```bash
./mvnw javafx:run
```

## API utilisées

### Nominatim - OpenStreetMap

Permet de transformer une adresse en coordonnées géographiques.

### Open-Meteo

Permet de récupérer les données météorologiques à partir des coordonnées GPS.

## Auteur

Abdallah Madmadi

Étudiant en bachelier Informatique - HE2B ESI
