# quiz_app — Flutter

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Deux onglets (`TabBarView`) :

- **Quiz** : décomposé en 4 widgets — `Quiz` (`StatefulWidget`, garde l'état : question courante, score), `Question`, `Answer`, `Score` (`StatelessWidget`).
- **Météo** : recherche d'une ville puis prévisions horaires réelles (température), via l'API [Open-Meteo](https://open-meteo.com) (gratuite, sans clé).

`weather.dart` s'appuie sur Open-Meteo (géocodage de la ville puis prévisions), avec une UI simple (champ de recherche + bouton + liste de résultats).

## Tests & exécution

```bash
cd quiz_app
flutter test                    # parcours complet du quiz + tests réseau météo
flutter run -d chrome           # aperçu web
flutter run -d <id-emulateur>   # sur émulateur/téléphone Android
```

Les tests de `weather_service_test.dart` appellent réellement l'API Open-Meteo (pas de mock) : une connexion Internet est nécessaire pour les faire passer.
