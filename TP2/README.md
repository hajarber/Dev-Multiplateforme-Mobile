# TP2 — Android natif : cycle de vie, navigation, orientation

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Ce TP regroupe deux applications indépendantes autour des mêmes notions : gestion des événements (`onClick`/`onLongClick`), cycle de vie des activités, navigation avec passage de données, et adaptation à l'orientation de l'écran.

## Projets

| Dossier | Contenu |
|---|---|
| [`Calculator/`](./Calculator) | Calculatrice simple (portrait) + scientifique (paysage), une UI différente selon l'orientation |
| [`SplashScreen-Navigation-Internationalisation/`](./SplashScreen-Navigation-Internationalisation) | Écran de démarrage, formulaire de connexion avec navigation + `Bundle`, app disponible en français/arabe |

Chaque sous-dossier a son propre README détaillant les fonctionnalités et les captures d'écran.

## Build

Chaque projet est un module Gradle Android autonome :

```bash
cd Calculator && ./gradlew assembleDebug

cd ../SplashScreen-Navigation-Internationalisation && ./gradlew assembleDebug
```

`SplashScreen-Navigation-Internationalisation` cible AGP 7.4.2, qui échoue au dexing (D8) avec un JDK 21+. Utiliser un JDK 17 :

```bash
./gradlew -Dorg.gradle.java.home="<chemin_jdk17>" assembleDebug
```
