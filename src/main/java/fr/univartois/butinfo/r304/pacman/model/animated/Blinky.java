package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;
@StrategyDesignPattern(strategy = GhostMoves.class, participant  = StrategyParticipant.IMPLEMENTATION)
public class Blinky implements GhostMoves {

    private boolean estEnChasse = true;

    private long dernierBasculementTemps = System.currentTimeMillis();
    private final long INTERVALLE_BASULEMENT = 5000; // 5 secondes
    private final Random random = new Random();

    private final double VITESSE_BASE = 110.0;

    public boolean enFuite() {
        return !estEnChasse;
    }

    public boolean enChasse() {
        return estEnChasse;
    }

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {

        // 1. GESTION DU CHANGEMENT D'ÉTAT ALÉATOIRE (basée sur le temps)
        long tempsActuel = System.currentTimeMillis();
        if (tempsActuel - dernierBasculementTemps >= INTERVALLE_BASULEMENT) {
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

        if (Math.abs(differenceX) > Math.abs(differenceY)) {
            if (differenceX > 0) {
                ghost.setHorizontalSpeed(VITESSE_BASE);
            } else {
                ghost.setHorizontalSpeed(-VITESSE_BASE);
            }
        } else if (Math.abs(differenceY) > 0) {
            if (differenceY > 0) {
                ghost.setVerticalSpeed(VITESSE_BASE);
            } else {
                ghost.setVerticalSpeed(-VITESSE_BASE);
            }
        }
    }
}
