package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.pacman.state.PacmanSuperBonus;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class SuperBonus extends AbstractAnimated {

    public SuperBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // les ianimated ne font rien quand elles touchent
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        ((Pacman) pacman).changeState(PacmanSuperBonus.getInstance());

        setDestroyed(true);
        game.bonusEaten(this);
    }
}