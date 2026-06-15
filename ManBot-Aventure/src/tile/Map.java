package tile;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import main.GamePanel;

public class Map extends TileManager {

    GamePanel gp;
    public BufferedImage worldMap; 

    public Map(GamePanel gp) {
        super(gp);
        this.gp = gp;

        createWorldMap(); 
    }


    public void createWorldMap() {
    	
    	int mapCol = gp.tileM.realMaxCol[gp.currentMap];
        int mapRow = gp.tileM.realMaxRow[gp.currentMap];
        
        if (mapCol <= 0 || mapRow <= 0) {
            mapCol = gp.maxWorldCol;
            mapRow = gp.maxWorldRow;
        }
        
        int worldWidth = mapCol * gp.tileSize;
        int worldHeight = mapRow * gp.tileSize;
        
        worldMap = new BufferedImage(worldWidth, worldHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = (Graphics2D) worldMap.getGraphics();

        for (int row = 0; row < mapRow; row++) {
            for (int col = 0; col < mapCol; col++) {
                
                int tileNum = mapTileNum[gp.currentMap][col][row];
                
                int drawX = col * gp.tileSize;
                int drawY = row * gp.tileSize;
                
                if (tile[tileNum] != null && tile[tileNum].image != null) {
                    g2.drawImage(tile[tileNum].image, drawX, drawY, gp.tileSize, gp.tileSize, null);
                }
            }
        }
        g2.dispose(); 
    }
    
    public void drawFullMapScreen(Graphics2D g2) {
        
        g2.setColor(Color.black);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int mapWidth = 500;
        int mapHeight = 400;

        int mapX = gp.screenWidth / 2 - mapWidth / 2; 
        int mapY = gp.screenHeight / 2 - mapHeight / 2;
        
        g2.setColor(new Color(50, 50, 50)); 
        g2.fillRect(mapX, mapY, mapWidth, mapHeight);
        
        if (worldMap != null) {
            g2.drawImage(worldMap, mapX, mapY, mapWidth, mapHeight, null);
        } else {
            g2.setColor(Color.RED);
            g2.drawString("MAPA NO RENDERIZADO", mapX + 20, mapY + 20);
        }

        int mapCol = gp.tileM.realMaxCol[gp.currentMap];
        int mapRow = gp.tileM.realMaxRow[gp.currentMap];

        if (mapCol <= 0) { mapCol = gp.maxWorldCol; }
        if (mapRow <= 0) { mapRow = gp.maxWorldRow; }
        
        double scaleFactorX = (double) (mapCol * gp.tileSize) / mapWidth;
        double scaleFactorY = (double) (mapRow * gp.tileSize) / mapHeight;

        int playerX = (int) (mapX + gp.player.worldX / scaleFactorX);
        int playerY = (int) (mapY + gp.player.worldY / scaleFactorY);
        
        int playerSize = (int) (gp.tileSize / 4);
        
        g2.drawImage(gp.player.down1, playerX, playerY, playerSize, playerSize, null);
        
        g2.setFont(gp.ui.arial_40.deriveFont(32F));
        g2.setColor(Color.white);
        g2.drawString("Presiona [M] para cerrar", 20, 50);
    }
}