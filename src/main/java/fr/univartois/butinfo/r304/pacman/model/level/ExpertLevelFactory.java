package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class ExpertLevelFactory extends ALevelFactory{

    private final LabyrintheStrategy baseMapStrategy = new MapHarder(
            new MapWallMid(
                    MapGenerator.getInstance(),
                    SpriteStore.getInstance()
            ),
            SpriteStore.getInstance()
    );

    public ExpertLevelFactory() {
        // il faut pouvoir l'appeler dans PacmanGame
    }

    @Override
    public GameMap createMap(int height, int width) {
        return baseMapStrategy.createMap(height, width);
    }
}