package monster;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_BalaAlmacenar;
import object.OBJ_Key;
import object.OBJ_Key_Blue;
import object.OBJ_Tuercas_Vida;

public class MON_Boss extends Entity{
	
	public static final String monName = "MANBOTRON";

	public MON_Boss(GamePanel gp) {
		super(gp);
		
		type = type_monster;
		boss = true;
		name = monName;
		speed = 1;
		maxLife = 50;
		life = maxLife;
		exp = 1;
		spleep = true;
		
		int size = gp.tileSize*5;
		solidArea.x = 70;
	    solidArea.y = 48;
	    solidArea.width = size - 48*2;
	    solidArea.height = size - 48;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;

		attack = 2; 
		attackArea.width = 150; 
		attackArea.height = 150;
		
		int entityBaseSize = gp.tileSize * 3;
        
        getAttackImageW = entityBaseSize * 2; 
        getAttackImageH = entityBaseSize * 2;
		
		getImage();
		getAttackImage();
		setDialogue();
	}
	
	public void getImage() {
		
		int i = 3;
		
		up1 = setup("/monster/BossArriba1", gp.tileSize*i, gp.tileSize*i);
		up2 = setup("/monster/BossArriba2", gp.tileSize*i, gp.tileSize*i);
		up3 = setup("/monster/BossArriba3", gp.tileSize*i, gp.tileSize*i);
		up4 = setup("/monster/BossArriba4", gp.tileSize*i, gp.tileSize*i);
		down1 = setup("/monster/BossAbajo1", gp.tileSize*i, gp.tileSize*i);
		down2 = setup("/monster/BossAbajo2", gp.tileSize*i, gp.tileSize*i);
		down3 = setup("/monster/BossAbajo3", gp.tileSize*i, gp.tileSize*i);
		down4 = setup("/monster/BossAbajo4", gp.tileSize*i, gp.tileSize*i);
		left1 = setup("/monster/BossIzquierda1", gp.tileSize*i, gp.tileSize*i);
		left2 = setup("/monster/BossIzquierda2", gp.tileSize*i, gp.tileSize*i);
		left3 = setup("/monster/BossIzquierda3", gp.tileSize*i, gp.tileSize*i);
		left4 = setup("/monster/BossIzquierda4", gp.tileSize*i, gp.tileSize*i);
		right1 = setup("/monster/BossDerecha1", gp.tileSize*i, gp.tileSize*i);
		right2 = setup("/monster/BossDerecha2", gp.tileSize*i, gp.tileSize*i);
		right3 = setup("/monster/BossDerecha3", gp.tileSize*i, gp.tileSize*i);
		right4 = setup("/monster/BossDerecha4", gp.tileSize*i, gp.tileSize*i);
		
	}
	public void getAttackImage() {
		
		int i = 5;
		
		attackUp1 = setup("/monster/AtaqueBArriba1", gp.tileSize*i, (gp.tileSize*i)*2);
		attackUp2 = setup("/monster/AtaqueBArriba2", gp.tileSize*i, (gp.tileSize*i)*2);
		attackDown1 = setup("/monster/AtaqueBAbajo1", gp.tileSize*i, (gp.tileSize*i)*2);
		attackDown2 = setup("/monster/AtaqueBAbajo2", gp.tileSize*i, (gp.tileSize*i)*2);
		attackLeft1 = setup("/monster/AtaqueBIzquierda1", (gp.tileSize*i)*2, gp.tileSize*i);
		attackLeft2 = setup("/monster/AtaqueBIzquierda2", (gp.tileSize*i)*2, gp.tileSize*i);
		attackRight1 = setup("/monster/AtaqueBDerecha1", (gp.tileSize*i)*2, gp.tileSize*i);
		attackRight2 = setup("/monster/AtaqueBDerecha2", (gp.tileSize*i)*2, gp.tileSize*i);
		
		
	}
	
	
	public void setAction() {
		
		if(getTileDistance(gp.player) < 10) {
			
			moveTowardPlayer(60);
		}
		else {
			getRandomDirection();
		}
		
		if(attacking == false) {
			checkAttackOrNot(30, gp.tileSize*7, gp.tileSize);
		}
		
	}
	
	public void damageReaction() {
		
		actionLockCounter = 0;
	}
	
	
	public void checkDrop() {
		
		dropItem(new OBJ_Key_Blue(gp));

		
	}
	
	public void setDialogue() {
	    dialogue[0] = "¡INTRUSO! \n¿De verdad crees que puedes derrotarme?";
	    dialogue[1] = "Has llegado lejos, pero este es el final del camino.";
	    dialogue[2] = "¡Prepárate para ser aplastado!";
	}
	

}