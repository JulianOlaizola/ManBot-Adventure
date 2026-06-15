package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Gasolina_Vida extends Entity {

    GamePanel gp;
    int value = 5;

    public OBJ_Gasolina_Vida(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = type_consumable;
        name = "Gasolina";
        down1 = setup("/objects/gasolina", gp.tileSize, gp.tileSize);
        description = "[Gasolina]\nCura tu vida un " + value + ".";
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
