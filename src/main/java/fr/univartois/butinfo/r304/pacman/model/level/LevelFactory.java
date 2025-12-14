package fr.univartois.butinfo.r304.pacman.model.level;

import java.util.List;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;

public interface LevelFactory {

    GameMap createMap(int height, int width);

    IAnimated createPacman(PacmanGame game);

    List<IAnimated> createGhosts(PacmanGame game);

    List<IAnimated> createGums(PacmanGame game, GameMap map);

    LevelFactory changeLevel();
}