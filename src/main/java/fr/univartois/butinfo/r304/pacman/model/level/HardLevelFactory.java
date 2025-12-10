package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class HardLevelFactory extends ALevelFactory{

    private final LabyrintheStrategy baseMapStrategy = new MapWallMidHarder(
            new MapWallMid(
                    MapGenerator.getInstance(),
                    SpriteStore.getInstance()
            ),
            SpriteStore.getInstance()
    );

    public HardLevelFactory() {
        // il faut pouvoir l'appeler dans PacmanGame
    }

    @Override
    public GameMap createMap(int height, int width) {
        return baseMapStrategy.createMap(height, width);
    }

    @Override
    public LevelFactory changeLevel(){
        return new ExpertLevelFactory();
    }
}