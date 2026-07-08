import 'package:flutter/material.dart';
import 'quiz.dart';
import 'weather.dart';

void main() => runApp(MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: DefaultTabController(
        length: 2,
        child: Scaffold(
          appBar: AppBar(
            bottom: const TabBar(tabs: [
              Tab(icon: Icon(Icons.quiz)),
              Tab(icon: Icon(Icons.cloud)),
            ]),
            title: const Text('Quiz & Météo'),
          ),
          body: const TabBarView(children: [Quiz(), Weather()]),
        ),
      ),
    );
  }
}
