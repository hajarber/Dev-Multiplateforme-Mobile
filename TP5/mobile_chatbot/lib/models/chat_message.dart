enum MessageSender { user, bot }

class ChatMessage {
  final String text;
  final MessageSender sender;
  final DateTime timestamp;
  // Un message d'erreur affiché localement (ex: panne réseau) ne doit jamais
  // être renvoyé à l'API comme faisant partie de l'historique de conversation.
  final bool isError;

  ChatMessage({
    required this.text,
    required this.sender,
    DateTime? timestamp,
    this.isError = false,
  }) : timestamp = timestamp ?? DateTime.now();
}
