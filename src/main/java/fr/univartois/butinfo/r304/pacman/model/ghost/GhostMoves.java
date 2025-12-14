package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.INTERFACE)
public interface GhostMoves {
    void move(AbstractAnimated pacman, AbstractAnimated ghost);
}
