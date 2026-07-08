# app_synthese — Flutter

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Application à menu tiroir (`Drawer`) avec 5 pages, plus un flux de navigation séparé (login → jeu). Deux familles de code bien distinctes cohabitent dans ce projet :

- **`lib/models/` — exercices de POO Dart** (`personne.dart`, `point.dart`, `rectangle.dart`, `shape.dart`, `circle.dart`, `geometric_design.dart`) : héritage, constructeurs nommés/factory, surcharge d'opérateur, sérialisation JSON. Ils ne sont **pas** affichés dans l'UI — ils sont couverts par `test/oop_test.dart`, indépendamment de l'app à tiroir.
- **`lib/pages/` + `lib/widgets/` + `lib/global/` — l'application de synthèse elle-même**, décrite ci-dessous.

## Pages du menu

| Page | Route | Contenu |
|---|---|---|
| Home | `/` | Accueil + accès à la démo de navigation Login → Tic-Tac-Toe |
| Counter | `/counter` | `StatefulWidget` avec `setState`, +/− |
| Contacts | `/contacts` | Liste de contacts en mémoire + ajout |
| Meteo | `/meteo` | Prévisions horaires réelles via Open-Meteo |
| Gallery | `/gallery` | Grille `GridView` |

`lib/pages/login_page.dart` et `lib/pages/tic_tac_toe_page.dart` forment un flux séparé (hors Drawer) qui illustre `Navigator.push` avec passage de données (le nom du joueur).

## POO Dart (`lib/models/`)

```
Shape (abstract)
├── Circle    → getRadius(), getArea(), getPerimeter(), toJson()
└── Rectangle → getWidth(), getHeight(), getArea(), getPerimeter(), toJson()
GeometricDesign → List<Shape>, toJsonString()

Personne → Salarie (héritage + méthode augmentation())
Point    → constructeur positionnel, constructeur nommé .origin(), operator +, factory .from(), toJson/fromJson
```

## Tests

```
test/
├── oop_test.dart              # Personne, Point, Circle, Rectangle, GeometricDesign
├── tic_tac_toe_test.dart       # logique du morpion
├── weather_service_test.dart   # appels réels à l'API Open-Meteo
└── widget_test.dart            # Counter, Contacts, navigation Login → Tic-Tac-Toe
```

## Exécution

```bash
cd app_synthese
flutter test
flutter run -d chrome
flutter run -d <id-emulateur>
```
