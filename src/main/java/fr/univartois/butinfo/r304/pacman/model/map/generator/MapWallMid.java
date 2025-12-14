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
public class MapWallMid implements LabyrintheStrategy {

    private final LabyrintheStrategy strategy;

    private final SpriteStore spriteStore;

    public MapWallMid(LabyrintheStrategy strategy, SpriteStore spriteStore) {
        this.spriteStore = spriteStore;
        this.strategy = strategy;
    }

    @Override
    public GameMap createMap(int height, int width) {
        GameMap gameMap = strategy.createMap(height, width);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (j == width / 2 && i > 2  && i < height-3  ) {
                    //ligne de mur au mid
                    Sprite wallSprite = spriteStore.getSprite("wall"); // identifiant à adapter
                    Wall wall = new Wall(wallSprite);
                    gameMap.setAt(i, j, new Cell(wall));
                }
            }
        }

        return gameMap;
    }

}
