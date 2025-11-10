package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GhostFleeing implements GhostState {

    private final SpriteStore spriteStore = new SpriteStore();

    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        return this;
    }

    @Override
    public GhostState onMegaGumEaten(RepresentsTheGhosts ghost) {
        return null;
    }

    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        return spriteStore.getSprite("ghosts/afraid/1", "ghosts/afraid/2");
    }

    @Override
    public GhostState nextState(long now) {
        return this;
    }
}
