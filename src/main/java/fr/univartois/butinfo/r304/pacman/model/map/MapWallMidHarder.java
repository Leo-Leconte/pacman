package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.decorator.DecoratorDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@DecoratorDesignPattern(LabyrintheStrategy.class)
@StrategyDesignPattern(strategy = LabyrintheStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class MapWallMidHarder implements LabyrintheStrategy {

    private final LabyrintheStrategy strategy;

    private final SpriteStore spriteStore;

    public MapWallMidHarder(LabyrintheStrategy strategy, SpriteStore spriteStore) {
        this.spriteStore = spriteStore;
        this.strategy = strategy;
    }

    @Override
    public GameMap createMap(int height, int width) {
        GameMap gameMap = strategy.createMap(height, width);

        int wallStartLeft = width/2-5;
        int wallEndRight = width/2+5;
        int wallStartTop = 3;
        int wallEndBottom = height-4;
        int mid = ((wallEndBottom + wallStartTop)/2);
        int firstWallMid = (mid + wallStartTop)/2;
        int secondWallMid = (mid + wallEndBottom)/2;

        System.out.println("wallStartLeft = " + wallStartLeft);
        System.out.println("wallEndRight = " + wallEndRight);
        System.out.println("wallStartTop = " + wallStartTop);
        System.out.println("wallEndBottom = " + wallEndBottom);
        System.out.println("midWallMid = " + mid);
        System.out.println("firstWallMid = " + firstWallMid);
        System.out.println("secondWallMid = " + secondWallMid);




        for(int i = wallStartTop; i <= wallEndBottom; i++) {
            for (int j = wallStartLeft; j <= wallEndRight; j++) {
                if (i == wallStartTop ||  i == wallEndBottom || i == mid || i == firstWallMid || i == secondWallMid) {
                    Sprite wallSprite = spriteStore.getSprite("wall");
                    Wall wall = new Wall(wallSprite);
                    gameMap.setAt(i, j, new Cell(wall));
                }
            }
        }
        return gameMap;
    }

}
