package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class PacmanInvulnerable implements IPacmanState {

    // Timer pour l'invulnérabilité
    private static final long INVULNERABILITY_DURATION_MS = 2000;
    private static final String name = "invulnerable";

    // Initialisation du temps de fin au moment de la création de l'état.
    private final long invulnerabilityEndTime = System.currentTimeMillis() + INVULNERABILITY_DURATION_MS;

    public PacmanInvulnerable() {}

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


    //Getter pour le nom du state
    public String getName(){
        return name;
    }
}