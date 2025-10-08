package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import java.util.Random;

public class Clyde implements GhostMoves {

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {
        Random rand = new Random();
        int direction = rand.nextInt(4);
        switch (direction) {
            case 0:
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed((rand.nextInt(101) + 50));
                break;
            case 1:
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed((rand.nextInt(101) + 50) * -1);
                break;
            case 2:
                ghost.setHorizontalSpeed(0);
                ghost.setVerticalSpeed((rand.nextInt(101) + 50));
                break;
            case 3:
                ghost.setHorizontalSpeed(0);
                ghost.setVerticalSpeed((rand.nextInt(101) + 50) * -1);
                break;
            default:
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed(0);
                break;
        }
    }
}
