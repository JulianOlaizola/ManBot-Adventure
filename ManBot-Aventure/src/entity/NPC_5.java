package entity;

import java.util.Random;

import main.GamePanel;


public class NPC_5 extends Entity{

	
	public NPC_5(GamePanel gp) {
		super(gp);
		
		type = type_npc;
		speed = 0;
		
		int entityBaseSize = gp.tileSize+5;
		
		getAttackImageW = entityBaseSize+15; 
        
        getAttackImageH = entityBaseSize+15;
		
		getImage();
		setDialogue();
	}
		public void getImage() {
			
			up1 = setup("/npc/NPCAarriba1", gp.tileSize+15, gp.tileSize+15);
			up2 = setup("/npc/NPCAarriba2", gp.tileSize+15, gp.tileSize+15);
			up3 = setup("/npc/NPCAarriba3", gp.tileSize+15, gp.tileSize+15);
			up4 = setup("/npc/NPCAarriba4", gp.tileSize+15, gp.tileSize+15);
			down1 = setup("/npc/NPCAbajo1", gp.tileSize+15, gp.tileSize+15);
			down2 = setup("/npc/NPCAbajo2", gp.tileSize+15, gp.tileSize+15);
			down3 = setup("/npc/NPCAbajo3", gp.tileSize+15, gp.tileSize+15);
			down4 = setup("/npc/NPCAbajo4", gp.tileSize+15, gp.tileSize+15);
			left1 = setup("/npc/NPCIzquierda1", gp.tileSize+15, gp.tileSize+15);
			left2 = setup("/npc/NPCIzquierda2", gp.tileSize+15, gp.tileSize+15);
			left3 = setup("/npc/NPCIzquierda3", gp.tileSize+15, gp.tileSize+15);
			left4 = setup("/npc/NPCIzquierda4", gp.tileSize+15, gp.tileSize+15);
			right1 = setup("/npc/NPCDerecha1", gp.tileSize+15, gp.tileSize+15);
			right2 = setup("/npc/NPCDerecha2", gp.tileSize+15, gp.tileSize+15);
			right3 = setup("/npc/NPCDerecha3", gp.tileSize+15, gp.tileSize+15);
			right4 = setup("/npc/NPCDerecha4", gp.tileSize+15, gp.tileSize+15);
		}
		
		public void setDialogue() {
		
			dialogue[0] = "¡Lo lograste! Mataste a todos.";
			dialogue[1] = "Pero todavia quedan mas de esos sucios robots";
			dialogue[2] = "Si continúas, hay un pergamino con las coordenadas \n de las otras compañías.";
			dialogue[3] = "¡Suerte y que el Dios Máquina te guíe!";
			dialogue[4] = "¡MATA A CADA ROBOT QUE TE ENCUENTRES!";
			dialogue[5] = "¡Suerte, hijo!";
			
		}
		
		public void speak() {
			
			if(dialogue[dialogueIndex] == null) {
				dialogueIndex = 0;
			}
			gp.ui.currentDialogue = dialogue[dialogueIndex];
			dialogueIndex++;
			
			switch(gp.player.direction) {
			case "up":
				direction = "down";
				break;
			case "down":
				direction = "up";
				break;
			case "left":
				direction = "right";
				break;
			case "right":
				direction = "left";
				break;
			}
		}
		
	}
