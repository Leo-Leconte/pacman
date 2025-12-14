package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.state.GhostFleeing;
import fr.univartois.butinfo.r304.pacman.model.ghost.state.GhostInvulnerable;
import fr.univartois.butinfo.r304.pacman.model.ghost.state.GhostState;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.CONTEXT)
public class RepresentsTheGhosts extends AbstractAnimated {

    public enum EColor {
        BLUE,
        ORANGE,
        PINK,
        RED
    }
    private final GhostMoves type;
    private final EColor eColor;

    private GhostState state;  // remplacer par un decorateur  !!!


    public void changeState(GhostState newState) {
        this.state = newState;
        this.setSprite(newState.getSprite(this));
    }

    public GhostState getGhostState() {
        return this.state;
    }

    public void update(long now) {
        GhostState next = state.nextState(now);
        if (next != null) {
            changeState(next);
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
        this.state = new GhostInvulnerable();
    }

    public EColor getColor() {
        return eColor;
    }

    @Override
    public void onCollisionWithPacman(IAnimated pacman) {
        state.onCollision(this, (Pacman)pacman);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // dans ce cas on fait rien
    }

    @Override
    public boolean onStep(long timeDelta) {
        //ici dans le cas ou le fantome est mordu , on declenche la fuite
        if (state instanceof GhostFleeing) {
            //ici dans le cas ou le fantome est mordu , on declenche la fuite
            double dx = getX() - (double)game.getPacman().getX();
            double dy = getY() - (double)game.getPacman().getY();
            double speed = 110.0;

            setHorizontalSpeed(0);
            setVerticalSpeed(0);
            if (Math.abs(dx) > Math.abs(dy)) {
                // horizontal prioritaire
                if (dx > 0) {
                    //pacman a gauche , on va a droite
                    setHorizontalSpeed(speed);
                } else {
                    //pacman a droite , on va a gauche
                    setHorizontalSpeed(-speed);
                }
            } else {
                // vertical prioritaire
                if (dy > 0) {
                    //pacman en haut , on va en bas
                    setVerticalSpeed(speed);
                } else {
                    //pacman en bas , on va en haut
                    setVerticalSpeed(-speed);
                }
            }
        } else {
            // sinon on utilise leur strat normale
            type.move(game.getPacman(), this);
        }
        update(System.currentTimeMillis());
        return super.onStep(timeDelta);
    }
}

