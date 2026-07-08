# SplashScreen-Navigation-Internationalisation — Android natif Java

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Petite app de connexion illustrant trois mécanismes Android natif :

1. **Écran de démarrage** (`SplashActivity`) : redirection automatique après 3 secondes.
2. **Navigation entre activités** avec passage de données par `Bundle` (`FirstActivity` → `SecondActivity`, saisie username/password puis affichage).
3. **Internationalisation** (`values`, `values-fr`, `values-ar`) : l'app change de langue avec celle du système.

Une activité annexe (`ClickLongClickActivity`) reprend l'exercice « Activité n°1 — Click et LongClick » ; appui long sur le logo de l'écran de connexion pour l'ouvrir.

## Lancer le projet

```bash
cd SplashScreen-Navigation-Internationalisation
./gradlew assembleDebug
```

> Nécessite un JDK 17 pour l'étape de dexing (D8) avec AGP 7.4.2 :
> ```bash
> ./gradlew -Dorg.gradle.java.home="<chemin_jdk17>" assembleDebug
> ```
