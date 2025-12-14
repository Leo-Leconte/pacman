package fr.univartois.butinfo.r304.pacman.model.ghost.state;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.RepresentsTheGhosts;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.IMPLEMENTATION)
public class GhostVulnerable implements GhostState {
    //va voir ghostinvulnerable si tu veux info
    private Sprite sprite;

    private static final long VULNERABLE_DURATION = 7000; // 7 secondes
    private long startTime;
    private final SpriteStore store = SpriteStore.getInstance();

    public GhostVulnerable() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        pacman.getScore().set(pacman.getScore().get() + 200);
        return new GhostFleeing();
    }

    @Override
    public GhostState onMegaGumEaten(RepresentsTheGhosts ghost) {
        this.startTime = System.currentTimeMillis();
        return this;
    }

    //ghostinvulnerable pour + d'info
    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        if (sprite == null) {
            sprite = store.getSprite(
                    5,
                    java.util.List.of(
                            "ghosts/hurt/1",
                            "ghosts/hurt/2"
                    )
            );
        }
        return sprite;
    }

    @Override
    public GhostState nextState(long now) {
        if (now - startTime >= VULNERABLE_DURATION) {
            return new GhostAlmostInvulnerable(); // on passe en mode semi invulnerable
        }
        return this;
    }

    @Override
    public void onCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        GhostState next = handlePacmanCollision(ghost, pacman);
        // CETAIT ICI LE SOUCIS , IL FALLAIT FAIRE QUE LE GHOST CHANGE DETAT , AVANT JE FAISAIS QUE CALCULER LETAT
        ghost.changeState(next);
    }
}
