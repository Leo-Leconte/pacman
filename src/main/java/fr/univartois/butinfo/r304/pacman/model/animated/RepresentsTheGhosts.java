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

    Random random = new Random(); // celui ci c'est le random de la vitesse
    Random random2test = new Random(); // celui ci c'est le random pour savoir si on va verticalement ou horizontalement
    private EColor eColor;

    private long time;

    /**
     * Crée une nouvelle instance de RepresentsTheGhosts.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     * @param eColor    La couleur du fantôme.
     */
    public RepresentsTheGhosts(PacmanGame game, double xPosition, double yPosition, Sprite sprite, EColor eColor) {
        super(game, xPosition, yPosition, sprite);
        this.eColor = eColor;
    }

    public EColor getColor() {
        return eColor;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // au membre 1 de gérer l'interface
    }

    static final long MAXTIME = 4000;

    public boolean onStep(long timeDelta) {
        int random2 = random2test.nextInt(2) + 1;
        time += timeDelta;
        if (time >= MAXTIME) {
            if (random2 == 1) {
                setVerticalSpeed(0);
                setHorizontalSpeed((random.nextInt(101) + 50) * (random.nextBoolean() ? 1 : -1));
            } else {
                setHorizontalSpeed(0);
                setVerticalSpeed((random.nextInt(101) + 50) * (random.nextBoolean() ? 1 : -1));
            }
            time = 0;
        }


        // donc tt les x temps la valeur aléatoire change
        return super.onStep(timeDelta);
    }
}

