package fr.univartois.butinfo.r304.pacman.model.ghost;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = GhostMoves.class, participant  = StrategyParticipant.IMPLEMENTATION)
public class Pinky implements GhostMoves {


    private double lastDX = 0;
    private double lastDY = 0;

    private double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {

        double pacmanX = pacman.getX();
        double pacmanY = pacman.getY();
        double ghostX = ghost.getX();
        double ghostY = ghost.getY();

        double targetX = pacmanX;
        double targetY = pacmanY;

        double hSpeed = pacman.getHorizontalSpeed();
        double vSpeed = pacman.getVerticalSpeed();

        // Suppression de estEnChasse, dernierBasculementTemps, INTERVALLE_BASULEMENT, et random
        // Pinky vise 4 cases devant Pac-Man (la ruse)
        int offset = 4;
        if (hSpeed < 0) { // Gauche
            targetX = pacmanX - offset;
        } else if (hSpeed > 0) { // Droite
            targetX = pacmanX + offset;
        } else if (vSpeed < 0) { // Haut
            targetY = pacmanY - offset;
        } else if (vSpeed > 0) { // Bas
            targetY = pacmanY + offset;
        }

        double bestDX = 0;
        double bestDY = 0;
        double currentBestDistance = Double.MAX_VALUE;

        double[][] moves = new double[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

        for (double[] move : moves) {
            double dx = move[0];
            double dy = move[1];

            if (dx == -lastDX && dy == -lastDY) {
                continue;
            }

            double nextX = ghostX + dx;
            double nextY = ghostY + dy;

            double newDistance = distance(nextX, nextY, targetX, targetY);

            if (newDistance < currentBestDistance) {
                currentBestDistance = newDistance;
                bestDX = dx;
                bestDY = dy;
            }
        }

        ghost.setHorizontalSpeed(0);
        ghost.setVerticalSpeed(0);

        if (bestDX != 0 || bestDY != 0) {

            double vitesseBase = 90.0;
            ghost.setHorizontalSpeed(bestDX * vitesseBase);
            ghost.setVerticalSpeed(bestDY * vitesseBase);

            lastDX = bestDX;
            lastDY = bestDY;
        }
    }
}