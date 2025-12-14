package fr.univartois.butinfo.r304.pacman.model.ghost.state;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.RepresentsTheGhosts;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.INTERFACE)
public interface GhostState {

    /**
     * Gère la collision entre un fantôme et Pacman
     * @return l'état du fantôme après la collision
     */
    GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman);

    /**
     * Gère le fait qu'une mega-gomme a été mangé
     */
    GhostState onMegaGumEaten(RepresentsTheGhosts ghost);

    /**
     * Retourne le sprite correspondant à l'état du fantôme
     * @return le sprite
     */
    Sprite getSprite(RepresentsTheGhosts ghost);

    /**
     * Détermine l'état suivant du fantôme en fonction du temps
     * @param now le temps actuel
     * @return le prochain état du fantôme
     */
    GhostState nextState(long now);

    void onCollision(RepresentsTheGhosts ghost, Pacman pacman);
}