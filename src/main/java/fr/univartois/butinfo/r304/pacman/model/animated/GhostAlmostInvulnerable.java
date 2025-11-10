package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class GhostAlmostInvulnerable implements GhostState {
    // Timer pour l'invulnérabilité
    private long invulnerabilityDuration = 3000;
    private long startTime;

    public GhostAlmostInvulnerable() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        pacman.getScore().set(pacman.getScore().get() + 200);
        return new GhostFleeing();
    }

    @Override
    public GhostState onMegaGumEaten(RepresentsTheGhosts ghost) {
        return new GhostVulnerable();
    }

    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        return null;
    }

    @Override
    public GhostState nextState(long now) {
        if(now - startTime >= invulnerabilityDuration){
            return new GhostInvulnerable();
        }
        return null;
    }
}
