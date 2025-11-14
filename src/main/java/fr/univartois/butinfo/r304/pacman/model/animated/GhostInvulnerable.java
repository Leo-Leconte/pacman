package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GhostInvulnerable implements GhostState {

    private final SpriteStore spriteStore = new SpriteStore();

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
        String colorPath = "ghosts/" + ghost.getColor().name();

        return spriteStore.getSprite(
                colorPath + "/1",
                colorPath + "/2",
                colorPath + "/3",
                colorPath + "/4",
                colorPath + "/5",
                colorPath + "/6",
                colorPath + "/7",
                colorPath + "/8"
        );
    }

    @Override
    public GhostState nextState(long now) {
        return this;
    }

    @Override
    public void onCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        pacman.onCollisionWithGhost(ghost);
    }
}
