package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key extends Entity {
	
	public OBJ_Key(GamePanel gp) {
		super(gp);
		
		name = "llave";
		down1 = setup("/objects/llave", gp.tileSize, gp.tileSize);
		description = "[" + name + "] \nUna llave para abrir puertas comunes";
		
		
	}

}
