package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.pacman.state.PacmanWallBreaker;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class KeyBonus extends AbstractAnimated {
    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    public KeyBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // le bonus n'a de collision qu'avec pacman le reste , on fait rien
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        ((Pacman) pacman).changeState(PacmanWallBreaker.getInstance());
        setDestroyed(true);
        game.bonusEaten(this);
    }
}
