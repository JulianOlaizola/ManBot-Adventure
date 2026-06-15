package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_BalaAlmacenar extends Entity{
	
	GamePanel gp;

	public OBJ_BalaAlmacenar(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = type_pickupOnly;
		name = "BalaAlmacenar";
		down1 = setup("/objects/Bala1", gp.tileSize, gp.tileSize);
		image = setup("/objects/Bala1", gp.tileSize, gp.tileSize);
		image2 = setup("/objects/Bala1Vacia", gp.tileSize, gp.tileSize);
	}

}
