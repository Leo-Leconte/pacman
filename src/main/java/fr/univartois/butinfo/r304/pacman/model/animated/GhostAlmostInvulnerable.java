package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GhostAlmostInvulnerable implements GhostState {
    private final long startTime;
    private final SpriteStore store = new SpriteStore();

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
        return store.getSprite("/ghosts/hurt/1",
                                          "/ghosts/hurt/2",
                                          "/ghosts/afraid/1",
                                          "/ghosts/afraid/2");
    }

    @Override
    public GhostState nextState(long now) {
        // Timer pour l'invulnérabilité
        long invulnerabilityDuration = 3000;
        if(now - startTime >= invulnerabilityDuration){
            return new GhostInvulnerable();
        }
        return null;
    }

    @Override
    public void onCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        GhostState next = handlePacmanCollision(ghost, pacman);
        // CETAIT ICI LE SOUCIS , IL FALLAIT FAIRE QUE LE GHOST CHANGE DETAT , AVANT JE FAISAIS QUE CALCULER LETAT
        ghost.changeState(next);
    }
}
