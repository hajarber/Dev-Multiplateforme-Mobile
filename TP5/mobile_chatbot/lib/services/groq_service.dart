import 'dart:convert';
import 'package:http/http.dart' as http;
import 'package:flutter_dotenv/flutter_dotenv.dart';

// Le service se nommait "OpenAIService" mais appelle en réalité l'API Groq
// (endpoint et clé GROQ_API_KEY ci-dessous) : nom corrigé pour refléter la réalité.
class GroqService {
  static const String _endpoint =
      'https://api.groq.com/openai/v1/chat/completions';
  static const Duration _timeout = Duration(seconds: 20);

  String get _apiKey => dotenv.env['GROQ_API_KEY'] ?? '';
  String get _model => dotenv.env['GROQ_MODEL'] ?? 'llama-3.3-70b-versatile';

  Future<String> sendMessage(List<Map<String, String>> messages) async {
    if (_apiKey.isEmpty) {
      throw Exception(
        'Clé API manquante. Renseigne GROQ_API_KEY dans le fichier .env',
      );
    }

    final http.Response response;
    try {
      response = await http
          .post(
            Uri.parse(_endpoint),
            headers: {
              'Content-Type': 'application/json',
              'Authorization': 'Bearer $_apiKey',
            },
            body: jsonEncode({
              'model': _model,
              'messages': messages,
              'temperature': 0.7,
            }),
          )
          .timeout(_timeout);
    } on Exception {
      throw Exception('Impossible de contacter le serveur. Vérifie ta connexion.');
    }

    if (response.statusCode != 200) {
      throw Exception(
        'Erreur API (${response.statusCode}): ${response.body}',
      );
    }

    final data = jsonDecode(utf8.decode(response.bodyBytes));
    final choices = data['choices'];
    if (choices is! List || choices.isEmpty) {
      throw Exception('Réponse inattendue du serveur (pas de "choices").');
    }
    final content = choices[0]['message']?['content'];
    if (content == null) {
      throw Exception('Réponse inattendue du serveur (pas de "content").');
    }
    return content.toString().trim();
  }
}
