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
public final class PacmanInvulnerable implements IPacmanState {

    @Instance
    private static final PacmanInvulnerable INSTANCE = new PacmanInvulnerable();


    private PacmanInvulnerable() {}

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
        // Rien à faire ici, pacman est invincible
    }

    @Override
    public void update(Pacman pacman, long now) {
        // Timer pour l'invulnérabilité
        if (now >= pacman.getEndTime()) {
            pacman.changeState(PacmanVulnerable.getInstance());
        }
    }
    @Instance
    public static PacmanInvulnerable getInstance() {return INSTANCE;}

    //Getter pour le nom du state
    public String getName(){
        return "invulnerable";
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        long invulnerabilityDurationMs = 3000;
        return System.currentTimeMillis() + invulnerabilityDurationMs;
    }

    @Override
    public void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game) {
        //Rien à faire ici
    }
}