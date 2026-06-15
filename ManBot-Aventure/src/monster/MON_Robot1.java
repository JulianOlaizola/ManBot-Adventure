package monster;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_BalaAlmacenar;
import object.OBJ_Tuercas_Vida;

public class MON_Robot1 extends Entity{

	public MON_Robot1(GamePanel gp) {
		super(gp);
		
		type = type_monster;
		name = "robot1";
		speed = 1;
		maxLife = 4;
		life = maxLife;
		exp = 2;
		
		solidArea.x = 15;
	    solidArea.y = 16;
	    solidArea.width = 40;
	    solidArea.height = 40;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		int entityBaseSize = gp.tileSize+10;
		
		getAttackImageW = entityBaseSize+15; 
        
        getAttackImageH = entityBaseSize+15;
		
		
		getImage();
	}
	
	public void getImage() {
		
		up1 = setup("/monster/Enemy1Arriba1", gp.tileSize+15, gp.tileSize+15);
		up2 = setup("/monster/Enemy1Arriba2", gp.tileSize+15, gp.tileSize+15);
		up3 = setup("/monster/Enemy1Arriba3", gp.tileSize+15, gp.tileSize+15);
		up4 = setup("/monster/Enemy1Arriba4", gp.tileSize+15, gp.tileSize+15);
		down1 = setup("/monster/Enemy1Abajo1", gp.tileSize+15*2, gp.tileSize+15);
		down2 = setup("/monster/Enemy1Abajo2", gp.tileSize+15*2, gp.tileSize+15);
		down3 = setup("/monster/Enemy1Abajo3", gp.tileSize+15*2, gp.tileSize+15);
		down4 = setup("/monster/Enemy1Abajo4", gp.tileSize+15*2, gp.tileSize+15);
		left1 = setup("/monster/Enemy1Izquierda1", gp.tileSize+15, gp.tileSize+15);
		left2 = setup("/monster/Enemy1Izquierda2", gp.tileSize+15, gp.tileSize+15);
		left3 = setup("/monster/Enemy1Izquierda3", gp.tileSize+15, gp.tileSize+15);
		left4 = setup("/monster/Enemy1Izquierda4", gp.tileSize+15, gp.tileSize+15);
		right1 = setup("/monster/Enemy1Derecha1", gp.tileSize+15, gp.tileSize+15);
		right2 = setup("/monster/Enemy1Derecha2", gp.tileSize+15, gp.tileSize+15);
		right3 = setup("/monster/Enemy1Derecha3", gp.tileSize+15, gp.tileSize+15);
		right4 = setup("/monster/Enemy1Derecha4", gp.tileSize+15, gp.tileSize+15);
		
	}
	public void setAction() {
		
		if(onPath == true) {
			
			int goalCol = (gp.player.worldX + gp.player.solidArea.x)/gp.tileSize;
			int goalRow = (gp.player.worldY + gp.player.solidArea.y)/gp.tileSize;
			
			if(gp.pFinder.pathList.isEmpty() || !gp.pFinder.pathList.contains(gp.pFinder.goalNode)) {
	             gp.pFinder.pathList.clear();
	        }

			searchPath(goalCol, goalRow);
			
		}
		
		else {
			
			actionLockCounter++;
			
			if(actionLockCounter == 120) {
				
				Random random = new Random();
				int i = random.nextInt(100)+1;

				if(i <= 25) {
				    direction = "up";
				}
				if(i > 25 && i <= 50) {
				    direction = "down";
				}
				if(i > 50 && i <= 75) {
				    direction = "left";
				}
				if(i > 75 && i <= 100) {
				    direction = "right";
				}
				
				actionLockCounter = 0;
				
			}
			
		}
		
	}
	
	public void damageReaction() {
		
		actionLockCounter = 0;
	//	direction = gp.player.direction;
		onPath = true;
		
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
