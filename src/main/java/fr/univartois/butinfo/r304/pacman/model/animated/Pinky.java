package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Pinky implements GhostMoves{
    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {
        int targetX = pacman.getX();
        int targetY = pacman.getY();

        final int offset = 4; //On prend une valeur de plus ou moins 4 cases autour de pacman

        double ySpeed = pacman.getHorizontalSpeed();
        double xSpeed = pacman.getVerticalSpeed();

        if (xSpeed > 0.0) {
            targetX += offset;
        } else if (xSpeed < 0.0) {
            targetX -= offset;
        } else if (ySpeed > 0.0) {
            targetY += offset;
        } else {
            targetY -= offset;
        }
        int ghostX = ghost.getX();
        int ghostY = ghost.getY();

        Random rand = new Random();

        if (ghostX < targetX) {
            ghost.setVerticalSpeed(0);
            ghost.setHorizontalSpeed((rand.nextInt(101) + 50));
        } else if (ghostX > targetX) {
            ghost.setVerticalSpeed(0);
            ghost.setHorizontalSpeed((rand.nextInt(101) + 50) * -1);
        } else if (ghostY < targetY) {
            ghost.setHorizontalSpeed(0);
            ghost.setVerticalSpeed((rand.nextInt(101) + 50));
        } else if (ghostY > targetY) {
            ghost.setHorizontalSpeed(0);
            ghost.setVerticalSpeed((rand.nextInt(101) + 50) * -1);
        }
    }
}
