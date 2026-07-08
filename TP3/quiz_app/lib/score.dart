import 'package:flutter/material.dart';

class Score extends StatelessWidget {
  final int _score;
  final int _numberOfQuestions;
  final Function _resetQuiz;

  const Score(this._score, this._resetQuiz, this._numberOfQuestions, {super.key});

  @override
  Widget build(BuildContext context) {
    final percentage = (_score / _numberOfQuestions * 100).toStringAsFixed(0);
    return Container(
      padding: EdgeInsets.all(20),
      child: Column(children: <Widget>[
        Text(
          'Results: Your score is $percentage %',
          style: TextStyle(fontSize: 20),
        ),
        TextButton(
          child: Text('Restart', style: TextStyle(fontSize: 20, color: Colors.blue)),
          onPressed: () => _resetQuiz(),
        )
      ]),
    );
  }
}
