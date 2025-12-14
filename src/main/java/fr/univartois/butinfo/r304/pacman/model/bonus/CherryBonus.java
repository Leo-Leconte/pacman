package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.pacman.state.PacmanInvulnerable;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class CherryBonus extends AbstractAnimated {
    /**
     * Classe qui réprésente le bonus qui rend Pacman invulnerable (image de cerise sur la map)
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    public CherryBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        //pacman est invincible alors on fait rien ici
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        ((Pacman) pacman).changeState(PacmanInvulnerable.getInstance());
        setDestroyed(true); // disparait du jeu
        game.bonusEaten(this);
    }
}
