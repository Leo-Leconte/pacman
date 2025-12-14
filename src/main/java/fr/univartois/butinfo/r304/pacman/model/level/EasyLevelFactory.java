package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.model.map.generator.LabyrintheStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.generator.MapGenerator;
import fr.univartois.butinfo.r304.pacman.model.map.generator.MapWallMid;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class EasyLevelFactory extends ALevelFactory{

    private final LabyrintheStrategy baseMapStrategy = new MapWallMid(
            new MapWallMid(
                    MapGenerator.getInstance(),
                    SpriteStore.getInstance()
            ),
            SpriteStore.getInstance()
    );

    public EasyLevelFactory() {
        // il faut pouvoir l'appeler dans PacmanGame
    }

    @Override
    public GameMap createMap(int height, int width) {
        return baseMapStrategy.createMap(height, width);
    }

    @Override
    public LevelFactory changeLevel(){
        return new HardLevelFactory();
    }
}