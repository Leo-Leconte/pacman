package fr.univartois.butinfo.r304.pacman.model.ghost.state;

import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.RepresentsTheGhosts;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.IMPLEMENTATION)
public class GhostAlmostInvulnerable implements GhostState {
    //si tu te demandes va voir ghostinvulnerable
    private Sprite sprite;

    private final long startTime;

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

    //si tu te demandes ce que ça fait , va voir ghostinvulnerable
    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        if (sprite == null) {
            sprite = SpriteStore.getInstance().getSprite(
                    5,
                    java.util.List.of(
                            "ghosts/hurt/1",
                            "ghosts/hurt/2",
                            "ghosts/afraid/1",
                            "ghosts/afraid/2"
                    )
            );
        }
        return sprite;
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
