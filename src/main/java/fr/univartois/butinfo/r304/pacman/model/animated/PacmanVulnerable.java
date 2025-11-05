package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class PacmanVulnerable implements IPacmanState {

    private static final PacmanVulnerable INSTANCE = new PacmanVulnerable();

    private PacmanVulnerable() {}

    public static PacmanVulnerable getInstance() {
        return INSTANCE;
    }

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
        pacman.getPv().set(pacman.getPv().get() - 1);

        if (pacman.getPv().get() <= 0) {
            pacman.getGame().playerIsDead();
            return;
        }

        pacman.changeState(new PacmanInvulnerable());
    }

    @Override
    public void update(Pacman pacman, long now) {
        //Rien à faire ici
    }
}