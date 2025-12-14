package fr.univartois.butinfo.r304.pacman.model.ghost.state;

import fr.univartois.butinfo.r304.pacman.model.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.ghost.RepresentsTheGhosts;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import fr.univartois.dpprocessor.designpatterns.state.StateDesignPattern;
import fr.univartois.dpprocessor.designpatterns.state.StateParticipant;

import java.util.List;

@StateDesignPattern(state = GhostState.class, participant = StateParticipant.IMPLEMENTATION)
public class GhostInvulnerable implements GhostState {

    //cette variable stocke le sprite (dans ce cas la liste de sprite) pour l'animation
    private Sprite sprite;

    @Override
    public GhostState handlePacmanCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        return this;
    }

    @Override
    public GhostState onMegaGumEaten(RepresentsTheGhosts ghost) {
        return new GhostVulnerable();
    }

    /*
    POURQUOI J'AI FAIT CA :
    Avant quand on creait le sprite deja on utilisait juste un string , donc c'etait un sprite
    d'une seule image , immobile
    Ensuite j'ai utilisé list of pour mettre une list de de sprite pour animation
    mais le soucis c'est que cette methode est appeler en boucle pour fournir les sprites
    donc en gros ça faisait la creation de l'animation en boucle => bloqué a la premiere
    frame de l'animation , donc j'ai mis un test et une variable , si la variable est null ,
    on charge l'animation , sinon on return just le sprite qui s'occupera d'envoyer la bonne frame
     */
    @Override
    public Sprite getSprite(RepresentsTheGhosts ghost) {
        if (sprite == null) {
            String colorPath = "ghosts/" + ghost.getColor().name().toLowerCase();
            sprite = SpriteStore.getInstance().getSprite(
                    5,
                    List.of(
                            colorPath + "/1",
                            colorPath + "/2",
                            colorPath + "/3",
                            colorPath + "/4",
                            colorPath + "/5",
                            colorPath + "/6",
                            colorPath + "/7",
                            colorPath + "/8"
                    )
            );
        }
        return sprite;
    }

    @Override
    public GhostState nextState(long now) {
        return this;
    }

    @Override
    public void onCollision(RepresentsTheGhosts ghost, Pacman pacman) {
        pacman.onCollisionWithGhost(ghost);
    }
}
