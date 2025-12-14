package fr.univartois.butinfo.r304.pacman.model.map.generator;

import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.Wall;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.singleton.Instance;
import fr.univartois.dpprocessor.designpatterns.singleton.SingletonDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@SingletonDesignPattern
@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)

public final class MapGenerator implements LabyrintheStrategy {

    @Instance
    private static final MapGenerator INSTANCE = new MapGenerator();

    /**
     * le constructeur privé de la classe SpriteStore pour respecter le design pattern
     */
    private MapGenerator() {
    }

    @Instance
    public static MapGenerator getInstance() {
        return INSTANCE;
    }

    @Override
    public GameMap createMap(int height, int width) {
        GameMap gameMap = new GameMap(height, width);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1) {
                    //contour
                    Sprite wallSprite = SpriteStore.getInstance().getSprite("wall"); // identifiant à adapter
                    Wall wall = new Wall(wallSprite);
                    gameMap.setAt(i, j, new Cell(wall));
                }
                else {
                    Sprite pathsSprite = SpriteStore.getInstance().getSprite("path");
                    gameMap.setAt(i, j, new Cell(pathsSprite));

                }
            }
        }
        return gameMap;
    }
}
