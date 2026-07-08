import 'package:flutter/material.dart';
import 'package:flutter_dotenv/flutter_dotenv.dart';
import 'screens/chat_screen.dart';

Future<void> main() async {
  // Un .env manquant ou mal formé faisait planter l'app au démarrage sans
  // aucun message ; on affiche maintenant un écran d'erreur explicite.
  String? loadError;
  try {
    await dotenv.load(fileName: '.env');
  } catch (e) {
    loadError = 'Fichier .env introuvable ou invalide.\n'
        'Crée un fichier .env à la racine avec GROQ_API_KEY=ta_clé.';
  }
  runApp(MyApp(loadError: loadError));
}

class MyApp extends StatelessWidget {
  final String? loadError;

  const MyApp({super.key, this.loadError});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'ChatAI',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.teal),
        useMaterial3: true,
      ),
      home: loadError != null
          ? Scaffold(
              body: Center(
                child: Padding(
                  padding: const EdgeInsets.all(24),
                  child: Text(
                    loadError!,
                    textAlign: TextAlign.center,
                    style: const TextStyle(color: Colors.red),
                  ),
                ),
              ),
            )
          : const ChatScreen(),
    );
  }
}
