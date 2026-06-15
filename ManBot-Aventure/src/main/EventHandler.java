package main;

import java.awt.Rectangle;

import object.OBJ_Door_Blue;
import entity.PlayerDummy;

public class EventHandler {

    GamePanel gp;
    EventRect eventRect[][][];
    
    int previousEventX, previousEventY;
    boolean canTouchEvent = true;
    
    int playerSolidAreaOriginalX;
    int playerSolidAreaOriginalY;

    public EventHandler(GamePanel gp) {
        this.gp = gp;
        
        eventRect = new EventRect[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        int map = 0;
        int col = 0;
        int row = 0;
        
        while(map < gp.maxMap) {
            while(col < gp.maxWorldCol && row < gp.maxWorldRow) {
                
                eventRect[map][col][row] = new EventRect();
                eventRect[map][col][row].x = 23;
                eventRect[map][col][row].y = 23;
                eventRect[map][col][row].width = 2;
                eventRect[map][col][row].height = 2;
                eventRect[map][col][row].eventDone = false;
                
                col++;
                if(col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            if(row == gp.maxWorldRow) {
                row = 0;
                col = 0;
                map++;
            }
        }
    }

    public void checkEvent() {

        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);
        if (distance > gp.tileSize) {
            canTouchEvent = true;
        }

        if (canTouchEvent == true) {
        	
        	if (hit(1, 204, 72, "any") == true) {
                if (eventRect[1][204][72].eventDone == false) {
                    MANBOTRON();
                    eventRect[1][204][72].eventDone = true;
                }
            }

        	int playerSolidAreaCenterX = gp.player.worldX + gp.player.solidArea.x + (gp.player.solidArea.width / 2);
            int playerSolidAreaBottomY = gp.player.worldY + gp.player.solidArea.y + gp.player.solidArea.height;
            int playerCol = playerSolidAreaCenterX / gp.tileSize;
            int playerRow = playerSolidAreaBottomY / gp.tileSize;
            int currentMap = gp.currentMap;

            if (playerCol >= 0 && playerRow >= 0 && 
                playerCol < gp.maxWorldCol && playerRow < gp.maxWorldRow) {

                int tileNum = gp.tileM.mapTileNum[currentMap][playerCol][playerRow];
                String imageName = gp.tileM.tile[tileNum].imageName;

                if (imageName != null && imageName.equals("entradaCueva")) {
                    if (currentMap == 0) { // mapa04
                        teleport(1, 195, 251);
                    //	teleport(1, 177, 74);
                    } else if (currentMap == 1) { // mapCastleNumeros
                        teleport(0, 170, 177);
                    }
                }
                if (imageName != null && imageName.equals("entradaCuevaEspada")) {
                    if (currentMap == 0) { // mapa04
                        teleport(2, 34, 40);
                    } else if (currentMap == 2) { // mapDungeonEspada
                        teleport(0, 212, 90);
                    }
                }
                if (imageName != null && imageName.equals("entradaCuevaExtra")) {
                    if (currentMap == 0) { // mapa04
                        teleport(3, 11, 125);
                    } else if (currentMap == 3) { // mapDungeonExtra
                        teleport(0, 60, 156);
                    }
                }
            }
        }
    }

    public boolean hit(int map, int col, int row, String reqDirection) {
        
        boolean hit = false;
        
        if(map == gp.currentMap) {
            
            int playerSolidAreaOriginalX = gp.player.solidArea.x;
            int playerSolidAreaOriginalY = gp.player.solidArea.y;
            
            gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
            gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
            
            eventRect[map][col][row].x = col*gp.tileSize + eventRect[map][col][row].x;
            eventRect[map][col][row].y = row*gp.tileSize + eventRect[map][col][row].y;
            
            if(gp.player.solidArea.intersects(eventRect[map][col][row])) {
                if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                    hit = true;
                    previousEventX = gp.player.worldX;
                    previousEventY = gp.player.worldY;
                }
            }
            
            gp.player.solidArea.x = playerSolidAreaOriginalX;
            gp.player.solidArea.y = playerSolidAreaOriginalY;

            eventRect[map][col][row].x = eventRect[map][col][row].x - col*gp.tileSize;
            eventRect[map][col][row].y = eventRect[map][col][row].y - row*gp.tileSize;
        }

        return hit;
    }

    public void teleport(int map, int col, int row) {
        
        gp.gameState = gp.playState;
        
        gp.currentMap = map;
        
        gp.map.createWorldMap(); 

        gp.player.worldX = gp.tileSize * col;
        gp.player.worldY = gp.tileSize * row;
        
        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
        canTouchEvent = false;
    }
    
    
    // dibiujar colision de enemigos
    class EventRect extends Rectangle {
        public boolean eventDone = false;
    }
    
    public void MANBOTRON() {
    	
    	if (gp.bossBattleOn == false) {
    	    gp.gameState = gp.cutsceneState;
    	    gp.csManager.sceneNum = gp.csManager.MANBOTRON;
    	}
    }
    
    public void restorePlayerAfterCutscene() {
        
        boolean dummyFound = false;

        for (int i = 0; i < gp.npc[1].length; i++) {
            
            if (gp.npc[gp.currentMap][i] != null && gp.npc[gp.currentMap][i].name.equals(PlayerDummy.npcName)) { 
                
                gp.player.worldX = gp.npc[gp.currentMap][i].worldX;
                gp.player.worldY = gp.npc[gp.currentMap][i].worldY;
                
                gp.npc[gp.currentMap][i] = null; 
                dummyFound = true;
                
                break; 
            }
        }
        
        if (!dummyFound) {
            gp.player.worldX = gp.tileSize * 205; 
            gp.player.worldY = gp.tileSize * 230; 
        }
    }

    public void startBossFight() {
        
        restorePlayerAfterCutscene(); 
        
        gp.gameState = gp.playState; 
       
        gp.bossBattleOn = true; 
        
        gp.csManager.sceneNum = gp.csManager.NA; 
        gp.csManager.scenePhase = 0; 
        gp.csManager.cutsceneCounter = 0;
        
        canTouchEvent = false;
    }
}
