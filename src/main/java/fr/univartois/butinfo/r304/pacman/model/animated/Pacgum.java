package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Pacgum extends AbstractAnimated {


    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    protected Pacgum(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    private boolean eaten = false;

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithPacgum(this);
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        if (!eaten) {
            eaten = true;
            setDestroyed(true); // disparait du jeu
            game.pacGumEaten(this); // signale au jeu qu’elle est mangée
        }
    }

}
