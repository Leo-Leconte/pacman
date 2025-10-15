package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

import java.util.Random;

@StrategyDesignPattern(strategy = GhostMoves.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Pinky implements GhostMoves {

    private final Random rand = new Random();

    private int lastDX = 0;
    private int lastDY = 0;

    @Override
    public void move(AbstractAnimated pacman, AbstractAnimated ghost) {
        int targetX = pacman.getX();
        int targetY = pacman.getY();

        final int offset = 4;
        double xSpeed = pacman.getHorizontalSpeed();
        double ySpeed = pacman.getVerticalSpeed();

        if (xSpeed > 0.0) { targetX += offset; }
        else if (xSpeed < 0.0) { targetX -= offset; }
        else if (ySpeed > 0.0) { targetY += offset; }
        else if (ySpeed < 0.0) { targetY -= offset; }

        int ghostX = ghost.getX();
        int ghostY = ghost.getY();

        int speedMagnitude = rand.nextInt(101) + 50;

        int[][] possibleMoves = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} }; // Droite, Gauche, Bas, Haut

        int bestDX = 0;
        int bestDY = 0;
        double minDistance = Double.MAX_VALUE;

        for (int[] move : possibleMoves) {
            int dx = move[0];
            int dy = move[1];
            int nextX = ghostX + dx;
            int nextY = ghostY + dy;

            if ((dx == -this.lastDX && dx != 0) || (dy == -this.lastDY && dy != 0)) {
                continue;
            }

            if (!ghost.isOnWall(nextX, nextY)) {
                double distance = Math.abs(targetX - nextX) + Math.abs(targetY - nextY);

                if (distance < minDistance) {
                    minDistance = distance;
                    bestDX = dx;
                    bestDY = dy;
                }
            }
        }

        int deltaX = Math.abs(targetX - ghostX);
        int deltaY = Math.abs(targetY - ghostY);

        int chosenDX = 0;
        int chosenDY = 0;

        if (bestDX != 0 || bestDY != 0) {
            if (deltaX > deltaY && bestDX != 0) {
                chosenDX = bestDX;
            } else if (deltaY > deltaX && bestDY != 0) {
                chosenDY = bestDY;
            } else if (bestDX != 0) {
                chosenDX = bestDX;
            } else if (bestDY != 0) {
                chosenDY = bestDY;
            }
        }

        if (chosenDX != 0) {
            ghost.setHorizontalSpeed(chosenDX * speedMagnitude);
            ghost.setVerticalSpeed(0);
        } else if (chosenDY != 0) {
            ghost.setHorizontalSpeed(0);
            ghost.setVerticalSpeed(chosenDY * speedMagnitude);
        } else {
            ghost.setHorizontalSpeed(0);
            ghost.setVerticalSpeed(0);
        }
        this.lastDX = chosenDX;
        this.lastDY = chosenDY;
    }
}