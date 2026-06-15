package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key_Blue extends Entity {
	
	public OBJ_Key_Blue(GamePanel gp) {
		super(gp);
		
		name = "llaveAzul";
		down1 = setup("/objects/llaveAzul", gp.tileSize, gp.tileSize);
		description = "[" + name + "] \nUna llave para abrir puertas Azules";
		
	}

}
