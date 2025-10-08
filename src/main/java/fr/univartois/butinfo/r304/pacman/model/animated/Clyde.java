package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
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
