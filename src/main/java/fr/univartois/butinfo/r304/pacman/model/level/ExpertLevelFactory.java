package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.ArrayList;
import java.util.List;

@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.CONTEXT)
public class ExpertLevelFactory implements LevelFactory {

    // ✅ CORRECTION : Utilisation de MapHarder pour le niveau 3 (Expert)
    private final LabyrintheStrategy baseMapStrategy = new MapHarder(
            new MapWallMid(
                    MapGenerator.getInstance(),
                    SpriteStore.getInstance()
            ),
            SpriteStore.getInstance()
    );

    public ExpertLevelFactory() {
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
        List<RepresentsTheGhosts> ghosts = new ArrayList<>();
        ISpriteStore spriteStore = game.getSpriteStore();

        // Vitesse des fantômes AUGMENTÉE pour le niveau Expert
        double speed = PacmanGame.DEFAULT_SPEED * 1.3;

        // ... Logique de création des fantômes
        Blinky blinkyMove = new Blinky();
        RepresentsTheGhosts blinky = new RepresentsTheGhosts(game, 0, 0,
                spriteStore.getSprite("ghosts/red/1", "ghosts/red/2", "ghosts/red/3", "ghosts/red/4", "ghosts/red/5", "ghosts/red/6", "ghosts/red/7", "ghosts/red/8"),
                RepresentsTheGhosts.EColor.RED, blinkyMove);
        blinky.setHorizontalSpeed(speed);
        ghosts.add(blinky);

        Inky inkyMove = new Inky();
        inkyMove.setBlinky(blinky);
        RepresentsTheGhosts inky = new RepresentsTheGhosts(game, 0, 0,
                spriteStore.getSprite("ghosts/blue/1", "ghosts/blue/2", "ghosts/blue/3", "ghosts/blue/4", "ghosts/blue/5", "ghosts/blue/6", "ghosts/blue/7", "ghosts/blue/8"),
                RepresentsTheGhosts.EColor.BLUE, inkyMove);
        inky.setHorizontalSpeed(speed);
        ghosts.add(inky);

        GhostMoves moveStrategy;
        RepresentsTheGhosts.EColor[] remainingColors = {
                RepresentsTheGhosts.EColor.PINK,
                RepresentsTheGhosts.EColor.ORANGE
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
        return (List<IAnimated>) (List<?>) ghosts;
    }

    @Override
    public List<IAnimated> createGums(PacmanGame game, GameMap map) {
        List<IAnimated> gums = new ArrayList<>();
        List<Cell> emptyCells = map.getEmptyCells();

        // Probabilités RABAISSÉES pour les Mega-Gums (très rares)
        final double megaGumProba = 0.003;
        final double bonusProba = 0.008;
        final double superBonusProba = 0.004;
        int spriteSize = game.getSpriteStore().getSpriteSize();

        for (Cell cell : emptyCells) {
            int x = cell.getColumn() * spriteSize;
            int y = cell.getRow() * spriteSize;

            if (PacmanGame.RANDOM.nextDouble() < megaGumProba) {
                gums.add(new MegaPacGum(game, x, y, game.getSpriteStore().getSprite("megagum")));
            }
            else if (PacmanGame.RANDOM.nextDouble() < superBonusProba) {
                gums.add(new SuperBonus(game, x, y, game.getSpriteStore().getSprite("bonus/bell")));
            }
            else if (PacmanGame.RANDOM.nextDouble() < bonusProba) {
                if (PacmanGame.RANDOM.nextBoolean()) {
                    gums.add(new OrangeBonus(game, x, y, game.getSpriteStore().getSprite("bonus/orange")));
                } else {
                    gums.add(new CherryBonus(game, x, y, game.getSpriteStore().getSprite("bonus/cherries")));
                }
            }
            else if (PacmanGame.RANDOM.nextDouble() < bonusProba) {
                gums.add(new KeyBonus(game, x, y, game.getSpriteStore().getSprite("bonus/key")));
            }
            else{
                gums.add(new Pacgum(game, x, y, game.getSpriteStore().getSprite("pacgum")));
            }
        }
        return gums;
    }
}