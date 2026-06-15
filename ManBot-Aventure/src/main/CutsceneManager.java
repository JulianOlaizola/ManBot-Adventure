package main;

import java.awt.Graphics2D;

import entity.PlayerDummy;
import monster.MON_Boss;
import object.OBJ_Door_Blue;

public class CutsceneManager {

    GamePanel gp;
    Graphics2D g2;
    public int sceneNum;
    public int scenePhase;
    int cutsceneCounter = 0;

    public final int NA = 0;
    public final int MANBOTRON = 1;

    public CutsceneManager(GamePanel gp) {
        this.gp = gp;
    }
    public void draw(Graphics2D g2) {
        this.g2 = g2;
        
        switch(sceneNum) {
        case MANBOTRON: 
        	scene_MANBOTRON();
        	break;
        }

    }
    
    public void scene_MANBOTRON() {
        
        if(scenePhase == 0) {
            
            gp.bossBattleOn = true;
            
            for (int i = 0; i < gp.obj[1].length; i++) {
                if (gp.obj[gp.currentMap][i] == null) {
                    gp.obj[gp.currentMap][i] = new OBJ_Door_Blue(gp);
                    gp.obj[gp.currentMap][i].worldX = gp.tileSize * 204;
                    gp.obj[gp.currentMap][i].worldY = gp.tileSize * 74;
                    gp.obj[gp.currentMap][i].temp = true;
                    break;
                }
            }
            
            for(int i = 0; i < gp.npc[1].length; i++) {

                if(gp.npc[gp.currentMap][i] == null) {
                    gp.npc[gp.currentMap][i] = new PlayerDummy(gp);
                    gp.npc[gp.currentMap][i].worldX = gp.player.worldX;
                    gp.npc[gp.currentMap][i].worldY = gp.player.worldY;
                    gp.npc[gp.currentMap][i].direction = gp.player.direction;
                    break;
                }
            }
            
            gp.player.drawing = false; 
            
            scenePhase++;
            
        }
        
        if(scenePhase == 1) {
            
            cutsceneCounter++;
            
            gp.player.worldY -= 2; 
            
            if(gp.player.worldY < gp.tileSize*58) {
            	scenePhase++;
            }

   
        }
        if (scenePhase == 2) {

            for(int i = 0; i < gp.monster[1].length; i++) {

                if (gp.monster[gp.currentMap][i] != null && 
                    gp.monster[gp.currentMap][i].name == MON_Boss.monName) {

                    gp.monster[gp.currentMap][i].spleep = false;
                    gp.ui.maruMonica = gp.monster[gp.currentMap][i];
                    scenePhase++;
                    break;
                }
            }
        }
        if (scenePhase == 3) {
        	
        	scenePhase++;
        	
        }
        	if (scenePhase == 4) {

        	    for (int i = 0; i < gp.npc[1].length; i++) {

        	    	if (gp.npc[gp.currentMap][i] != null && gp.npc[gp.currentMap][i].name == PlayerDummy.npcName) {
        	            gp.player.worldX = gp.npc[gp.currentMap][i].worldX;
        	            gp.player.worldY = gp.npc[gp.currentMap][i].worldY;
        	            gp.npc[gp.currentMap][i] = null;
        	            break;
        	        }
        	    }
        	    
        	    scenePhase++;
        	    
        	    
        	    gp.player.drawing = true;
        	    
        	    sceneNum = NA;
        	    scenePhase = 0;
        	    gp.gameState = gp.playState;
        	    
        	    gp.stopMusic();
        	    gp.playSE(5);
        	    
        	}
        

    }

}
