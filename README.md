# Design Patterns Video Game

Un projet de jeu vidéo démontrant l'implémentation de 6 design patterns en Java avec JavaFX.

## 🎮 Description

Ce projet est une application interactive qui illustre l'utilisation des design patterns dans le contexte du développement de jeux vidéo. Il implémente 6 patterns de conception différents avec une interface graphique JavaFX professionnelle.

## 🏗️ Design Patterns Implémentés

### Patterns Obligatoires
- **State Pattern** - Gestion des états du jeu (Menu, Playing, Pause, Game Over, Victory)
- **Decorator Pattern** - Système de power-ups (Shield, Speed Boost, Weapon Upgrade)
- **Composite Pattern** - Gestion hiérarchique des objets de jeu

### Patterns Additionnels
- **Singleton Pattern** - Gestion globale (GameManager, ResourceManager)
- **Factory Pattern** - Création d'ennemis (Goblin, Orc, Dragon, Skeleton)
- **Observer Pattern** - Système d'événements du jeu

## 🛠️ Stack Technique

- **Langage** : Java 11+
- **Framework GUI** : JavaFX 21.0.2
- **Logging** : Log4j2 2.21.1
- **Build Tool** : Maven 3.x
- **Testing** : JUnit 4.13.2

## 📋 Fonctionnalités

### Interface Graphique (JavaFX)
- Fenêtre principale (1000x700 pixels)
- Thème sombre professionnel
- Panneau HUD (Score, Vies, Niveau)
- Canvas de jeu avec rendu
- Boutons de contrôle (Start, Pause, Resume, Quit)
- Écrans spécifiques par état
- Arrière-plan en grille

### Système de Logging (Log4j2)
- 3 fichiers de log séparés :
  - `logs/game.log` (tous les événements)
  - `logs/state_changes.log` (transitions d'état)
  - `logs/decorators.log` (événements des decorators)
- Horodatage professionnel
- Sortie console et fichier

### Fonctionnalités de Jeu
- Gestion des états (Menu, Playing, Pause, Game Over, Victory)
- Power-ups (Bouclier, Boost de vitesse, Amélioration d'arme)
- Types d'ennemis (Gobelin, Orc, Dragon, Squelette)
- Suivi du score
- Gestion des vies
- Progression des niveaux

## 🚀 Installation

### Prérequis
- Java 11 ou supérieur
- Maven 3.x
- Git

### Compilation
```bash
mvn clean compile
```

### Exécution
```bash
mvn javafx:run
```

### Build complet
```bash
mvn clean install
```

## 📁 Structure du Projet

```
jeux-main/
├── src/
│   └── main/
│       ├── java/com/designpatterns/game/
│       │   ├── state/          # State Pattern
│       │   ├── decorator/      # Decorator Pattern
│       │   ├── composite/      # Composite Pattern
│       │   ├── singleton/      # Singleton Pattern
│       │   ├── factory/        # Factory Pattern
│       │   ├── observer/       # Observer Pattern
│       │   └── GameApplication.java
│       └── resources/
│           └── log4j2.xml
├── pom.xml
├── .gitignore
└── README.md
```

## 🎯 Utilisation

1. **Lancer le jeu** : Cliquez sur "Start Game"
2. **Pause** : Cliquez sur "Pause" pour mettre en pause
3. **Reprendre** : Cliquez sur "Resume" pour continuer
4. **Quitter** : Cliquez sur "Quit" pour sortir

## 📊 Statistiques du Projet

- **Fichiers Java** : 26
- **Design Patterns** : 6
- **Classes** : 20+
- **Interfaces** : 6
- **Lignes de code** : 2,500+
- **Fichiers de documentation** : 11
- **Diagrammes UML** : 6

## 📚 Documentation

Le projet inclut une documentation complète :
- `START_HERE.md` - Point d'entrée
- `QUICKSTART.md` - Guide de démarrage rapide
- `ARCHITECTURE.md` - Détails techniques
- `TESTING_GUIDE.md` - Procédures de test
- `IMPLEMENTATION_NOTES.md` - Notes d'implémentation
- `PROJECT_SUMMARY.md` - Résumé exécutif
- `DELIVERABLES.md` - Liste des livrables
- `COMPLETION_REPORT.md` - Rapport d'avancement
- `INDEX.md` - Guide de navigation

## 🔧 Points d'Extension

L'architecture supporte facilement l'extension :
- **Ajouter de nouveaux états** - Implémenter l'interface GameState
- **Ajouter de nouveaux decorators** - Étendre CharacterDecorator
- **Ajouter de nouveaux ennemis** - Ajouter à EnemyType enum
- **Ajouter de nouveaux événements** - Étendre GameEventListener
- **Ajouter de nouveaux objets** - Implémenter GameObject

## ✅ Qualité du Code

- Principes SOLID appliqués
- Design patterns correctement implémentés
- Aucune duplication de code
- Encapsulation appropriée
- Conventions de nommage claires
- Commentaires complets

## 👨‍💻 Auteur

Projet réalisé dans le cadre du module Design Patterns.
Année académique : 2025-2026

## 📄 Licence

Ce projet est à but éducatif.

---

**Statut du projet** : ✅ COMPLET & PRÊT POUR ÉVALUATION
