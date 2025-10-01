package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Pacman extends AbstractAnimated{
    /**
     * Déclare les variables nécessaires au fonctionnement du jeu
     *
     * @variable score Le score actuel du Joueur
     * @variable pv    Le nombre de vies du Joueur
     */
    private IntegerProperty score, pv;
    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */

    protected Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        score = new SimpleIntegerProperty(0);
        pv = new SimpleIntegerProperty(3);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithPacman(this);
    }

    @Override
    public void onCollisionWithGhost(IAnimated other) {
        pv.set(pv.get() - 1);
        if(pv.get() < 0){
            game.playerIsDead();
        }
    }

    @Override
    public void onCollisionWithPacgum(IAnimated other) {
        score.set(score.get() + 100);
    }

    public IntegerProperty getScore() {
        return score;
    }

    public IntegerProperty getPv() {
        return pv;
    }
}
