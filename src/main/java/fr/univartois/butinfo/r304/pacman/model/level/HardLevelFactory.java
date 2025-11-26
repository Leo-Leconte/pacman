package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

import java.util.ArrayList;
import java.util.List;

public class HardLevelFactory implements LevelFactory{

    // Utilisation d'un décorateur spécifique pour la carte Difficile
    private final LabyrintheStrategy baseMapStrategy = new MapWallMidHarder(
            new MapWallMid(
                    MapGenerator.getInstance(),
                    SpriteStore.getInstance()
            ),
            SpriteStore.getInstance()
    );

    public HardLevelFactory() {
    }

    @Override
    public GameMap createMap(int height, int width) {
        return baseMapStrategy.createMap(height, width);
    }

    @Override
    public IAnimated createPacman(PacmanGame game) {
        ISpriteStore spriteStore = game.getSpriteStore();
        return new Pacman(game, 0, 0,
                spriteStore.getSprite("pacman/closed", "pacman/half-open", "pacman/open", "pacman/half-open"));
    }

    @Override
    public List<IAnimated> createGhosts(PacmanGame game) {
        List<IAnimated> ghosts = new ArrayList<>();
        ISpriteStore spriteStore = game.getSpriteStore();

        // Vitesse des fantômes AUGMENTÉE pour la difficulté (ex: 110% de la vitesse standard)
        double speed = PacmanGame.DEFAULT_SPEED * 1.1;

        // --- Création de Blinky (rouge)
        Blinky blinkyMove = new Blinky();
        RepresentsTheGhosts blinky = new RepresentsTheGhosts(game, 0, 0,
                spriteStore.getSprite("ghosts/red/1", "ghosts/red/2", "ghosts/red/3", "ghosts/red/4", "ghosts/red/5", "ghosts/red/6", "ghosts/red/7", "ghosts/red/8"),
                RepresentsTheGhosts.EColor.RED, blinkyMove);
        blinky.setHorizontalSpeed(speed);
        ghosts.add(blinky);

        // --- Création de Inky (bleu), lié à Blinky
        Inky inkyMove = new Inky();
        inkyMove.setBlinky(blinky);
        RepresentsTheGhosts inky = new RepresentsTheGhosts(game, 0, 0,
                spriteStore.getSprite("ghosts/blue/1", "ghosts/blue/2", "ghosts/blue/3", "ghosts/blue/4", "ghosts/blue/5", "ghosts/blue/6", "ghosts/blue/7", "ghosts/blue/8"),
                RepresentsTheGhosts.EColor.BLUE, inkyMove);
        inky.setHorizontalSpeed(speed);
        ghosts.add(inky);

        // --- Création des deux autres fantômes (Pinky et Clyde)
        GhostMoves moveStrategy;
        RepresentsTheGhosts.EColor[] remainingColors = {
                RepresentsTheGhosts.EColor.PINK, RepresentsTheGhosts.EColor.ORANGE
        };
        for (RepresentsTheGhosts.EColor color : remainingColors) {
            String colorPath = "ghosts/" + color.name().toLowerCase();
            moveStrategy = switch (color) {
                case PINK -> new Pinky();
                case ORANGE -> new Clyde();
                default -> new Clyde();
            };

            RepresentsTheGhosts ghost = new RepresentsTheGhosts(game, 0, 0,
                    spriteStore.getSprite(colorPath + "/1", colorPath + "/2", colorPath + "/3", colorPath + "/3", colorPath + "/4", colorPath + "/5", colorPath + "/6", colorPath + "/7", colorPath + "/8"),
                    color, moveStrategy);
            ghost.setHorizontalSpeed(speed);
            ghosts.add(ghost);
        }
        return ghosts;
    }

    @Override
    public List<IAnimated> createGums(PacmanGame game, GameMap map) {
        List<IAnimated> gums = new ArrayList<>();
        List<Cell> emptyCells = map.getEmptyCells();

        // Probabilité des Mega-Gums RÉDUITE (rend la "super-puissance" plus rare)
        final double megaGumProba = 0.005; // 0.8% -> 0.5% (Exemple)

        // Probabilité des Pac-Gums NORMALE RÉDUITE (pour un jeu plus long et moins de points)
        final double pacGumProba = 0.3; // 100% -> 30% des cases vides contiennent un pac-gum (Exemple)

        int spriteSize = game.getSpriteStore().getSpriteSize();

        for (Cell cell : emptyCells) {
            int x = cell.getColumn() * spriteSize;
            int y = cell.getRow() * spriteSize;

            // 1. On tente d'abord de placer un Mega-Gum
            if (PacmanGame.RANDOM.nextDouble() < megaGumProba) {
                gums.add(new MegaPacGum(game, x, y, game.getSpriteStore().getSprite("megagum")));

                // 2. Si pas de Mega-Gum, on tente de placer un Pac-Gum (seulement sur 30% des cases restantes)
            } else if (PacmanGame.RANDOM.nextDouble() < pacGumProba) {
                gums.add(new Pacgum(game, x, y, game.getSpriteStore().getSprite("pacgum")));
            }
        }
        return gums;
    }
}