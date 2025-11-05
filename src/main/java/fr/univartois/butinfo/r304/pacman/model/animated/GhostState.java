package fr.univartois.butinfo.r304.pacman.model.animated;

public interface GhostState {
    void handle();
    void nextState(GhostState nextState);
}
