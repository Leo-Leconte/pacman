package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Pacman extends AbstractAnimated{

    private IntegerProperty score, pv;
    private boolean invulnerable = false;
    private IPacmanState currentState;

    private long invulnerabilityEndTime = 0;

    private static final long INVULNERABILITY_DURATION_MS = 2000;

    public Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        score = new SimpleIntegerProperty(0);
        pv = new SimpleIntegerProperty(3);

        this.currentState = PacmanVulnerable.getInstance();
    }

    @Override
    public boolean onStep(long now) {
        currentState.update(this, now);
        return super.onStep(now);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithPacman(this);
    }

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

    public void changeState(IPacmanState newState) {this.currentState = newState;}

    public IPacmanState getPacmanState() {return currentState;}
}