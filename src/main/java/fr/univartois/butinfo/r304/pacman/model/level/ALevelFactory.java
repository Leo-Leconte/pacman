package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.bonus.*;
import fr.univartois.butinfo.r304.pacman.model.ghost.*;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

import java.util.ArrayList;
import java.util.List;

public abstract class ALevelFactory implements  LevelFactory {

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
        double speed = PacmanGame.DEFAULT_SPEED * 0.8;

        RepresentsTheGhosts.EColor[] remainingColors = createGhost(game, ghosts, spriteStore, speed);

        GhostMoves moveStrategy;

        for (RepresentsTheGhosts.EColor color : remainingColors) {
            String colorPath = "ghosts/" + color.name().toLowerCase();
            if(color == RepresentsTheGhosts.EColor.PINK) {
                moveStrategy = new Pinky();
            } else {
                moveStrategy = new Clyde();
            }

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
                int r = PacmanGame.RANDOM.nextInt(3);
                switch (r) {
                    case 0:
                        gums.add(new OrangeBonus(game, x, y, game.getSpriteStore().getSprite("bonus/orange")));
                        break;
                    case 1:
                        gums.add(new CherryBonus(game, x, y, game.getSpriteStore().getSprite("bonus/cherries")));
                        break;
                    default:
                        gums.add(new KeyBonus(game, x, y, game.getSpriteStore().getSprite("bonus/key")));
                }
            }
            else{
                gums.add(new Pacgum(game, x, y, game.getSpriteStore().getSprite("pacgum")));
            }
        }
        return gums;
    }

    static RepresentsTheGhosts.EColor[] createGhost(PacmanGame game, List<IAnimated> ghosts, ISpriteStore spriteStore, double speed) {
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

        return new RepresentsTheGhosts.EColor[]{
                RepresentsTheGhosts.EColor.PINK,
                RepresentsTheGhosts.EColor.ORANGE
        };
    }
}
