package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IPacmanState.class, participant = StateParticipant.INTERFACE)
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

    IPacmanState changeState(IPacmanState ps);

    long timer();

    void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game);
}