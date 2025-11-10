package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.CONTEXT)
public class RepresentsTheGhosts extends AbstractAnimated {
    public enum EColor {
        BLUE,
        ORANGE,
        PINK,
        RED;
    }
    private GhostMoves type;
    private EColor eColor;

    private GhostState state;  // remplacer par un decorateur  !!!

    private long stateStartTime;

    public void setState(GhostState newState) {
        this.stateStartTime = System.currentTimeMillis();
        this.state = newState;
    }

    public void update(long now) {
        GhostState next = state.nextState(now);
        if (next != null) {
            setState(next);
        }
    }

    /**
     * Crée une nouvelle instance de RepresentsTheGhosts.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     * @param eColor    La couleur du fantôme.
     * @param type      La stratégie de déplacement utilisée par le fantome
     */

    public RepresentsTheGhosts(PacmanGame game, double xPosition, double yPosition, Sprite sprite, EColor eColor, GhostMoves type) {
        super(game, xPosition, yPosition, sprite);
        this.eColor = eColor;
        this.type = type;
    }

    public EColor getColor() {
        return eColor;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithGhost(this);
    }
    @Override
    public boolean onStep(long timeDelta) {
        type.move(game.getPacman(), this);
        return super.onStep(timeDelta);
    }

    //Switch state
    public void changeState(GhostState newState) {this.state = newState;}

    //Getter ghostState
    public GhostState getGhostState() {return state;}
}

