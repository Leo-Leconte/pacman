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
public final class PacmanFastVulnerable implements IPacmanState {

    // On utilise un Singleton car dans tout les cas il n'y a qu'une seul instance d'état
    // vulnérable ou invulnérable pour pacman
    @Instance
    private static final PacmanFastVulnerable INSTANCE = new PacmanFastVulnerable();
    private static final long SPEED_DURATION_MS = 10000;

    //Constructeur vide
    private PacmanFastVulnerable() {}

    //Getter pour l'instance
    @Instance
    public static PacmanFastVulnerable getInstance() {
        return INSTANCE;
    }

    //On vérifie si pacman touche un fantome
    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {

        //On enlève 1PV à pacman si c'est le cas
        pacman.getPv().set(pacman.getPv().get() - 1);

        //Si sa vie est à 0 (ou moins) alors il meurt et le joueur doit recommencer
        if (pacman.getPv().get() <= 0) {
            pacman.getGame().playerIsDead();
            return;
        }

        //On change de state et pacman devient invulnérable
        pacman.changeState(PacmanInvulnerable.getInstance());
    }

    @Override
    public void update(Pacman pacman, long now) {
        // Timer pour l'invulnérabilité
        if (now >= pacman.getEndTime()) {
            pacman.changeState(PacmanVulnerable.getInstance());
        }

        else if (pacman.getVerticalSpeed() < 0)
            pacman.setVerticalSpeed(-PacmanGame.DEFAULT_SPEED*1.5);
        else if (pacman.getVerticalSpeed() > 0)
            pacman.setVerticalSpeed(PacmanGame.DEFAULT_SPEED*1.5);
        else if (pacman.getHorizontalSpeed() < 0)
            pacman.setHorizontalSpeed(-PacmanGame.DEFAULT_SPEED*1.5);
        else if (pacman.getHorizontalSpeed() > 0)
            pacman.setHorizontalSpeed(PacmanGame.DEFAULT_SPEED*1.5);

    }

    //Getter pour le nom du state
    public String getName(){
        return "fastvulnerable";
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        return System.currentTimeMillis() + SPEED_DURATION_MS;
    }

    @Override
    public void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game) {
        //Rien à faire ici
    }
}