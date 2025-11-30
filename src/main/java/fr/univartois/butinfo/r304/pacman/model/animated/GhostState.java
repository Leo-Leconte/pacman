package fr.univartois.butinfo.r304.pacman.model.animated;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.INTERFACE)
public interface GhostState {

    /**
     * Gère la collision entre un fantôme et Pacman
     * @param ghost
     * @param pacman
     * @return l'état du fantôme après la collision
     */
    GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman);

    /**
     * Gère le fait qu'une mega-gomme a été mangé
     * @param ghost
     */
    GhostState onMegaGumEaten(RepresentsTheGhosts ghost);

    /**
     * Retourne le sprite correspondant à l'état du fantôme
     * @param ghost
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