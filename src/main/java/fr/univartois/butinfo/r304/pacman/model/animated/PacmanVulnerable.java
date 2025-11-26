package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class PacmanVulnerable implements IPacmanState {

    // On utilise un Singleton car dans tout les cas il n'y a qu'une seul instance d'état
    // vulnérable ou invulnérable pour pacman
    private static final PacmanVulnerable INSTANCE = new PacmanVulnerable();
    private static final String name = "vulnerable";

    //Constructeur vide
    private PacmanVulnerable() {}

    //Getter pour l'instance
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
            pacman.getGame().playerIsDead();
            return;
        }

        //On change de state et pacman devient invulnérable
        pacman.changeState(new PacmanInvulnerable());
    }

    @Override
    public void update(Pacman pacman, long now) {
        //Rien à faire ici
    }

    //Getter pour le nom du state
    public String getName(){
        return name;
    }
}