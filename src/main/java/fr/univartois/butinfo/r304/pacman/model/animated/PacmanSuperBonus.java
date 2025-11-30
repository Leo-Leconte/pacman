package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.dpprocessor.designpatterns.singleton.Instance;
import fr.univartois.dpprocessor.designpatterns.singleton.SingletonDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IPacmanState.class, participant = StateParticipant.IMPLEMENTATION)
@SingletonDesignPattern
public final class PacmanSuperBonus implements IPacmanState {

    @Instance
    private static final PacmanSuperBonus INSTANCE = new PacmanSuperBonus();
    private static final String name = "superbonus";
    private static final long DURATION_MS = 10000; // 10 secondes

    private PacmanSuperBonus() {}

    @Instance
    public static PacmanSuperBonus getInstance() {
        return INSTANCE;
    }

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
    }

    @Override
    public void update(Pacman pacman, long now) {
        if (now >= pacman.getEndTime()) {
            pacman.changeState(PacmanVulnerable.getInstance());
            return;
        }

        if (pacman.getVerticalSpeed() < 0)
            pacman.setVerticalSpeed(-PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getVerticalSpeed() > 0)
            pacman.setVerticalSpeed(PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getHorizontalSpeed() < 0)
            pacman.setHorizontalSpeed(-PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getHorizontalSpeed() > 0)
            pacman.setHorizontalSpeed(PacmanGame.DEFAULT_SPEED * 1.5);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        return System.currentTimeMillis() + DURATION_MS;
    }
}