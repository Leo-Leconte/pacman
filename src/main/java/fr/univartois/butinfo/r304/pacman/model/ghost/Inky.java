package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@SuppressWarnings("DuplicatedCode")
@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Inky implements GhostMoves {

    private AbstractAnimated blinky;

    private boolean estEnChasse = true;
    private long dernierBasculementTemps = System.currentTimeMillis();
    private final Random random = new Random();

    public void setBlinky(AbstractAnimated blinky) {
        this.blinky = blinky;
    }

    public boolean enFuite() {
        return !estEnChasse;
    }

    public boolean enChasse() {
        return estEnChasse;
    }

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated inky) {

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
        double blinkyX = blinky.getX();
        double blinkyY = blinky.getY();
        double inkyX = inky.getX();
        double inkyY = inky.getY();

        // CIBLE = point miroir de Blinky par rapport à Pac-Man
        double cibleX = 2 * pacmanX - blinkyX;
        double cibleY = 2 * pacmanY - blinkyY;

        // Si Inky est en fuite, il s’éloigne de cette cible
        if (enFuite()) {
            double diffX = cibleX - inkyX;
            double diffY = cibleY - inkyY;
            cibleX = inkyX - diffX;
            cibleY = inkyY - diffY;
        }

        double differenceX = cibleX - inkyX;
        double differenceY = cibleY - inkyY;

        // reset
        inky.setHorizontalSpeed(0);
        inky.setVerticalSpeed(0);

        // même logique de déplacement que Blinky (axe dominant)
        double vitesseBase = 110.0;
        if (Math.abs(differenceX) > Math.abs(differenceY)) {
            if (differenceX > 0) {
                inky.setHorizontalSpeed(vitesseBase);
            } else {
                inky.setHorizontalSpeed(-vitesseBase);
            }
        } else if (Math.abs(differenceY) > 0) {
            if (differenceY > 0) {
                inky.setVerticalSpeed(vitesseBase);
            } else {
                inky.setVerticalSpeed(-vitesseBase);
            }
        }
    }
}
