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
public final class PacmanVulnerable implements IPacmanState {

    // On utilise un Singleton car dans tout les cas il n'y a qu'une seul instance d'état
    // vulnérable ou invulnérable pour pacman
    @Instance
    private static final PacmanVulnerable INSTANCE = new PacmanVulnerable();

    //Constructeur vide
    private PacmanVulnerable() {}

    //Getter pour l'instance
    @Instance
    public static PacmanVulnerable getInstance() {
        return INSTANCE;
    }

    //On vérifie si pacman touche un fantome
    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {

        //On enlève 1PV à pacman si c'est le cas
        pacman.getPv().set(pacman.getPv().get() - 1);

        //Si sa vie est à 0 (ou moins) alors il meurt et le joueur doit recommencer
        if (pacman.getPv().get() <= 0) {
            pacman.getPv().set(0);
            pacman.getGame().playerIsDead();
            return;
        }

        //On change de state et pacman devient invulnérable
        pacman.changeState(PacmanInvulnerable.getInstance());
    }

    @Override
    public void update(Pacman pacman, long now) {
        //Rien à faire ici
    }

    //Getter pour le nom du state
    public String getName(){
        return "vulnerable";
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        return 0;
    }

    @Override
    public void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game) {
        //Rien à faire ici
    }
}