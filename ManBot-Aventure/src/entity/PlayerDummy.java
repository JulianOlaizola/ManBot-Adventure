package entity;

import main.GamePanel;

public class PlayerDummy extends Entity {

    public static final String npcName = "Dummy";

    public PlayerDummy(GamePanel gp) {
        super(gp);

        name = npcName;
        getImage();
    }

    public void getImage() {
    	up1 = setup("/player/GUNbotArriba1", gp.tileSize, gp.tileSize);
		up2 = setup("/player/GUNbotArriba2", gp.tileSize, gp.tileSize);
		down1 = setup("/player/GUNbotAbajo1", gp.tileSize, gp.tileSize);
		down2 = setup("/player/GUNbotAbajo2", gp.tileSize, gp.tileSize);
		left1 = setup("/player/GUNbotIzquierda1", gp.tileSize, gp.tileSize);
		left2 = setup("/player/GUNbotIzquierda2", gp.tileSize, gp.tileSize);
		right1 = setup("/player/GUNbotDerecha1", gp.tileSize, gp.tileSize);
		right2 = setup("/player/GUNbotDerecha2", gp.tileSize, gp.tileSize);
    }
}