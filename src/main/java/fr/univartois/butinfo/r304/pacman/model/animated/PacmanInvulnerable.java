package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class PacmanInvulnerable implements IPacmanState {

    // Timer pour l'invulnérabilité
    private final long invulnerabilityEndTime;
    private static final long INVULNERABILITY_DURATION_MS = 2000;

    public PacmanInvulnerable() {
        // Initialisation du temps de fin au moment de la création de l'état.
        this.invulnerabilityEndTime = System.currentTimeMillis() + INVULNERABILITY_DURATION_MS;
    }

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
        // Rien à faire ici, pacman est invincible
    }

    @Override
    public void update(Pacman pacman, long now) {
        // Timer pour l'invulnérabilité
        if (now >= invulnerabilityEndTime) {
            pacman.changeState(PacmanVulnerable.getInstance());
        }
    }
}