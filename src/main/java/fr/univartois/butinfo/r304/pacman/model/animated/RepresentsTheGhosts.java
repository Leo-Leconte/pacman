package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import java.util.Random;

public class RepresentsTheGhosts extends AbstractAnimated {
    public enum EColor {
        BLUE,
        ORANGE,
        PINK,
        RED;
    }

    private Random random = new Random();
    private EColor eColor;
    private long time;

    private static final long MAXTIME = 4000;

    public RepresentsTheGhosts(PacmanGame game, double xPosition, double yPosition, Sprite sprite, EColor eColor) {
        super(game, xPosition, yPosition, sprite);
        this.eColor = eColor;
    }

    public EColor getColor() {
        return eColor;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithGhost(this);
    }

    @Override
    public boolean onStep(long timeDelta) {
        time += timeDelta;

        if (time >= MAXTIME) {
            changeDirection();
            time = 0;
        }

        // Appeler le onStep parent pour gérer le déplacement
        boolean moved = super.onStep(timeDelta);

        // Si le fantôme n'a pas pu bouger (mur ou limite), changer de direction
        if (!moved) {
            changeDirection();
            // Réessayer de bouger
            moved = super.onStep(timeDelta);
        }

        return moved;
    }

    /**
     * Change la direction du fantôme de manière aléatoire
     */
    private void changeDirection() {
        int direction = random.nextInt(4);
        int speed = random.nextInt(101) + 50;

        switch (direction) {
            case 0: // Haut
                setVerticalSpeed(-speed);
                setHorizontalSpeed(0);
                break;
            case 1: // Bas
                setVerticalSpeed(speed);
                setHorizontalSpeed(0);
                break;
            case 2: // Gauche
                setHorizontalSpeed(-speed);
                setVerticalSpeed(0);
                break;
            case 3: // Droite
                setHorizontalSpeed(speed);
                setVerticalSpeed(0);
                break;
        }
    }
}