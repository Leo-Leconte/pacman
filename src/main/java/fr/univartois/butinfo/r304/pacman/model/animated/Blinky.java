package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Blinky implements GhostMoves{
    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {

    }
}
