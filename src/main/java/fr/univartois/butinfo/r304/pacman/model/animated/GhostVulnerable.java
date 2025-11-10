package fr.univartois.butinfo.r304.pacman.model.animated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GhostVulnerable implements GhostState {

    private static final long VULNERABLE_DURATION = 7000; // 7 secondes
    private long startTime;
    private SpriteStore store = new SpriteStore();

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

    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        return store.getSprite("/ghosts/afraid/1"
                                         ,"/ghosts/afraid/2");
    }

    @Override
    public GhostState nextState(long now) {
        if (now - startTime >= VULNERABLE_DURATION) {
            return new GhostAlmostInvulnerable(); // on passe en mode semi invulnerable
        }
        return this;
    }
}
