package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.singleton.Instance;
import fr.univartois.dpprocessor.designpatterns.singleton.SingletonDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

@StateDesignPattern(state = IPacmanState.class, participant = StateParticipant.IMPLEMENTATION)
@SingletonDesignPattern
public final class PacmanSuperBonus implements IPacmanState {

    @Instance
    private static final PacmanSuperBonus INSTANCE = new PacmanSuperBonus();
    private static final String name = "superbonus";
    private static final long DURATION_MS = 10000; // 10 secondes

    private PacmanSuperBonus() {}

    @Instance
    public static PacmanSuperBonus getInstance() {
        return INSTANCE;
    }

    @Override
    public void handleGhostCollision(Pacman pacman, IAnimated ghost) {
    }

    @Override
    public void update(Pacman pacman, long now) {
        if (now >= pacman.getEndTime()) {
            pacman.changeState(PacmanVulnerable.getInstance());
            return;
        }

        if (pacman.getVerticalSpeed() < 0)
            pacman.setVerticalSpeed(-PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getVerticalSpeed() > 0)
            pacman.setVerticalSpeed(PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getHorizontalSpeed() < 0)
            pacman.setHorizontalSpeed(-PacmanGame.DEFAULT_SPEED * 1.5);
        else if (pacman.getHorizontalSpeed() > 0)
            pacman.setHorizontalSpeed(PacmanGame.DEFAULT_SPEED * 1.5);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public IPacmanState changeState(IPacmanState ps) {
        return ps;
    }

    @Override
    public long timer() {
        return System.currentTimeMillis() + DURATION_MS;
    }

    @Override
    public void destroyWall(Pacman pacman, GameMap gameMap, PacmanGame game) {

        int pacmanCol = (int) pacman.getX();
        int pacmanRow = (int) pacman.getY();

        Sprite pathsSprite = SpriteStore.getInstance().getSprite("path");

        int[][] directions = {
                {pacmanCol - 1, pacmanRow - 1}, // Haut-Gauche
                {pacmanCol - 1, pacmanRow + pacman.getHeight()}, // Bas-Gauche
                {pacmanCol + pacman.getWidth(), pacmanRow - 1}, // Haut-Droite
                {pacmanCol + pacman.getWidth(), pacmanRow + pacman.getHeight()}  // Bas-Droite
        };

        int mapMaxRow = gameMap.getHeight() - 1; // Index max de la ligne
        int mapMaxCol = gameMap.getWidth() - 1;  // Index max de la colonne

        for (int[] dir : directions) {
            int targetCol = dir[0];
            int targetRow = dir[1];

            if (pacman.isOnWall(targetCol, targetRow)) {
                Cell cell = game.getCellAt(targetCol, targetRow);
                int cellRow = cell.getRow();
                int cellCol = cell.getColumn();

                // Vérification des limites pour empêcher la destruction des murs sur les bords
                if (cellRow > 0 && cellRow < mapMaxRow && cellCol > 0 && cellCol < mapMaxCol) {

                    System.out.println("Debug : Destruction du mur a la cellule (" + cellCol + ", " + cellRow + ")");

                    if(cellRow > mapMaxRow){
                        cellRow = mapMaxRow;
                    }
                    if(cellCol > mapMaxCol){
                        cellCol = mapMaxCol;
                    }

                    gameMap.setAt(cellRow, cellCol, new Cell(pathsSprite));
                    return;

                } else {
                    System.out.println("Debug : Tentative de destruction d'un mur de bordure a la cellule (" + cellCol + ", " + cellRow + ") - ACTION ANNULÉE.");
                    return;
                }
            }
        }
    }
}