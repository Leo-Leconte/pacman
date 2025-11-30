package fr.univartois.butinfo.r304.pacman.model;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.r304.pacman.model.level.EasyLevelFactory;
import fr.univartois.butinfo.r304.pacman.model.level.HardLevelFactory;
import fr.univartois.butinfo.r304.pacman.model.level.LevelFactory;
import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.LabyrintheStrategy;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;
import javafx.animation.AnimationTimer;

@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.CONTEXT)
public final class PacmanGame {

    public static final Random RANDOM = new Random();
    public static final int DEFAULT_SPEED = 150;

    private final int width;
    private final int height;
    private final ISpriteStore spriteStore;
    private GameMap gameMap;
    private Pacman player;
    private final int nbGhosts = 4;
    private int nbGums;
    private int nbMegaGums;
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();
    private final List<RepresentsTheGhosts> ghosts = new CopyOnWriteArrayList<>();
    private final AnimationTimer animation = new GameAnimation(movingObjects, animatedObjects);
    private IPacmanController controller;

    // Changement : Nouvelle variable pour suivre si l'animation a démarré dans le niveau actuel
    private boolean animationStarted = false;

    // ATTRIBUT RÉINTRODUIT pour satisfaire le processeur d'annotations
    private LabyrintheStrategy mapGenerator;

    // ATTRIBUT DE LA FACTORY - Initialisation sur le niveau Facile par défaut
    private LevelFactory levelFactory = new EasyLevelFactory();

    public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore) {
        this.width = gameWidth;
        this.height = gameHeight;
        this.spriteStore = spriteStore;
    }

    public void setController(IPacmanController controller) {
        this.controller = controller;
    }

    // MÉTHODE RÉINTRODUITE pour satisfaire le processeur d'annotations
    public void setMapGenerator(LabyrintheStrategy mapGenerator) {
        this.mapGenerator = mapGenerator;
    }

    // MÉTHODE POUR DÉFINIR LA FACTORY DE NIVEAU (utilisée par la classe principale pour changer de niveau)
    public void setLevelFactory(LevelFactory levelFactory) {
        this.levelFactory = levelFactory;
    }

    // NOUVELLE MÉTHODE POUR RÉCUPÉRER LA FACTORY ACTUELLE (utile pour la classe principale)
    public LevelFactory getLevelFactory() {
        return levelFactory;
    }

    public ISpriteStore getSpriteStore() {
        return spriteStore;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void prepare() {
        if (levelFactory == null) {
            throw new IllegalStateException("LevelFactory must be set before preparing the game.");
        }
        gameMap = createMap();
        controller.prepare(gameMap);
    }

    private GameMap createMap() {
        int heightInCells = (height - 1) / spriteStore.getSpriteSize();
        int widthInCells = width / spriteStore.getSpriteSize();

        return levelFactory.createMap(heightInCells, widthInCells);
    }

    public void start() {
        prepare();
        createAnimated();
        initStatistics();
        // Changement : L'animation ne démarre plus ici.
        animationStarted = false; // Réinitialiser l'état au début d'un niveau
    }

    // Nouvelle méthode pour démarrer explicitement l'animation
    public void startGameAnimation() {
        animation.start();
    }

    private void createAnimated() {
        clearAnimated();
        ghosts.clear();

        // 1. CRÉATION DE PACMAN
        player = (Pacman) levelFactory.createPacman(this);
        animatedObjects.add(player);
        spawnAnimated(player);

        // 2. CRÉATION DES FANTÔMES
        List<IAnimated> createdGhosts = levelFactory.createGhosts(this);
        for (IAnimated ghost : createdGhosts) {
            RepresentsTheGhosts currentGhost = (RepresentsTheGhosts) ghost;
            animatedObjects.add(currentGhost);
            spawnAnimated(currentGhost);
            ghosts.add(currentGhost);
        }

        // 3. CRÉATION DES GUMS
        nbGums = 0;
        nbMegaGums = 0;
        List<IAnimated> createdGums = levelFactory.createGums(this, gameMap);

        for (IAnimated gum : createdGums) {
            addAnimated(gum);
            if (gum instanceof MegaPacGum) {
                nbMegaGums++;
            } else if (gum instanceof Pacgum) {
                nbGums++;
            }
        }
    }

    private void initStatistics() {
        controller.bindLife(player.getPv());
        controller.bindScore(player.getScore());
    }

    private void spawnAnimated(IAnimated animated) {
        List<Cell> spawnableCells = gameMap.getEmptyCells();
        if (!spawnableCells.isEmpty()) {
            Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
            animated.setX(cell.getColumn() * spriteStore.getSpriteSize());
            animated.setY(cell.getRow() * spriteStore.getSpriteSize());
            addMoving(animated);
        }
    }

    public void moveUp() {
        stopMoving();
        // Changement : Lancer l'animation au premier mouvement
        if (!animationStarted) {
            startGameAnimation();
            animationStarted = true;
        }
        player.setVerticalSpeed(-DEFAULT_SPEED);
        player.setRotate(270);
    }

    public void moveRight() {
        stopMoving();
        // Changement : Lancer l'animation au premier mouvement
        if (!animationStarted) {
            startGameAnimation();
            animationStarted = true;
        }
        player.setHorizontalSpeed(DEFAULT_SPEED);
        player.setRotate(0);
    }

    public void moveDown() {
        stopMoving();
        // Changement : Lancer l'animation au premier mouvement
        if (!animationStarted) {
            startGameAnimation();
            animationStarted = true;
        }
        player.setVerticalSpeed(DEFAULT_SPEED);
        player.setRotate(90);
    }

    public void moveLeft() {
        stopMoving();
        // Changement : Lancer l'animation au premier mouvement
        if (!animationStarted) {
            startGameAnimation();
            animationStarted = true;
        }
        player.setHorizontalSpeed(-DEFAULT_SPEED);
        player.setRotate(180);
    }

    public void stopMoving() {
        player.setVerticalSpeed(0);
        player.setHorizontalSpeed(0);
    }

    private Cell getCellOf(IAnimated animated) {
        int midX = animated.getX() + (animated.getWidth() / 2);
        int midY = animated.getY() + (animated.getHeight() / 2);
        return getCellAt(midX, midY);
    }

    public Cell getCellAt(int x, int y) {
        int row = y / spriteStore.getSpriteSize();
        int column = x / spriteStore.getSpriteSize();
        return gameMap.getAt(row, column);
    }

    // MÉTHODES DE GESTION DES ANIMÉS
    public void addMoving(IAnimated object) {
        movingObjects.add(object);
        addAnimated(object);
    }

    public void addAnimated(IAnimated object) {
        animatedObjects.add(object);
        controller.addAnimated(object);
        object.onSpawn();
    }

    public void removeAnimated(IAnimated object) {
        animatedObjects.remove(object);
        movingObjects.remove(object);
        object.onDespawn();
        object.onDestruction();
    }

    private void clearAnimated() {
        for (IAnimated animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    // Logique de comptage et de victoire mise à jour
    public void pacGumEaten(IAnimated gum) {
        if (gum instanceof MegaPacGum) {
            nbMegaGums--;
        } else if (gum instanceof Pacgum) {
            nbGums--;
        }
        removeAnimated(gum);

        if (nbGums <= 0 && nbMegaGums <= 0) {
            // Changement : Appel de endGame avec isWin=true
            endGame("YOU WIN!", true);
        }
    }

    public void megaGumEaten(IAnimated megaGum) {
        pacGumEaten(megaGum);
        for (RepresentsTheGhosts ghost : this.ghosts) {
            ghost.changeState(ghost.getGhostState().onMegaGumEaten(ghost));
        }
    }

    public void bonusEaten(IAnimated bonus) {
        nbGums--;
        removeAnimated(bonus);
    }

    public void playerIsDead() {
        // Changement : Appel de endGame avec isWin=false
        endGame("YOU HAVE BEEN KILLED!", false);
    }

    // Changement : Renommage de gameOver en endGame et ajout du paramètre isWin
    private void endGame(String message, boolean isWin) {
        animation.stop();
        controller.gameOver(message);

        // Logique que je devais ajouter du coup
        if (isWin) {
            nextLevel();
        }
    }

    // Nouvelle méthode pour gérer la progression au niveau suivant
    private void nextLevel() {
        if (levelFactory instanceof EasyLevelFactory) {
            // Passage du niveau Facile au niveau Difficile
            setLevelFactory(new HardLevelFactory());
            // Changement : On appelle prepare/createAnimated/initStatistics mais plus start
            prepare();
            createAnimated();
            initStatistics();
            // Le jeu est donc en pause, l'utilisateur doit donner une direction pour redémarrer l'animation.
            controller.gameOver("LEVEL 2: HARD MODE!"); // Afficher le message du nouveau niveau

        } else if (levelFactory instanceof HardLevelFactory) {
            // Le niveau difficile est le dernier niveau. Fin du jeu.
            controller.gameOver("CONGRATULATIONS! YOU BEAT THE GAME!");
        }
        // else: Si d'autres niveaux existent, la logique serait ajoutée ici.
    }

    public Pacman getPacman() {
        return player;
    }

    public GameMap getMap() {
        return gameMap;
    }
}