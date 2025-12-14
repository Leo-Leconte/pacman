package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Clyde implements GhostMoves {

    private final Random rand = new Random();

    private static final int COOLDOWN_DURATION = 100;

    private int cooldownCounter = 0;

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {

        if (cooldownCounter > 0) {
            cooldownCounter--;
            return;
        }

        cooldownCounter = COOLDOWN_DURATION;

        int speedMagnitude = rand.nextInt(101) + 50;

        int direction = rand.nextInt(4);

        switch (direction) {
            case 0: // Droite
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed(speedMagnitude);
                break;
            case 1: // Gauche
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed(speedMagnitude * (double)-1);
                break;
            case 2: // Bas
                ghost.setHorizontalSpeed(0);
                ghost.setVerticalSpeed(speedMagnitude);
                break;
            case 3: // Haut
                ghost.setHorizontalSpeed(0);
                ghost.setVerticalSpeed(speedMagnitude * (double)-1);
                break;
            default:
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed(0);
                break;
        }

    }
}