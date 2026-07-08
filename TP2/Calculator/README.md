# Calculator — Android natif Java

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Deux calculatrices dans une seule app, selon l'orientation de l'écran :

- **Portrait** (`PortraitActivity`) : calculatrice simple (+, −, ×, ÷, %, changement de signe).
- **Paysage** (`LandscapeActivity`) : calculatrice scientifique (`sin`, `cos`, `tan`, `log`, `exp`, `sqrt`, parenthèses…), avec un évaluateur d'expression maison (`utils/Calculator`, algorithme shunting-yard).

Une troisième activité (`ClickLongClickActivity`) illustre la gestion du clic simple et du clic long ; appui long sur l'écran de la calculatrice portrait pour l'ouvrir.

## Lancer le projet

```bash
cd Calculator
./gradlew assembleDebug
```

Nécessite un JDK 17.
