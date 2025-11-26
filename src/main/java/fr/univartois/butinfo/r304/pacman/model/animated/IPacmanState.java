package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public interface IPacmanState {

    /** Gère la collision avec un fantôme. */
    void handleGhostCollision(Pacman pacman, IAnimated ghost);

    /** * Gère la mise à jour périodique (utile pour les timers).
     * @param pacman Le contexte (Pacman).
     * @param now Le temps actuel en millisecondes.
     */
    void update(Pacman pacman, long now);


    //Getter pour le nom du state
    String getName();
}