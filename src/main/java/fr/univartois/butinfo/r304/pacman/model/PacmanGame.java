/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.LabyrintheStrategy;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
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
    private int nbMegaGums = 4;
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();
    private final AnimationTimer animation = new GameAnimation(movingObjects, animatedObjects);
    private IPacmanController controller;
    private LabyrintheStrategy mapGenerator;

    public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore) {
        this.width = gameWidth;
        this.height = gameHeight;
        this.spriteStore = spriteStore;
    }

    public void setController(IPacmanController controller) {
        this.controller = controller;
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
        gameMap = createMap();
        controller.prepare(gameMap);
    }

    private GameMap createMap() {
        int heightInCells = (height - 1) / spriteStore.getSpriteSize();
        int widthInCells = width / spriteStore.getSpriteSize();
        return mapGenerator.createMap(heightInCells, widthInCells);
    }

    public void start() {
        prepare();
        createAnimated();
        initStatistics();
        animation.start();
    }

    private void createAnimated() {
        clearAnimated();

        player = new Pacman(this, 0, 0,
                spriteStore.getSprite("pacman/closed", "pacman/half-open", "pacman/open", "pacman/half-open"));
        animatedObjects.add(player);
        spawnAnimated(player);

        // --- Création de Blinky (rouge)
        Blinky blinkyMove = new Blinky();
        RepresentsTheGhosts blinky = new RepresentsTheGhosts(
                this,
                0,
                0,
                spriteStore.getSprite(
                        "ghosts/red/1",
                        "ghosts/red/2",
                        "ghosts/red/3",
                        "ghosts/red/4",
                        "ghosts/red/5",
                        "ghosts/red/6",
                        "ghosts/red/7",
                        "ghosts/red/8"
                ),
                RepresentsTheGhosts.EColor.RED,
                blinkyMove
        );
        blinky.setHorizontalSpeed(DEFAULT_SPEED * 0.8);
        animatedObjects.add(blinky);
        spawnAnimated(blinky);

        // --- Création de Inky (bleu), lié à Blinky
        Inky inkyMove = new Inky();
        inkyMove.setBlinky(blinky);
        RepresentsTheGhosts inky = new RepresentsTheGhosts(
                this,
                0,
                0,
                spriteStore.getSprite(
                        "ghosts/blue/1",
                        "ghosts/blue/2",
                        "ghosts/blue/3",
                        "ghosts/blue/4",
                        "ghosts/blue/5",
                        "ghosts/blue/6",
                        "ghosts/blue/7",
                        "ghosts/blue/8"
                ),
                RepresentsTheGhosts.EColor.BLUE,
                inkyMove
        );
        inky.setHorizontalSpeed(DEFAULT_SPEED * 0.8);
        animatedObjects.add(inky);
        spawnAnimated(inky);

        // --- Création des deux autres fantômes
        GhostMoves moveStrategy;
        RepresentsTheGhosts.EColor[] remainingColors = {
                RepresentsTheGhosts.EColor.PINK,
                RepresentsTheGhosts.EColor.ORANGE
        };

        for (RepresentsTheGhosts.EColor color : remainingColors) {
            String colorPath = "ghosts/" + color.name().toLowerCase();
            switch (color) {
                case PINK -> moveStrategy = new Pinky();
                case ORANGE -> moveStrategy = new Clyde();
                default -> moveStrategy = new Clyde();
            }

            IAnimated ghost = new RepresentsTheGhosts(
                    this,
                    0,
                    0,
                    spriteStore.getSprite(
                            colorPath + "/1",
                            colorPath + "/2",
                            colorPath + "/3",
                            colorPath + "/4",
                            colorPath + "/5",
                            colorPath + "/6",
                            colorPath + "/7",
                            colorPath + "/8"
                    ),
                    color,
                    moveStrategy
            );

            ghost.setHorizontalSpeed(DEFAULT_SPEED * 0.8);
            animatedObjects.add(ghost);
            spawnAnimated(ghost);
        }

        // --- Pac-Gommes
        List<Cell> emptyCells = gameMap.getEmptyCells();
        nbGums = emptyCells.size();

        for (Cell cell : emptyCells) {
            Pacgum pacgum = new Pacgum(
                    this,
                    cell.getColumn() * spriteStore.getSpriteSize(),
                    cell.getRow() * spriteStore.getSpriteSize(),
                    spriteStore.getSprite("pacgum")
            );
            addAnimated(pacgum);
        }

        // --- Mega Pac-Gommes ehe
        int spriteSize = spriteStore.getSpriteSize();
        Cell mg1 = emptyCells.get(0);
        Cell mg2 = emptyCells.get(emptyCells.size() / 4);
        Cell mg3 = emptyCells.get(emptyCells.size() / 2);
        Cell mg4 = emptyCells.get(3 * emptyCells.size() / 4);
        List<Cell> megaCells = List.of(mg1, mg2, mg3, mg4);
        for (Cell c : megaCells) {
            // ça remplace visuellement la normale mais on s'en fiche en vrai
            MegaPacGum megagum = new MegaPacGum(
                    this,
                    c.getColumn() * spriteSize,
                    c.getRow() * spriteSize,
                    spriteStore.getSprite("megagum")
            );
            addAnimated(megagum);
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
        player.setVerticalSpeed(-DEFAULT_SPEED);
        player.setRotate(270);
    }

    public void moveRight() {
        stopMoving();
        player.setHorizontalSpeed(DEFAULT_SPEED);
        player.setRotate(0);
    }

    public void moveDown() {
        stopMoving();
        player.setVerticalSpeed(DEFAULT_SPEED);
        player.setRotate(90);
    }

    public void moveLeft() {
        stopMoving();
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
        object.onDespawn();
        object.onDestruction();
    }

    private void clearAnimated() {
        for (IAnimated animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
    }

    public void pacGumEaten(IAnimated gum) {
        nbGums--;
        removeAnimated(gum);

        if (nbGums <= 0) {
            gameOver("YOU WIN!");
        }
    }

    public void megaGumEaten(IAnimated megaGum) {
        removeAnimated(megaGum);
        // quand les autres membres du groupe travaillant sur ça auront terminé, je mettrai la méthode qui change l'état des fantômes^^
    }

    public void playerIsDead() {
        gameOver("YOU HAVE BEEN KILLED!");
    }

    private void gameOver(String message) {
        animation.stop();
        controller.gameOver(message);
    }

    public void setMapGenerator(LabyrintheStrategy mapGenerator) {
        this.mapGenerator = mapGenerator;
    }

    public Pacman getPacman() {
        return player;
    }

    public GameMap getMap() {
        return gameMap;
    }
}
