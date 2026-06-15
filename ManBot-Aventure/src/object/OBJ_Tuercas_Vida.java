package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Tuercas_Vida extends Entity {

    GamePanel gp;
    int value = 2;

    public OBJ_Tuercas_Vida(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = type_consumable;
        name = "Tuercas";
        down1 = setup("/objects/Tuercas", gp.tileSize, gp.tileSize);
        description = "[Tuercas]\nCura tu vida un " + value + ".";
    }
    public void use(Entity entity) {

        gp.gameState = gp.dialogueState;
        gp.ui.currentDialogue = "Tomaste " + name + "!\n"+ "tu vida se recupera un " + value + ".";
        entity.life += value;
        if (gp.player.life > gp.player.maxLife) {
            gp.player.life = gp.player.maxLife;
        }

    }
}