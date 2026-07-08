# mobile_chatbot — Flutter + Groq

**Auteure :** Hajar Berchil — ENSET, Master II BDCC (Big Data & Cloud Computing)

Chatbot multiplateforme (Android, iOS, web, Windows, macOS, Linux) façon ChatGPT, propulsé par l'API gratuite de [Groq](https://console.groq.com) (modèles Llama, compatible format OpenAI `/v1/chat/completions`).

## Mise en route

1. Installer les dépendances :
   ```bash
   flutter pub get
   ```
2. Créer une clé gratuite sur https://console.groq.com/keys, copier `.env.example` en `.env` et la renseigner :
   ```
   GROQ_API_KEY=gsk-xxxxxxxxxxxxxxxx
   GROQ_MODEL=llama-3.3-70b-versatile
   ```
3. Lancer l'app :
   ```bash
   flutter run
   ```

Le `.env` n'est jamais versionné (voir `.gitignore`) ; seul `.env.example` (avec une clé factice) est commité.

## Structure

| Fichier | Rôle |
|---|---|
| `lib/main.dart` | Point d'entrée, charge le `.env` |
| `lib/screens/chat_screen.dart` | Écran de chat (liste de messages + champ de saisie) |
| `lib/widgets/chat_bubble.dart` | Bulle de message (utilisateur / bot), avec une légère animation d'apparition |
| `lib/models/chat_message.dart` | Modèle de message |
| `lib/services/groq_service.dart` | Appel à l'API Groq, avec gestion des erreurs et timeout |

## Pistes d'amélioration

- **Gestion d'état** : `setState` local ; une migration vers Provider/BLoC/GetX permettrait de séparer la logique de chat de l'UI.
- **Navigation** : un seul écran ; un historique des conversations ou un écran de paramètres seraient une suite naturelle.
- **Authentification** : absente.
- **Sécurité** : la clé API est chargée depuis `.env` mais embarquée dans le binaire compilé (`assets: - .env`) — correct pour un usage pédagogique local, mais à éviter en production (préférer un backend proxy qui garde la clé côté serveur).
