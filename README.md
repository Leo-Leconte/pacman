# *Pac-Man* en JavaFX

## Description

Ce projet fournit une implémentation de base du jeu *Pac-Man* en *JavaFX*.
Pour pouvoir développer votre propre implémentation de ce projet, vous devez
en créer une **divergence** en cliquant sur le bouton `Fork` en haut à droite
de cette page.

Lorsque ce sera fait, vous pourrez inviter les membres de votre groupe en tant
que *Developer* pour vous permettre de travailler ensemble sur ce projet.

## Consignes

Vous pouvez retrouver ci-dessous les liens vers les sujets de TP vous guidant
dans le développement de votre projet :

- [Lancement du projet](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP03)
- [Des patrons de conception dans *Pac-Man* (1)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP04)
- [Des patrons de conception dans *Pac-Man* (2)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP05)
- [Des patrons de conception dans *Pac-Man* (3)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP06)
- [Bonnes pratiques de la POO dans le projet *Pac-Man*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP07)

## Diagramme de classes

```plantuml
hide empty members

' --------------------------------------- '
' Gestion des images du jeu (les sprites) '
' --------------------------------------- '

abstract class Sprite {
    - imageProperty : ObjectBinding<Image>

    # Sprite(imageProperty : ObjectBinding<Image>)
    + getWidth() : int
    + getHeight() : int
    + imageProperty() : ObjectBinding<Image>
    + {abstract} destroy() : void
}

class StaticSprite extends Sprite {
    - StaticSprite(imageProperty : ObjectBinding<Image>)
    + {static} newInstance(image : Image) : Sprite
    + destroy() : void
}

class AnimatedSprite extends Sprite {
    - timeline : Timeline

    - AnimatedSprite(imageProperty : ObjectBinding<Image>, timeline : Timeline)
    + {static} newInstance(images : ObservableList<Image>, frameRate : int) : Sprite
    + destroy() : void
}

interface ISpriteStore <<strategy>> {
    + {static} DEFAULT_SPRITE_SIZE : int
    + {static} DEFAULT_FRAME_RATE : int

    + {abstract} getSprite(identifier : String) : Sprite
    + getSprite(identifiers : String[]) : Sprite
    + getSprite(frameRate : int, identifiers : String[]) : Sprite
    + getSprite(identifiers : List<String>) : Sprite
    + {abstract} getSprite(frameRate : int, identifiers : List<String>) : Sprite
    + getSpriteSize() : int
}

class SpriteStore <<singleton>> implements ISpriteStore {
    - spriteCache : Map<String, Sprite>
    - INSTANCE : SpriteStore {static, final}

    - SpriteStore()
    + {static} getInstance() : SpriteStore
    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

' -------------------------- '
' Gestion de la carte du jeu '
' -------------------------- '

class GameMap {
    - height : int
    - width : int
    - cells : Cell[][]

    + GameMap(height : int, width : int)
    - init() : void
    + getHeight() : int
    + getWidth() : int
    + isOnMap(row : int, column : int) : boolean
    + getAt(row : int, column : int) : Cell
    + setAt(row : int, column : int, cell : Cell) : void
    + getEmptyCells() : List<Cell>
}

class Cell {
    - row : int
    - column : int
    - spriteProperty : ObjectProperty<Sprite>
    - wallProperty : ObjectProperty<Wall>
    - imageProperty : ObjectProperty<Image>

    # Cell(row : int, column : int)
    + Cell(sprite : Sprite)
    + Cell(wall : Wall)
    + getRow() : int
    + getColumn() : int
    + getWidth() : int
    + getHeight() : int
    + isEmpty() : boolean
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + getWall() : Wall
    + wallProperty() : ObjectProperty<Wall>
    + imageProperty() : ObjectProperty<Image>
    + replaceBy(cell : Cell) : void
}

class Wall {
    - sprite : Sprite

    + Wall(sprite : Sprite)
    + getSprite() : Sprite
}

interface LabyrintheStrategy {
    {abstract} createMap(height : int, width : int) : gameMap
}

class MapGenerator <<singleton>> implements LabyrintheStrategy {
    - INSTANCE : MapGenerator {static, final}
    - MapGenerator()
    + {static} getInstance() : MapGenerator
    + createMap(height : int, width : int): GameMap
}

class MapWallMid <<decorator>> implements LabyrintheStrategy{
    - strategy LabyrintheStrategy
    - spriteStore SpriteStore

    + MapWallMid(strategy : LabyrintheStrategy, spriteStore SpriteStore)
    + createMap (height : int, width : int) : GameMap
}

class MapWallMidHarder <<decorator>> implements LabyrintheStrategy{
    - strategy LabyrintheStrategy
    - spriteStore SpriteStore

    + MapWallMidHarder(strategy : LabyrintheStrategy, spriteStore SpriteStore)
    + createMap (height : int, width : int) : GameMap
}

class MapHarder <<decorator>> implements LabyrintheStrategy {
    - strategy LabyrintheStrategy
    - spriteStore SpriteStore

    + MapHarder(strategy : LabyrintheStrategy, spriteStore SpriteStore)
    + createMap (height : int, width : int) : GameMap
}


GameMap *-- "*" Cell

Cell o-- "1" Wall
Cell o-- "1" Sprite

Wall o-- "1" Sprite

' --------------------------------- '
' Design Pattern: Abstract Factory (Niveaux) '
' --------------------------------- '

interface LevelFactory <<Abstract Factory>> {
    + {abstract} createMap(height : int, width : int) : GameMap
    + {abstract} createPacman(game : PacmanGame) : IAnimated
    + {abstract} createGhosts(game : PacmanGame) : List<IAnimated>
    + {abstract} createGums(game : PacmanGame, map : GameMap) : List<IAnimated>
}

class EasyLevelFactory implements LevelFactory {
    - baseMapStrategy : LabyrintheStrategy
    + createMap(height : int, width : int) : GameMap
}

class HardLevelFactory implements LevelFactory {
    - baseMapStrategy : LabyrintheStrategy
    + createMap(height : int, width : int) : GameMap
}

class ExpertLevelFactory implements LevelFactory {
    - baseMapStrategy : LabyrintheStrategy
    + createMap(height : int, width : int) : GameMap
}

LevelFactory <|.. EasyLevelFactory
LevelFactory <|.. HardLevelFactory
LevelFactory <|.. ExpertLevelFactory

EasyLevelFactory o-- "1" LabyrintheStrategy : << utilise >>
HardLevelFactory o-- "1" LabyrintheStrategy : << utilise >>
ExpertLevelFactory o-- "1" LabyrintheStrategy : << utilise >>


' -------------------- '
' Gestion de la partie '
' -------------------- '

class PacmanGame {
    + {static} RANDOM : Random
    + {static} DEFAULT_SPEED : int
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - gameMap : GameMap
    - player : Pacman
    - nbGhosts : int
    - nbGums : int
    - nbMegaGums : int <<nouveau>>
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - controller : IPacmanController
    - mapGenerator : LabyrintheStrategy
    - levelFactory : LevelFactory <<nouveau>>

    + PacmanGame(gameWidth : int, gameHeight : int, spriteStore : ISpriteStore)
    + setController(controller : IPacmanController) : void
    + setLevelFactory(levelFactory : LevelFactory) : void <<nouveau>>
    + getLevelFactory() : LevelFactory <<nouveau>>
    + getSpriteStore() : ISpriteStore
    + getWidth() : int
    + getHeight() : int
    + prepare() : void
    + start() : void
    - createMap() : GameMap
    - createAnimated() : void
    - initStatistics() : void
    - spawnAnimated(animated : IAnimated): void
    + moveUp() : void
    + moveRight() : void
    + moveDown() : void
    + moveLeft() : void
    + stopMoving() : void
    - getCellOf(animated : IAnimated) : Cell
    + getCellAt(x : int, y : int) : Cell
    + addMoving(object : IAnimated) : void
    + addAnimated(object : IAnimated) : void
    + removeAnimated(object : IAnimated) : void
    - clearAnimated() : void
    + pacGumEaten(gum : IAnimated) : void
    + megaGumEaten(megaGum : IAnimated) : void <<nouveau>>
    + playerIsDead() : void
    - endGame(message : String, isWin : boolean) : void <<modifié>>
    - nextLevel() : void <<nouveau>>
    + setMapGenerator(mapGenerator : LabyrintheStrategy) : void
    + getPacman() : Pacman
    + getMap() : GameMap
}

interface IAnimated {
    + {abstract} getWidth() : int
    + {abstract} getHeight() : int
    + {abstract} setX(xPosition : double) : void
    + {abstract} getX() : int
    + {abstract} xProperty() : DoubleProperty
    + {abstract} setY(yPosition : double) : void
    + {abstract} getY() : int
    + {abstract} yProperty() : DoubleProperty
    + {abstract} setHorizontalSpeed(speed : double) : void
    + {abstract} getHorizontalSpeed() : double
    + {abstract} setVerticalSpeed(speed : double) : void
    + {abstract} getVerticalSpeed() : double
    + {abstract} setSprite(sprite : Sprite) : void
    + {abstract} getSprite() : Sprite
    + {abstract} spriteProperty() : ObjectProperty<Sprite>
    + {abstract} imageProperty() : ObjectProperty<Image>
    + {abstract} setDestroyed(destroyed : boolean) : void
    + {abstract} isDestroyed() : boolean
    + {abstract} destroyedProperty() : BooleanProperty
    + {abstract} onCreation() : void
    + {abstract} onSpawn() : void
    + {abstract} onStep(timeDelta : long) : boolean
    + {abstract} isCollidingWith(other : IAnimated) : boolean
    + {abstract} onCollisionWith(other : IAnimated) : void
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface IPacmanController {
    + {abstract} setGame(game : PacmanGame) : void
    + {abstract} prepare(map : GameMap) : void
    + {abstract} bindScore(scoreProperty : IntegerExpression) : void
    + {abstract} bindLife(lifeProperty : IntegerExpression) : void
    + {abstract} addAnimated(movable : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation {
    - previousTimestamp : long
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>

    + GameAnimation(movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start(): void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

PacmanGame o-- "1" ISpriteStore
PacmanGame o-- "1" GameMap
PacmanGame o-- "1" LevelFactory : << gère l'état (State) >>
PacmanGame o-- "*" IAnimated
PacmanGame o-- "1" GameAnimation
PacmanGame o-- "1" IPacmanController

GameAnimation o-- "*" IAnimated

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

abstract class AbstractAnimated implements IAnimated {
    - {static} MARGIN : int
    # game : PacmanGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + getWidth() : int
    + getHeight() : int
    + setX(xPosition : double) : void
    + getX() : int
    + xProperty() : DoubleProperty
    + setY(yPosition : double) : void
    + getY() : int
    + yProperty() : DoubleProperty
    + setHorizontalSpeed(speed : double) : void
    + getHorizontalSpeed() : double
    + setVerticalSpeed(speed : double) : void
    + getVerticalSpeed() : double
    + setSprite(sprite : Sprite) : void
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + imageProperty() : ObjectProperty<Image>
    + setDestroyed(destroyed : boolean) : void
    + isDestroyed() : boolean
    + destroyedProperty() : BooleanProperty
    + onCreation() : void
    + onSpawn() : void
    + onStep(delta : long) : boolean
    - isOnWall(x : int, y : int) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onDespawn() : void
    + onDestruction() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
    + onCollisionWithPacman(pacman : IAnimated) : void
    + onCollisionWithGhost(ghost : IAnimated) : void
    + onCollisionWithPacgum(pacgum : IAnimated) : void
}

AbstractAnimated o-- "1" PacmanGame
AbstractAnimated o-- "1" Sprite

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

class PacmanController implements IPacmanController {
    - game : PacmanGame
    - stage : Stage
    - backgroundPane : GridPane
    - animatedPane : Pane
    - message : Label
    - score : Label
    - life : Label
    - started : boolean

    + setGame(game : PacmanGame) : void
    + setStage(stage : Stage) : void
    - addKeyListeners() : void
    + prepare(map : GameMap) : void
    - createBackground(map : GameMap) : void
    + bindScore(scoreProperty : IntegerExpression) : void
    + bindLife(lifeProperty : IntegerExpression) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}

PacmanController o-- "1" PacmanGame

enum EColor {
        BLUE
        ORANGE
        PINK
        RED 
    }

class RepresentsTheGhosts {
    - type : GhostMoves
    - eColor : EColor
    - state : GhostState

    + RepresentsTheGhosts(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite, eColor : EColor, type : GhostMoves )
    + getColor() : EColor
    + onCollisionWith(other : IAnimated) : void
    + onStep(timeDelta : long) : boolean
    + changeState(newState : GhostState) : void
    + getGhostState() : GhostState
}

RepresentsTheGhosts --|> AbstractAnimated

interface GhostMoves {
    {abstract} move(pacman : AbstractAnimated,ghost : AbstractAnimated ) : void 
}

class Blinky implements GhostMoves{
    - estEnChasse : boolean
    - dernierBasculementTemps : long
    - INTERVALLE_BASULEMENT : long
    - random : Random
    - VITESSE_BASE : double
    
    + enFuite() : boolean
    + enChasse() : boolean
    + move(pacman : AbstractAnimated,ghost : AbstractAnimated ) : void
}

class Clyde implements GhostMoves{
    - rand : Random
    - COOLDOWN_DURATION : int
    - cooldownCounter : int
    
    + move(pacman : AbstractAnimated,ghost : AbstractAnimated ) : void
}

class Inky implements GhostMoves{
    - estEnChasse : boolean
    - dernierBasculementTemps : long
    - INTERVALLE_BASULEMENT : long
    - random : Random
    - VITESSE_BASE : double
    
    + setBlinky(blinky : AbstractAnimated)
    + enFuite() : boolean
    + enChasse() : boolean
    + move(pacman : AbstractAnimated,ghost : AbstractAnimated ) : void
}

class Pacman extends AbstractAnimated{
    - score : IntegerProperty
    - pv : IntegerProperty
    - currentState : IPacmanState
    - endTime : long

    + Pacman(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onStep(now : long) : boolean
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithGhost(other : IAnimated) : void
    + onCollisionWithPacgum(other : IAnimated) : void
    + getScore() : IntegerProperty
    + getPv() : IntegerProperty
    + getGame() : PacmanGame
    + changeState(newState : IPacmanState) : void
    + getEndTime() : long
    + getPacmanState() : IPacmanState
}


class Pacgum extends AbstractAnimated{
    - eaten : boolean

    + Pacgum(game : PacmanGame, xPosition : int ,yPosition : int, sprite : Sprite) 
    + onCollisionWith(other IAnimated) : void
    + onCollisionWithGhost(pacman IAnimated) : void
    + onCollisionWithPacgum(pacgum IAnimated) : void
    + getScore() : IntegerProperty
    + getPv() : IntegerProperty
}

RepresentsTheGhosts --> EColor

interface GhostState {
    + handlePacmanCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : GhostState
    + onMegaGumEaten(ghost : RepresentsTheGhosts) : GhostState
    + getSprite(ghost : RepresentsTheGhosts) : Sprite
    + nextState(now : long) : GhostState
    + onCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : void
}

class GhostAlmostInvulnerable implements GhostState {
    - sprite : Sprite
    - startTime : long

    + GhostAlmostInvulnerable()
    + handlePacmanCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : GhostState
    + onMegaGumEaten(ghost : RepresentsTheGhosts) : GhostState
    + getSprite(ghost : RepresentsTheGhosts) : Sprite
    + nextState(now : long) : GhostState
    + onCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : void
}

class GhostFleeing implements GhostState {
    - sprite : Sprite
    - startTime : long
    - FLEEING_DURATION : long
    + GhostFleeing()
    + handlePacmanCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : GhostState
    + onMegaGumEaten(ghost : RepresentsTheGhosts) : GhostState
    + getSprite(ghost : RepresentsTheGhosts) : Sprite
    + nextState(now : long) : GhostState
    + onCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : void
}

class GhostInvulnerable implements GhostState {
    - sprite : Sprite
    + handlePacmanCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : GhostState
    + onMegaGumEaten(ghost : RepresentsTheGhosts) : GhostState
    + getSprite(ghost : RepresentsTheGhosts) : Sprite
    + nextState(now : long) : GhostState
    + onCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : void
}

class GhostVulnerable implements GhostState {
    - sprite : Sprite
    - startTime : long
    - store : SpriteStore
    - VULNERABLE_DURATION : long

    + GhostVulnerable()
    + handlePacmanCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : GhostState
    + onMegaGumEaten(ghost : RepresentsTheGhosts) : GhostState
    + getSprite(ghost : RepresentsTheGhosts) : Sprite
    + nextState(now : long) : GhostState
    + onCollision(ghost : RepresentsTheGhosts, pacman : Pacman) : void
}

interface IPacmanState {
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + timer() : long
    + changeState() : IPacmanState
}

class PacmanInvulnerable implements IPacmanState {
    - INSTANCE : PacmanInvulnerable <<static>>
    - name : String <<static>>
    - INVULNERABILITY_DURATION_MS : long
    - PacmanInvulnerable()

    + getInstance() : PacmanInvulnerable
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + changeState(ps : IPacmanState) : IPacmanState
    + timer() : long
    + destroyWall(pacman : Pacman, gameMap : GameMap, game : PacmanGame) : void
}

class PacmanVulnerable implements IPacmanState{
    - INSTANCE : PacmanVulnerable <<static>>
    - name : String <<static>>

    - PacmanVulnerable()
    + getInstance() : PacmanVulnerable
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + changeState(ps : IPacmanState) : IPacmanState
    + timer() : long
    + destroyWall(pacman : Pacman, gameMap : GameMap, game : PacmanGame) : void
}

class PacmanWallBreaker implements IPacmanState {
    - INSTANCE : PacmanWallBreaker {static, final}
    - WALL_BREAKER_DURATION : long
    - name : String

    + {static} getInstance() : PacmanWallBreaker
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + changeState(ps : IPacmanState) : IPacmanState
    + timer() : long
    + destroyWall(pacman : Pacman, gameMap : GameMap, game : PacmanGame) : void
}

class PacmanFastVulnerable implements IPacmanState{
    - INSTANCE : PacmanFastVulnerable <<static>>
    - name : String <<static>>
    - SPEED_DURATION_MS : long <<static>>

    - PacmanFastVulnerable()

    + getInstance() : PacmanFastVulnerable
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + changeState(ps : IPacmanState) : IPacmanState
    + timer() : long
    + destroyWall(pacman : Pacman, gameMap : GameMap, game : PacmanGame) : void
}

class MegaPacGum extends AbstractAnimated {
    + MegaPacGum(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithPacman(pacman : IAnimated) : void
}

Pacman --> IPacmanState
RepresentsTheGhosts --> GhostState

class OrangeBonus extends AbstractAnimated {
    + OrangeBonus(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)

    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithPacman(pacman : IAnimated) : void
}


class CherryBonus extends AbstractAnimated {
    + OrangeBonus(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)

    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithPacman(pacman : IAnimated) : void
}

class SuperBonus extends AbstractAnimated {
    + SuperBonus(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onCollisionWith(other : IAnimated) : void
    + onCollisionWithPacman(pacman : IAnimated) : void
}

class PacmanSuperBonus implements IPacmanState {
    - INSTANCE : PacmanSuperBonus {static, final}
    - name : String {static, final}
    - DURATION_MS : long {static, final}
    
    - PacmanSuperBonus()
    + {static} getInstance() : PacmanSuperBonus
    + handleGhostCollision(pacman : Pacman, ghost : IAnimated) : void
    + update(pacman : Pacman, now : long) : void
    + getName() : String
    + changeState(ps : IPacmanState) : IPacmanState
    + timer() : long
}

```

## Tâches réalisées

### Jalon n°1 - TP n°3

| Fonctionnalité                             | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------- | --------------------------------------------- |
| Gestion des collisions spécifiques         |     Oui    |       Nahel Léo Maxence                       |
| Représentation des pac-gommes              |     Oui    |       Nahel                                   |
| Représentation de Pac-Man                  |     Oui    |       Maxence                                 |
| Intégration de Pac-Man dans la partie      |       Oui  |       Maxence                                 |
| Représentation des fantômes                |       Oui  |       Léo                                     |
| Intégration des fantômes dans la partie    |       Oui  |       Lou Léo                                 |
| Création de la carte du jeu                |       Oui  |       Nahel Lou                               |
| Ajout des pac-gommes sur la carte          |       Oui  |       Lou                                     |

### Jalon n°2 - TP n°4

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Variantes de génération de labyrinthe      |         Strategy       |   Oui      |  Nahel & Lou                                  |
| Complétion d'un labyrinthe existant        |         Décorator      |   Oui      |  Lou & Nahel                                  |
| Variantes de déplacement pour les fantômes |         Strategy       |   Oui      |  Maxence & Léo                                |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ?    | Terminée ? | Auteur(s)       |
| ------------------------------------------ |---------------------------|------------|-----------------|
| Pac-Man vulnérable                         | State                     | Oui        | Maxence         |
| Pac-Man invulnérable                       | State                     | Oui        | Maxence         |
| Fantômes vulnérables                       | State                     | Oui        | Nahel           |
| Fantômes fuyants                           | State                     | Oui        | Nahel & Lou     |
| Fantômes presque invulnérables             | State                     | Oui        | Nahel & Maxence |
| Fantômes invulnérables                     | State                     | Oui        | Nahel & Lou     |
| Réutilisation des fantômes existants       | Strategy ? (ghostmoves ?) | Oui        | Maxence & Léo   |
| Ajout des méga-gommes                      |                           | Oui        | Léo             |

### Jalon n°4 - TP n°6

| Fonctionnalité                                       | Patron de Conception ? | Terminée ? | Auteur(s) |
|------------------------------------------------------|------------------------|------------|-----------|
| Définition d'un seul `SpriteStore`                   | Singleton              | Oui        | Lou       |
| Définition d'une seule instance quand c'est possible | Singleton              | Oui        | Lou       |
| Ajout des bonus orange (speedboost)                  | State                  | Oui        | Nahel     |
| Ajout des bonus cherry (invulnerable pacman)         | State                  |            | Lou       |
| Ajout des bonus clé (break les murs)                 | State                  | Oui        | Maxence   |
| Ajout des bonus multiples                            | State                  | Oui        | Nahel     |
| Gestion des différents niveaux                       | AbstractFactory        | Oui        | Léo       |


### Jalon n°5 - TP n°7

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Correction des avertissements              |                        |            |                                               |
| Correction des défauts sur *SonarQube*     |                        |            |                                               |
| Rangement des classes en paquetages        |                        |            |                                               |
| Modularisation du projet                   |                        |            |                                               |
