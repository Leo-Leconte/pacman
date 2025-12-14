package fr.univartois.butinfo.r304.pacman.model.map.generator;

import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.Wall;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.decorator.DecoratorDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@DecoratorDesignPattern(LabyrintheStrategy.class)
@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class MapHarder implements LabyrintheStrategy {

    private final LabyrintheStrategy strategy;
    private final SpriteStore spriteStore;

    public MapHarder(LabyrintheStrategy strategy, SpriteStore spriteStore) {
        this.spriteStore = spriteStore;
        this.strategy = strategy;
    }

    @Override
    public GameMap createMap(int height, int width) {
        GameMap gameMap = strategy.createMap(height, width);

        Sprite wallSprite = spriteStore.getSprite("wall");
        Wall wall = new Wall(wallSprite);

        int margin = 3;

        for (int i = margin; i < height - margin; i++) {
            for (int j = margin; j < width - margin; j++) {
                int bi = (i - margin) / 4;
                int bj = (j - margin) / 4;
                boolean fullBlock = ((bi + bj) % 2 == 0);

                if (fullBlock) {
                    int ii = (i - margin) % 4;
                    int jj = (j - margin) % 4;
                    boolean onBorder = ii == 0 || ii == 3 || jj == 0 || jj == 3;
                    boolean openingRight = (jj == 3 && ii == 1);
                    boolean openingDown = (ii == 3 && jj == 2);


                    if (onBorder && !openingRight && !openingDown) {
                        gameMap.setAt(i, j, new Cell(wall));
                    }
                }
            }
        }

        return gameMap;
    }


}