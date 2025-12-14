package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;
@SuppressWarnings("DuplicatedCode")
@StrategyDesignPattern(strategy = GhostMoves.class, participant  = StrategyParticipant.IMPLEMENTATION)
public class Blinky implements GhostMoves {

    private boolean estEnChasse = true;

    private long dernierBasculementTemps = System.currentTimeMillis();
    private final Random random = new Random();

    public boolean enFuite() {
        return !estEnChasse;
    }

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {

        long tempsActuel = System.currentTimeMillis();
        // 5 secondes
        long intervalleBasculement = 5000;
        if (tempsActuel - dernierBasculementTemps >= intervalleBasculement) {
            if (random.nextBoolean()) {
                estEnChasse = !estEnChasse;
            }
            dernierBasculementTemps = tempsActuel;
        }

        double pacmanX = pacman.getX();
        double pacmanY = pacman.getY();
        double ghostX = ghost.getX();
        double ghostY = ghost.getY();

        double differenceX = pacmanX - ghostX;
        double differenceY = pacmanY - ghostY;

        // Si en mode fuite on inverse pour s'éloigner de Pac-Man
        if (enFuite()) {
            differenceX = -differenceX;
            differenceY = -differenceY;
        }

        // reset
        ghost.setHorizontalSpeed(0);
        ghost.setVerticalSpeed(0);

        double vitesseBase = 110.0;
        if (Math.abs(differenceX) > Math.abs(differenceY)) {
            if (differenceX > 0) {
                ghost.setHorizontalSpeed(vitesseBase);
            } else {
                ghost.setHorizontalSpeed(-vitesseBase);
            }
        } else if (Math.abs(differenceY) > 0) {
            if (differenceY > 0) {
                ghost.setVerticalSpeed(vitesseBase);
            } else {
                ghost.setVerticalSpeed(-vitesseBase);
            }
        }
    }
}
