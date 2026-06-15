package monster;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_BalaAlmacenar;
import object.OBJ_Tuercas_Vida;

public class MON_Robot2 extends Entity{
	
	public static final String monName = "Robot2";

	public MON_Robot2(GamePanel gp) {
		super(gp);
		
		type = type_monster;
		name = monName;
		speed = 1;
		maxLife = 6;
		life = maxLife;
		exp = 5;
		
		solidArea.x = 38; 
        solidArea.y = 40;     
        solidArea.width = 40;  
        solidArea.height = 46;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;

		attack = 2; 
		attackArea.width = 48; 
		attackArea.height = 48;
		
		int entityBaseSize = gp.tileSize+10;
        
        getAttackImageW = entityBaseSize*2; 
        
        getAttackImageH = entityBaseSize*2;
		
		getImage();
		getAttackImage();
	}
	
	public void getImage() {
		
		up1 = setup("/monster/Enemy2Arriba1", gp.tileSize+45, gp.tileSize+45);
		up2 = setup("/monster/Enemy2Arriba2", gp.tileSize+45, gp.tileSize+45);
		up3 = setup("/monster/Enemy2Arriba3", gp.tileSize+45, gp.tileSize+45);
		up4 = setup("/monster/Enemy2Arriba4", gp.tileSize+45, gp.tileSize+45);
		down1 = setup("/monster/Enemy2Abajo1", gp.tileSize+45, gp.tileSize+45);
		down2 = setup("/monster/Enemy2Abajo2", gp.tileSize+45, gp.tileSize+45);
		down3 = setup("/monster/Enemy2Abajo3", gp.tileSize+45, gp.tileSize+45);
		down4 = setup("/monster/Enemy2Abajo4", gp.tileSize+45, gp.tileSize+45);
		left1 = setup("/monster/Enemy2Izquierda1", gp.tileSize+45, gp.tileSize+45);
		left2 = setup("/monster/Enemy2Izquierda2", gp.tileSize+45, gp.tileSize+45);
		left3 = setup("/monster/Enemy2Izquierda3", gp.tileSize+45, gp.tileSize+45);
		left4 = setup("/monster/Enemy2Izquierda4", gp.tileSize+45, gp.tileSize+45);
		right1 = setup("/monster/Enemy2Derecha1", gp.tileSize+45, gp.tileSize+45);
		right2 = setup("/monster/Enemy2Derecha2", gp.tileSize+45, gp.tileSize+45);
		right3 = setup("/monster/Enemy2Derecha3", gp.tileSize+45, gp.tileSize+45);
		right4 = setup("/monster/Enemy2Derecha4", gp.tileSize+45, gp.tileSize+45);
		
	}
	public void getAttackImage() {
		
		attackUp1 = setup("/monster/Enemy2ArribaAtaque1", gp.tileSize+45, (gp.tileSize+45)*2);
		attackUp2 = setup("/monster/Enemy2ArribaAtaque2", gp.tileSize+45, (gp.tileSize+45)*2);
		attackDown1 = setup("/monster/Enemy2AbajoAtaque1", gp.tileSize+45, (gp.tileSize+45)*2);
		attackDown2 = setup("/monster/Enemy2AbajoAtaque2", gp.tileSize+45, (gp.tileSize+45)*2);
		attackLeft1 = setup("/monster/Enemy2IzquierdaAtaque1", (gp.tileSize+45)*2, gp.tileSize+45);
		attackLeft2 = setup("/monster/Enemy2IzquierdaAtaque2", (gp.tileSize+45)*2, gp.tileSize+45);
		attackRight1 = setup("/monster/Enemy2DerechaAtaque1", (gp.tileSize+45)*2, gp.tileSize+45);
		attackRight2 = setup("/monster/Enemy2DerechaAtaque2", (gp.tileSize+45)*2, gp.tileSize+45);
		
		
	}
	public void setAction() {
		
		if(onPath == true) {
			
			checkStopChasingOrNot(gp.player, 15, 100);

			if(gp.pFinder.pathList.isEmpty() || !gp.pFinder.pathList.contains(gp.pFinder.goalNode)) {
	             gp.pFinder.pathList.clear();
	        }

			searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
			
		}
		
		else {
			
			checkStartChasingOrNot(gp.player, 5, 100);
			
			getRandomDirection();
			
		}
		
		if(attacking == false) {
			checkAttackOrNot(30, gp.tileSize*4, gp.tileSize);
		}
		
	}
	
	public void damageReaction() {
		
		actionLockCounter = 0;
	//	direction = gp.player.direction;
		onPath = true; // Empieza a perseguir al recibir daño
	}
	public void checkDrop() {
		
		int i = new Random().nextInt(100)+1;

		if (i < 50) {
		    dropItem(new OBJ_BalaAlmacenar(gp));
		}

		if (i >= 50 && i < 100) {
		    dropItem(new OBJ_Tuercas_Vida(gp));
		}

		
	}
	

}