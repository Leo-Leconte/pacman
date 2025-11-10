package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class GhostAlmostInvulnerable implements GhostState {
    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, IAnimated pacman) {
        return null;
    }

    @Override
    public void onMegaGumEaten(RepresentsTheGhosts ghost) {

    }

    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        return null;
    }

    @Override
    public GhostState nextState(long now) {
        return null;
    }
}
