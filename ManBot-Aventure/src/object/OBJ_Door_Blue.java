package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Door_Blue extends Entity{

public OBJ_Door_Blue(GamePanel gp) {
		super(gp);
	
		name = "puertaAzul";
		down1 = setup("/objects/puertaAzul", gp.tileSize, gp.tileSize);
	
		collision = true;
		
		solidArea.x = 0;
		solidArea.y = 16;
		solidArea.width = 48;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
	}
}