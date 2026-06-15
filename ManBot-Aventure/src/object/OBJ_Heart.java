package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Heart extends Entity{
	
	
	public OBJ_Heart(GamePanel gp) {
		super(gp);
		
		name = "corazon";
		image = setup("/objects/corazon_Completo", gp.tileSize, gp.tileSize);
		image2 = setup("/objects/corazon_Mitad", gp.tileSize, gp.tileSize);
		image3 = setup("/objects/corazon_Vacio", gp.tileSize, gp.tileSize);
		
	}

}
