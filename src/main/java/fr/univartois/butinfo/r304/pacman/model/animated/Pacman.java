package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.Objects;

public class Pacman extends AbstractAnimated{

    private final IntegerProperty score;
    private final IntegerProperty pv;
    private IPacmanState currentState;
    private long endTime = 0;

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
        currentState.destroyWall(this, game.getMap(), game);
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
    public void changeState(IPacmanState newState) {
        currentState.changeState(newState);

        endTime= newState.timer();

        currentState = newState;
    }

    // Getter pour le temps de fin
    public long getEndTime() {
        return endTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pacman pacman = (Pacman) o;
        return endTime == pacman.endTime && Objects.equals(score, pacman.score) && Objects.equals(pv, pacman.pv) && Objects.equals(currentState, pacman.currentState);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), score, pv, currentState, endTime);
    }
}