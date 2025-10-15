package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Pacman extends AbstractAnimated{

    private IntegerProperty score, pv;
    private boolean invulnerable = false;

    private long invulnerabilityEndTime = 0;

    private static final long INVULNERABILITY_DURATION_MS = 2000;

    public Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        score = new SimpleIntegerProperty(0);
        pv = new SimpleIntegerProperty(3);
    }

    public void handleInvulnerability() {
        if (invulnerable) {
            long tempsActuel = System.currentTimeMillis();

            if (tempsActuel >= invulnerabilityEndTime) {
                invulnerable = false;
                invulnerabilityEndTime = 0;
                System.out.println("Invulnérabilité désactivée (temps écoulé).");
            }
        }
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithPacman(this);
    }

    @Override
    public void onCollisionWithGhost(IAnimated other) {
        if (!invulnerable){
            pv.set(pv.get() - 1);
            enableInvulnerability();
        }
        handleInvulnerability();
        if(pv.get() <= 0){
            game.playerIsDead();
        }
    }

    public void enableInvulnerability(){
        this.invulnerabilityEndTime = System.currentTimeMillis() + INVULNERABILITY_DURATION_MS;

        this.invulnerable = true;
        System.out.println("Invulnérabilité activée pour " + INVULNERABILITY_DURATION_MS / 1000 + " secondes.");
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

    public boolean isInvulnerable() {
        return invulnerable;
    }
}