package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class MapGenerator implements LabyrintheStrategy {

    private final SpriteStore spriteStore;

    public MapGenerator(SpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public GameMap createMap(int height, int width) {
        GameMap gameMap = new GameMap(height, width);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1) {
                    //contour
                    Sprite wallSprite = spriteStore.getSprite("wall"); // identifiant à adapter
                    Wall wall = new Wall(wallSprite);
                    gameMap.setAt(i, j, new Cell(wall));
                }
               /// else if (j == width / 2 && i != 1  && i != 2  && i !=  height-2 && i != height-3  ) { /// Q10 TP4 on veut une map avec des murs que sur le contour
               ///     //ligne de mur au mid
               ///     Sprite wallSprite = spriteStore.getSprite("wall"); // identifiant à adapter
               ///     Wall wall = new Wall(wallSprite);
               ///     gameMap.setAt(i, j, new Cell(wall));
               /// }
                else{
                    Sprite pathsSprite = spriteStore.getSprite("path");
                    gameMap.setAt(i, j, new Cell(pathsSprite));

                }
            }
        }

        return gameMap;
    }

}
