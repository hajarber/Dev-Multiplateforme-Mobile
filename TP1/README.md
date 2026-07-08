# TP1 — Calculateur d'IMC (Android natif, Java)

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

## Ce que fait l'application

L'utilisateur saisit un poids (kg) et une taille (cm). L'app calcule l'IMC (`poids / taille²`) et affiche :
- la valeur numérique de l'IMC,
- la catégorie correspondante (Maigreur, Normal, Surpoids, Obésité modérée, Obésité sévère),
- une illustration associée à la catégorie.

Les champs sont validés avant calcul : un champ vide, non numérique ou négatif est refusé (message d'erreur + champ mis en surbrillance rouge) plutôt que de faire planter l'app.

## Organisation du code

Le projet est découpé en trois responsabilités (`ma.enset.hajarberchil.imc`) :

| Package | Rôle |
|---|---|
| `model` | `ImcResult`, `ImcCategory` — la donnée et les seuils de catégorie |
| `service` | `ImcCalculator` — le calcul pur de l'IMC, indépendant de l'UI |
| `ui` | `MainActivity` — saisie, validation, affichage |

## Lancer le projet

1. Ouvrir `CalculateurIMC/` dans Android Studio.
2. Laisser Gradle synchroniser (JDK 17 requis).
3. Lancer la configuration `app` sur un émulateur ou un appareil (minSdk 23).
