package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.pacman.state.PacmanFastVulnerable;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

//represente un bonus orange qui augmente la ms de pacman pendant 10S
public class OrangeBonus extends AbstractAnimated {
    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    public OrangeBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // le bonus a des collisions qu'avec pacman , le reste on ignore
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        ((Pacman) pacman).changeState(PacmanFastVulnerable.getInstance());
        setDestroyed(true); // disparait du jeu
        game.bonusEaten(this);
    }
}
