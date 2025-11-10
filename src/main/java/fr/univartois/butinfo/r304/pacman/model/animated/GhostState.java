package fr.univartois.butinfo.r304.pacman.model.animated;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public interface GhostState {
    GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman);
    GhostState onMegaGumEaten(RepresentsTheGhosts ghost);
    Sprite getSprite(RepresentsTheGhosts ghost);
    GhostState nextState(long now);  //gerer le temps ()
}