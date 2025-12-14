package fr.univartois.butinfo.r304.pacman.model.ghost.state;

import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.RepresentsTheGhosts;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

import java.util.List;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.IMPLEMENTATION)
public class GhostFleeing implements GhostState {
    //si tu te demande ce que ça fait , va voir dans ghostinvulnerable
    private Sprite sprite;

    private static final long FLEEING_DURATION = 5000; // 7 secondes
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

    //si tu te demandes pourquoi regarde ghostinvulnerable
    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        if (sprite == null) {
            sprite = SpriteStore.getInstance().getSprite(
                    5,
                    List.of(
                            "ghosts/afraid/1",
                            "ghosts/afraid/2"
                    )
            );
        }
        return sprite;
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
        // dans le cas où ils fuient, on ne fait rien
    }
}
