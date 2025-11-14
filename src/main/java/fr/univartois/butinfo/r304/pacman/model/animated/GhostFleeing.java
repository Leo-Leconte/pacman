package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GhostFleeing implements GhostState {

    private static final long FLEEING_DURATION = 5000; // 7 secondes
    private final SpriteStore spriteStore = new SpriteStore();
    private final long startTime;

    public GhostFleeing() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        return this;
    }

    @Override
    public GhostState onMegaGumEaten(RepresentsTheGhosts ghost) {
        return new GhostVulnerable();
    }

    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        return spriteStore.getSprite("ghosts/afraid/1", "ghosts/afraid/2");
    }

    @Override
    public GhostState nextState(long now) {
        if (now - startTime >= FLEEING_DURATION) {
            return new GhostInvulnerable();
        }
        return this;
    }

    @Override
    public void onCollision(RepresentsTheGhosts ghost,  Pacman pacman) {

    }
}
