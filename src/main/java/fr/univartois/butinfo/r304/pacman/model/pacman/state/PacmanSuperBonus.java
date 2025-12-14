package fr.univartois.butinfo.r304.pacman.model.pacman.state;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.dpprocessor.designpatterns.singleton.Instance;
import fr.univartois.dpprocessor.designpatterns.singleton.SingletonDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IPacmanState.class, participant = StateParticipant.IMPLEMENTATION)
@SingletonDesignPattern
public final class PacmanSuperBonus implements IPacmanState {

    @Instance
    private static final PacmanSuperBonus INSTANCE = new PacmanSuperBonus();
    private static final long DURATION_MS = 10000; // 10 secondes

    private PacmanSuperBonus() {}

    @Instance
    public static PacmanSuperBonus getInstance() {
        return INSTANCE;
    }

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
        // les ghosts ne font pas de dégâts à pacman quand il est sous super bonus
    }

    @Override
    public void update(Pacman pacman, long now) {
        if (now >= pacman.getEndTime()) {
            pacman.changeState(PacmanVulnerable.getInstance());
            return;
        }
        PacmanFastVulnerable.getInstance().update(pacman, now);
    }

    @Override
    public String getName() {
        return "superbonus";
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        return System.currentTimeMillis() + DURATION_MS;
    }

    @Override
    public void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game) {
        PacmanWallBreaker.getInstance().destroyWall(pacman, gameMap, game);
    }
}