# Description du projet et diagramme de classes

Ce dépôt implémente un petit moteur de jeu Java démontrant plusieurs "design patterns" (Composite, Decorator, Factory, Observer, Singleton, State) autour d'un jeu de type "Snake" et d'une architecture de jeu générique.

## Vue d'ensemble (français)

- **But :** Fournir un jeu simple (snake / deux joueurs) et des composants réutilisables illustrant des patterns de conception.
- **Packages clés :**
  - `com.designpatterns.game.composite` : structure arborescente des objets de jeu (`GameObject`, `CompositeGameObject`, `LeafGameObject`, `Enemy`).
  - `com.designpatterns.game.decorator` : personnalisation de personnages (`Character`, `BaseCharacter`, décorateurs comme `ShieldDecorator`).
  - `com.designpatterns.game.factory` : création d'ennemis (`EnemyFactory`, `EnemyType`).
  - `com.designpatterns.game.observer` : système d'événements (`GameEventManager`, `GameEventListener`).
  - `com.designpatterns.game.singleton` : gestionnaires globaux (`GameManager`, `ResourceManager`).
  - `com.designpatterns.game.state` : gestion d'états du jeu (`GameState`, `MenuState`, `PlayingState`, ...).
  - `com.designpatterns.game.snake` : logique spécifique au jeu Snake (`Snake`, `SnakeGameEngine`, `SnakeSegment`, `Player`, `Food`, `TwoPlayerGameEngine`).
  - `com.designpatterns.game.ui` : interface utilisateur (`GameWindow`, `GameCanvas`).

## Diagramme de classes (PlantUML)

Ci-dessous le diagramme PlantUML représentant les relations principales entre les classes et packages du projet. Le diagramme vise à être lisible et à montrer les patterns utilisés plutôt que d'exposer toutes les méthodes/attributs.

```plantuml
@startuml
skinparam classAttributeIconSize 0

package "com.designpatterns.game.composite" {
  interface GameObject
  class CompositeGameObject
  abstract class LeafGameObject
  class Enemy
}

package "com.designpatterns.game.decorator" {
  interface Character
  class BaseCharacter
  abstract class CharacterDecorator
  class ShieldDecorator
  class SpeedBoostDecorator
  class WeaponUpgradeDecorator
}

package "com.designpatterns.game.factory" {
  class EnemyFactory
  enum EnemyType
}

package "com.designpatterns.game.observer" {
  interface GameEventListener
  class GameEventManager
}

package "com.designpatterns.game.singleton" {
  class GameManager <<Singleton>>
  class ResourceManager <<Singleton>>
}

package "com.designpatterns.game.state" {
  interface GameState
  class GameContext
  class MenuState
  class PauseState
  class PlayingState
  class VictoryState
  class GameOverState
}

package "com.designpatterns.game.snake" {
  class Snake
  class SnakeSegment
  class SnakeGameEngine
  class TwoPlayerGameEngine
  class Player
  class Food
}

package "com.designpatterns.game.ui" {
  class GameCanvas
  class GameWindow
}

' Relations composite
GameObject <|.. LeafGameObject
GameObject <|.. CompositeGameObject
CompositeGameObject *-- "0..*" GameObject
LeafGameObject <|-- Enemy

' Decorator relations
Character <|.. BaseCharacter
Character <|.. CharacterDecorator
CharacterDecorator --> Character : wraps
CharacterDecorator <|-- ShieldDecorator
CharacterDecorator <|-- SpeedBoostDecorator
CharacterDecorator <|-- WeaponUpgradeDecorator

' Factory
EnemyFactory --> Enemy : create()
EnemyFactory ..> EnemyType

' Observer
GameEventManager o-- GameEventListener

' Singleton usages
GameManager ..> ResourceManager : uses

' State pattern
GameState <|.. MenuState
GameState <|.. PauseState
GameState <|.. PlayingState
GameState <|.. VictoryState
GameState <|.. GameOverState
GameContext --> GameState : currentState

' Snake subsystem
SnakeGameEngine --> Snake
Snake *-- SnakeSegment
TwoPlayerGameEngine --> Player
SnakeGameEngine --> Player
SnakeGameEngine --> Food

' UI relations
GameWindow --> GameCanvas
GameApplication ..> GameWindow

@enduml
```

## Explications et points d'attention

- Le diagramme met en évidence les patterns :
  - Composite : `CompositeGameObject` contient et gère plusieurs `GameObject`.
  - Decorator : `CharacterDecorator` enveloppe un `Character` pour ajouter des comportements (bouclier, vitesse, armes).
  - Factory : `EnemyFactory` encapsule la création d'ennemis selon `EnemyType`.
  - Observer : `GameEventManager` notifie les `GameEventListener` des événements de jeu.
  - Singleton : `GameManager` et `ResourceManager` offrent un accès global.
  - State : `GameContext` maintient l'état courant implémenté par plusieurs `GameState`.

- Le sous-système `snake` illustre la logique du jeu et l'interaction entre moteur (`SnakeGameEngine`) et entités (`Snake`, `Player`, `Food`).

## Rendu du diagramme PlantUML

- Avec l'extension **PlantUML** de VS Code : ouvrez ce fichier et cliquez sur "Preview" ou "Render".
- Avec l'outil en ligne : collez le bloc PlantUML sur https://www.plantuml.com/plantuml/.
- Avec le jar PlantUML local (Java requis) :

```powershell
# exemple PowerShell - placez le code PlantUML dans diagram.puml
java -jar plantuml.jar diagram.puml
```

## Compilation et exécution

Prérequis :
- Java JDK 11+ installé et `JAVA_HOME` configuré.
- Maven installé (`mvn` disponible dans le PATH).
- Si vous exécutez l'application JavaFX, installez le SDK JavaFX approprié pour votre plateforme.

Étapes de compilation (PowerShell) :

```powershell
# Nettoie et compile le projet
mvn clean package

# Exécution recommandée depuis l'IDE (IntelliJ/Eclipse) :
# - Importez le projet Maven et exécutez la classe `com.designpatterns.game.GameApplication`.

# Si vous préférez exécuter depuis la ligne de commande et que le projet utilise JavaFX,
# ajustez le chemin vers le dossier `lib` du SDK JavaFX et remplacez <PATH_TO_FX> ci-dessous.
$fx = 'C:\path\to\javafx-sdk-XX\lib'
java --module-path $fx --add-modules javafx.controls,javafx.fxml -cp "target/classes;target/dependency/*" com.designpatterns.game.GameApplication
```

Remarques :
- Selon la configuration Maven et les plugins (ex. `exec-maven-plugin`), vous pouvez lancer avec `mvn exec:java -Dexec.mainClass="com.designpatterns.game.GameApplication"`.
- Si l'application dépend de bibliothèques natives (JavaFX), l'exécution via l'IDE est souvent la façon la plus simple.

## Description des fichiers principaux

- `pom.xml` : configuration Maven, dépendances et plugins.
- `src/main/java/com/designpatterns/game/GameApplication.java` : point d'entrée (classe JavaFX `Application`).

- `com.designpatterns.game.composite` :
  - `GameObject` : interface racine pour objets de jeu.
  - `CompositeGameObject` : conteneur d'objets (pattern Composite).
  - `LeafGameObject` : base pour objets non-composites.
  - `Enemy` : exemple de feuille représentant un ennemi.

- `com.designpatterns.game.decorator` :
  - `Character` / `BaseCharacter` : interface et impl. de personnage.
  - `CharacterDecorator` et décorateurs (`ShieldDecorator`, `SpeedBoostDecorator`, `WeaponUpgradeDecorator`) : ajout dynamique de comportements.

- `com.designpatterns.game.factory` :
  - `EnemyFactory`, `EnemyType` : centralise la création d'ennemis.

- `com.designpatterns.game.observer` :
  - `GameEventManager` et `GameEventListener` : publication / abonnement pour événements de jeu.

- `com.designpatterns.game.singleton` :
  - `GameManager`, `ResourceManager` : services globaux accessibles en singleton.

- `com.designpatterns.game.state` :
  - `GameContext` et les états (`MenuState`, `PlayingState`, `PauseState`, `VictoryState`, `GameOverState`) : gestion du cycle de vie du jeu.

- `com.designpatterns.game.snake` :
  - `Snake`, `SnakeSegment`, `SnakeGameEngine`, `TwoPlayerGameEngine`, `Player`, `Food` : logique métier du jeu Snake.

- `com.designpatterns.game.ui` :
  - `GameWindow`, `GameCanvas` : classes d'affichage et rendu.

- `src/main/resources/log4j2.xml` : configuration de logging.

Si vous souhaitez, je peux générer une table plus complète (fichier par fichier) ou ajouter des résumés Javadoc.

---
Fichier mis à jour : `PROJECT_CLASS_DIAGRAM.md`.
# Description du projet et diagramme de classes

Ce dépôt implémente un petit moteur de jeu Java démontrant plusieurs "design patterns" (Composite, Decorator, Factory, Observer, Singleton, State) autour d'un jeu de type "Snake" et d'une architecture de jeu générique.

## Vue d'ensemble (français)

- **But :** Fournir un jeu simple (snake / deux joueurs) et des composants réutilisables illustrant des patterns de conception.
- **Packages clés :**
  - `com.designpatterns.game.composite` : structure arborescente des objets de jeu (`GameObject`, `CompositeGameObject`, `LeafGameObject`, `Enemy`).
  - `com.designpatterns.game.decorator` : personnalisation de personnages (`Character`, `BaseCharacter`, décorateurs comme `ShieldDecorator`).
  - `com.designpatterns.game.factory` : création d'ennemis (`EnemyFactory`, `EnemyType`).
  - `com.designpatterns.game.observer` : système d'événements (`GameEventManager`, `GameEventListener`).
  - `com.designpatterns.game.singleton` : gestionnaires globaux (`GameManager`, `ResourceManager`).
  - `com.designpatterns.game.state` : gestion d'états du jeu (`GameState`, `MenuState`, `PlayingState`, ...).
  - `com.designpatterns.game.snake` : logique spécifique au jeu Snake (`Snake`, `SnakeGameEngine`, `SnakeSegment`, `Player`, `Food`, `TwoPlayerGameEngine`).
  - `com.designpatterns.game.ui` : interface utilisateur (`GameWindow`, `GameCanvas`).

## Diagramme de classes (PlantUML)

Ci-dessous le diagramme PlantUML représentant les relations principales entre les classes et packages du projet. Le diagramme vise à être lisible et à montrer les patterns utilisés plutôt que d'exposer toutes les méthodes/attributs.

```plantuml
@startuml
skinparam classAttributeIconSize 0

package "com.designpatterns.game.composite" {
  interface GameObject
  class CompositeGameObject
  abstract class LeafGameObject
  class Enemy
}

package "com.designpatterns.game.decorator" {
  interface Character
  class BaseCharacter
  abstract class CharacterDecorator
  class ShieldDecorator
  class SpeedBoostDecorator
  class WeaponUpgradeDecorator
}

package "com.designpatterns.game.factory" {
  class EnemyFactory
  enum EnemyType
}

package "com.designpatterns.game.observer" {
  interface GameEventListener
  class GameEventManager
}

package "com.designpatterns.game.singleton" {
  class GameManager <<Singleton>>
  class ResourceManager <<Singleton>>
}

package "com.designpatterns.game.state" {
  interface GameState
  class GameContext
  class MenuState
  class PauseState
  class PlayingState
  class VictoryState
  class GameOverState
}

package "com.designpatterns.game.snake" {
  class Snake
  class SnakeSegment
  class SnakeGameEngine
  class TwoPlayerGameEngine
  class Player
  class Food
}

package "com.designpatterns.game.ui" {
  class GameCanvas
  class GameWindow
}

' Relations composite
GameObject <|.. LeafGameObject
GameObject <|.. CompositeGameObject
CompositeGameObject *-- "0..*" GameObject
LeafGameObject <|-- Enemy

' Decorator relations
Character <|.. BaseCharacter
Character <|.. CharacterDecorator
CharacterDecorator --> Character : wraps
CharacterDecorator <|-- ShieldDecorator
CharacterDecorator <|-- SpeedBoostDecorator
CharacterDecorator <|-- WeaponUpgradeDecorator

' Factory
EnemyFactory --> Enemy : create()
EnemyFactory ..> EnemyType

' Observer
GameEventManager o-- GameEventListener

' Singleton usages
GameManager ..> ResourceManager : uses

' State pattern
GameState <|.. MenuState
GameState <|.. PauseState
GameState <|.. PlayingState
GameState <|.. VictoryState
GameState <|.. GameOverState
GameContext --> GameState : currentState

' Snake subsystem
SnakeGameEngine --> Snake
Snake *-- SnakeSegment
TwoPlayerGameEngine --> Player
SnakeGameEngine --> Player
SnakeGameEngine --> Food

' UI relations
GameWindow --> GameCanvas
GameApplication ..> GameWindow

@enduml
```

## Explications et points d'attention

- Le diagramme met en évidence les patterns :
  - Composite : `CompositeGameObject` contient et gère plusieurs `GameObject`.
  - Decorator : `CharacterDecorator` enveloppe un `Character` pour ajouter des comportements (bouclier, vitesse, armes).
  - Factory : `EnemyFactory` encapsule la création d'ennemis selon `EnemyType`.
  - Observer : `GameEventManager` notifie les `GameEventListener` des événements de jeu.
  - Singleton : `GameManager` et `ResourceManager` offrent un accès global.
  - State : `GameContext` maintient l'état courant implémenté par plusieurs `GameState`.

- Le sous-système `snake` illustre la logique du jeu et l'interaction entre moteur (`SnakeGameEngine`) et entités (`Snake`, `Player`, `Food`).

## Rendu du diagramme PlantUML

- Avec l'extension **PlantUML** de VS Code : ouvrez ce fichier et cliquez sur "Preview" ou "Render".
- Avec l'outil en ligne : collez le bloc PlantUML sur https://www.plantuml.com/plantuml/.
- Avec le jar PlantUML local (Java requis) :

```powershell
# exemple PowerShell - placez le code PlantUML dans diagram.puml
java -jar plantuml.jar diagram.puml
```


