package fr.univartois.butinfo.r304.pacman.model.map.generator;

import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.INTERFACE)

public interface LabyrintheStrategy {

    GameMap createMap(int height, int width);
}
