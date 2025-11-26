package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Pacman extends AbstractAnimated{

    private IntegerProperty score, pv;
    private IPacmanState currentState;
    private long invulnerabilityEndTime = 0;

    public Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        score = new SimpleIntegerProperty(0);
        pv = new SimpleIntegerProperty(3);

        //On initialise Pacman à vulnérable
        this.currentState = PacmanVulnerable.getInstance();
    }

    @Override
    public boolean onStep(long now) {
        //On update le state actuel
        currentState.update(this, System.currentTimeMillis());
        return super.onStep(now);
    }

    @Override
    public void onCollisionWith(IAnimated other) {other.onCollisionWithPacman(this);}

    @Override
    public void onCollisionWithGhost(IAnimated other) {
        currentState.handleGhostCollision(this, other);
    }
    @Override
    public void onCollisionWithPacgum(IAnimated other) {
        score.set(score.get() + 10);
    }

    public IntegerProperty getScore() {
        return score;
    }

    public IntegerProperty getPv() {
        return pv;
    }

    public PacmanGame getGame() {return game;}

    //Switch state
    public void changeState() {
        IPacmanState newState = currentState.changeState();

        // Si on passe à l'état invulnérable, on initialise son temps de fin
        if (newState instanceof PacmanInvulnerable) {
            final long INVULNERABILITY_DURATION_MS = 2000;
            // On stocke le temps de fin dans le contexte
            this.invulnerabilityEndTime = System.currentTimeMillis() + INVULNERABILITY_DURATION_MS;
        } else {
            // Optionnel : Réinitialiser si on quitte l'état (bonne pratique)
            this.invulnerabilityEndTime = 0;
        }

        currentState = newState;
    }

    // Getter pour le temps de fin
    public long getInvulnerabilityEndTime() {
        return invulnerabilityEndTime;
    }

    //Getter pacmanState
    public IPacmanState getPacmanState() {return currentState;}
}