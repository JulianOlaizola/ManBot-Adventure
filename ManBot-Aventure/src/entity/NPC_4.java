package entity;

import java.util.Random;

import main.GamePanel;


public class NPC_4 extends Entity{

	
	public NPC_4(GamePanel gp) {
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
		
			dialogue[0] = "Espera.";
			dialogue[1] = "En esta cueva esta el prototipo.";
			dialogue[2] = "ten cuidado al entrar, es una cueva grande \ny con muchos enemigos.";
			dialogue[3] = "Mata a todos.";
			dialogue[4] = "¡MATA!";
			dialogue[5] = "Suerte.";
			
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
