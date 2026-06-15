package object;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

public class OBJ_Bala extends Projectile{
	
	GamePanel gp;

	public OBJ_Bala(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "Bala";
		speed = 10;
		maxLife = 80; //cantidad de frames que esta con vida
		life = maxLife;
		attack = 2;
		useCost = 1;
		alive = false;
		getImage();

	}
	
	public void getImage() {
		
		up1 = setup("/projectile/Bala2Arriba", gp.tileSize, gp.tileSize);
		down1 = setup("/projectile/Bala2Abajo", gp.tileSize, gp.tileSize);
		left1 = setup("/projectile/Bala2Izquierda", gp.tileSize, gp.tileSize);
		right1 = setup("/projectile/Bala2Derecha", gp.tileSize, gp.tileSize);

		
	}
	
	public boolean haveResource(Entity user) {
		
		boolean haveResource = false;
		if(user.bala >= useCost) {
			haveResource = true;
		}
		return haveResource;
	}
	
	public void subtracResource(Entity user) {
		user.bala -= useCost;
	}

}
