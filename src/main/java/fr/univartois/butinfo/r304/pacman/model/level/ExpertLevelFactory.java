package fr.univartois.butinfo.r304.pacman.model.level;

import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.model.map.generator.LabyrintheStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.generator.MapGenerator;
import fr.univartois.butinfo.r304.pacman.model.map.generator.MapHarder;
import fr.univartois.butinfo.r304.pacman.model.map.generator.MapWallMid;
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

    @Override
    public LevelFactory changeLevel(){
        //Aucun niveau suivant
        return null;
    }
}