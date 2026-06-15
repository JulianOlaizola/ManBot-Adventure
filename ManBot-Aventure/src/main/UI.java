package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.text.DecimalFormat;

import javax.imageio.ImageIO;

import object.OBJ_BalaAlmacenar;
import object.OBJ_Heart;
import entity.Entity;

public class UI {
	
    GamePanel gp;
    Graphics2D g2;
    
    public UtilityTool uTool = new UtilityTool();
    
    public Font arial_20;
    public Font arial_40;
	Font arial_80B;
    BufferedImage corazon_Completo, corazon_Mitad, corazon_Vacio, bala_completo, bala_vacio;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";
    public int commandNum = 0;
    public int gameOverCommandNum = 0;
    public int slotCol = 0;
    public int slotRow = 0;
    public int subState = 0;

    double playTime;
    DecimalFormat dFormat = new DecimalFormat("#0.00");
	public Object maruMonica;
	public BufferedImage menuImage;

	public BufferedImage setup(String imagePath) {
	    BufferedImage image = null;

	    try {
	        image = ImageIO.read(getClass().getResourceAsStream("/" + imagePath + ".png")); 

	    } catch (IOException e) {
	        System.err.println("Error al cargar imagen: " + imagePath);
	        e.printStackTrace();
	    }
	    return image;
	}
	
    public UI (GamePanel gp) {
        this.gp = gp;

        arial_20 = new Font("Arial", Font.PLAIN, 20);
        arial_40 = new Font("Arial", Font.PLAIN, 40);
        arial_80B = new Font("Arial", Font.BOLD, 80);
        
        Entity heart = new OBJ_Heart(gp);
        corazon_Completo = heart.image;
        corazon_Mitad = heart.image2;
        corazon_Vacio = heart.image3;
        Entity bala = new OBJ_BalaAlmacenar(gp);
        bala_completo = bala.image;
        bala_vacio = bala.image2;
        
        menuImage = setup("player/MenuImage");
        
    }

    public void showMessage(String text) {

        message = text;
        messageOn = true;
    }
    
    public void draw(Graphics2D g2) {
    	
    	this.g2 = g2;
    	
    	g2.setFont(arial_40);
    	g2.setColor(Color.white);
    	
    	if(gp.gameState == gp.titleState) {
    		drawTitleScreen();
    	}
    	
    	if(gp.gameState == gp.playState) {
    		drawMonsterLife();
    		drawPlayerLife();
    	}
    	if(gp.gameState == gp.pauseState) {
    		drawPlayerLife();
    		drawPauseScreen();
    	}
    	if(gp.gameState == gp.dialogueState) {
    		drawDialogueScreen();
    	}
    	if(gp.gameState == gp.characterState) {
        	drawCharacterScreen();
        	drawInventory();
        	}
    	if(gp.gameState == gp.optionsState) {
        	drawOptionsScreen();
        	}
    	if(gp.gameState == gp.gameOverState) {
        	drawGameOverScreen();
        	}
    	
    	/*
    	g2.setFont(arial_20);
    	g2.setColor(Color.WHITE);

    	// 1. Obtener coordenadas del mundo
    	int worldX = gp.player.worldX;
    	int worldY = gp.player.worldY;

    	// 2. Calcular coordenadas del Tile (Tile X = WorldX / tileSize)
    	int tileX = worldX / gp.tileSize;
    	int tileY = worldY / gp.tileSize;

    	// 3. Mostrar el Mapa Actual (opcional pero útil)
    	String mapInfo = "Map: " + gp.currentMap;
    	g2.drawString(mapInfo, 10, gp.screenHeight - 120);

    	// 4. Mostrar Coordenadas en Píxeles
    	String coordsPixeles = "WorldX: " + worldX + " WorldY: " + worldY;
    	// 10 píxeles desde la izquierda, 80 píxeles desde el fondo
    	g2.drawString(coordsPixeles, 10, gp.screenHeight - 80); 

    	// 5. Mostrar Coordenadas en Tiles (¡Estas son las que usarás en AssetSetter.java!)
    	String coordsTiles = "TileX: " + tileX + " TileY: " + tileY;
    	// 10 píxeles desde la izquierda, 40 píxeles desde el fondo
    	g2.drawString(coordsTiles, 10, gp.screenHeight - 40);
    
    */
    }
public void drawPlayerLife() {
    	
    	int x = gp.tileSize/2;
    	int y = gp.tileSize/2;
    	int i = 0;
        final int maxHeartsPerRow = 5;
    	
    	//dibujar espacio de vida (corazones vacíos)
    	while(i < gp.player.maxLife/2) {
    		g2.drawImage(corazon_Vacio, x, y, null);
    		i++;
    		x += gp.tileSize;
            
            if (i % maxHeartsPerRow == 0) { 
                x = gp.tileSize/2; 
                y += gp.tileSize;
            }
    	}
    	
    	x = gp.tileSize/2;
    	y = gp.tileSize/2;
    	i = 0;
        int heartCounter = 0;
    	
    	while(i < gp.player.life) {
    		g2.drawImage(corazon_Mitad, x, y, null);
    		i++;
    		if(i < gp.player.life) {
    			g2.drawImage(corazon_Completo, x, y, null);
    		}
    		i++;
            
            heartCounter++;
    		x += gp.tileSize;
            
            if (heartCounter % maxHeartsPerRow == 0) { 
                x = gp.tileSize/2; 
                y += gp.tileSize;
            }
    	}
    	
        int balaY = (int)(gp.tileSize*1.5); 
        if (gp.player.maxLife / 2 > maxHeartsPerRow) {
            balaY = (int)(gp.tileSize*2.5);
        }
        
    	//dibujar espacio de bala
    	x = (gp.tileSize/2)-5;
    	y = balaY;
    	i = 0;
    	while (i < gp.player.maxBala) {
    	    g2.drawImage (bala_vacio, x, y, null);
    	    i++;
    	    x += 35;
    	}

    	// dibujar bala
    	x = (gp.tileSize/2)-5;
    	y = balaY;
    	i = 0;
    	while (i < gp.player.bala) {
    	    g2.drawImage (bala_completo, x, y, null);
    	    i++;
    	    x += 35;
    	}
    }
    public void drawMonsterLife() {
    	
    	for(int i = 0; i < gp.monster[1].length; i++) {
    		
    		Entity monster = gp.monster[gp.currentMap][i] ;
    		
    		if(monster != null && monster.inCamera() == true) {
    			
    			//Barra de vida del monstruo
    			if(monster.hpBarOn == true && monster.boss == false) {
    				
    				int offsetX = 18;
    				
    				double oneScale = (double)gp.tileSize/monster.maxLife;
    				double hpBarValue = oneScale*monster.life;
    				
    				g2.setColor(new Color (35,35,35));
    				g2.fillRect(monster.getScreenX() + offsetX - 1, monster.getScreenY() - 16, gp.tileSize + 6, 12);
    				
    				g2.setColor(new Color (255,0,30));
    				g2.fillRect(monster.getScreenX() + offsetX, monster.getScreenY() - 15, (int)hpBarValue, 10);
    				
    				monster.hpBarCounter++;
    				
    				if(monster.hpBarCounter > 600) {
    					monster.hpBarCounter = 0;
    					monster.hpBarOn = false;
    				}
    			}
    			else if(monster.boss == true) {
    				
    				double oneScale = (double) gp.tileSize*8/monster.maxLife;
    				double hpBarValue = oneScale*monster.life;

    				int x = gp.screenWidth/2 - gp.tileSize*4;
    				int y = gp.tileSize*10;

    				g2.setColor(new Color(35,35,35));
    				g2.fillRect(x-1, y-1, gp.tileSize*8 + 2, 22);

    				g2.setColor(new Color(255, 0, 30));
    				g2.fillRect(x, y, (int)hpBarValue, 20);

    				g2.setFont(g2.getFont().deriveFont(Font.BOLD, 24f));
    				g2.setColor(Color.white);
    				g2.drawString(monster.name, x + 4, y - 10);
    				
    			}
    		}
    	}
    	
    }
    
    public void  drawTitleScreen() {
		
		g2.setColor(new Color(0, 0, 0));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

		g2.setFont(g2.getFont().deriveFont(Font.BOLD,96F));
		String text = "ManBot Adventure";
		int x = getXforCenteredText(text);
		int y = gp.tileSize*3;
		
		// Sombras
		g2.setColor(Color.gray);
		g2.drawString(text, x+5, y+5);
		
		// Título principal
		g2.setColor(Color.white);
		g2.drawString(text, x, y);
		
        int imageWidth = gp.tileSize * 30;
        int imageHeight = gp.tileSize * 10;
        
        int imageX = gp.screenWidth / 2 - imageWidth / 2;
        int imageY = y + gp.tileSize / 100;
        
        if (menuImage != null) {
            g2.drawImage(menuImage, imageX, imageY, imageWidth, imageHeight - 10, null);
        } else {
            g2.drawImage(gp.player.down1, imageX, imageY, imageWidth, imageHeight, null);
        }
		
        
		g2.setFont(g2.getFont().deriveFont(Font.BOLD,48F));
        g2.setColor(Color.white);
        
        int menuY = gp.tileSize * 3 + gp.tileSize * 4;
        
        // NUEVO PARTIDA
		text = "NUEVA PARTIDA";
		x = getXforCenteredText(text);
		g2.drawString(text, x, menuY);
		if(commandNum == 0) {
			g2.drawString(">", x-gp.tileSize, menuY);
		}
		
		// CARGAR PARTIDA
		text = "CARGAR PARTIDA";
		x = getXforCenteredText(text);
		menuY += gp.tileSize*2; // Mueve 2 tiles hacia abajo
		g2.drawString(text, x, menuY);
		if(commandNum == 1) {
			g2.drawString(">", x-gp.tileSize, menuY);
		}
		
		// SALIR
		text = "SALIR";
		x = getXforCenteredText(text);
		menuY += gp.tileSize*2; // Mueve 2 tiles hacia abajo
		g2.drawString(text, x, menuY);
		if(commandNum == 2) {
			g2.drawString(">", x-gp.tileSize, menuY);
		}
	}

    	public void drawPauseScreen() {

    	    String text = "PAUSA";
    	    int x = getXforCenteredText(text);
    	    int y = gp.screenHeight/2;

    	    g2.drawString(text, x, y);

    	}
    	
    	public void drawDialogueScreen() {
    		
    		int x = gp.tileSize*2;
    		int y = 350;
    		int width = gp.screenWidth - (gp.tileSize*4);
    		int height = gp.tileSize*4;
    		
    		drawSubWindow(x, y, width, height);
    		
    		g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 28F));
    		x += gp.tileSize;
    		y += gp.tileSize;
    		
    		for(String line : currentDialogue.split("\n")){
    			g2.drawString(line, x, y);
    			y +=40;
    		}
    	}
    	public void drawCharacterScreen() {
    		
    		final int frameX = gp.tileSize;
    		final int frameY = gp.tileSize;
    		final int frameWidth = gp.tileSize*8;
    		final int frameHeight = gp.tileSize*9;
    		drawSubWindow(frameX, frameY, frameWidth, frameHeight);
    		
    		// texto de estadisticas
    		g2.setColor(Color.white);
    		g2.setFont(g2.getFont().deriveFont(32F));

    		int textX = frameX + 20;
    		int textY = frameY + gp.tileSize;
    		final int lineHeight = 50;

    		g2.drawString("Nivel", textX, textY);
    		textY += lineHeight;
    		g2.drawString("Vida", textX, textY);
    		textY += lineHeight;
    		g2.drawString("Balas", textX, textY);
    		textY += lineHeight;
    		g2.drawString("Fuerza", textX, textY);
    		textY += lineHeight;
    		g2.drawString("Ataque", textX, textY);
    		textY += lineHeight;
    		g2.drawString("EXP", textX, textY);
    		textY += lineHeight;
    		g2.drawString("Siguente Nivel", textX, textY);
    		textY += lineHeight + 10;
    		g2.drawString("ARMA :", textX, textY);
    		textY += lineHeight;
    		
    		int tailX = (frameX + frameWidth) - 70; 
    		
    		textY = frameY + gp.tileSize;
    		String value;
    		
    		value = String.valueOf(gp.player.level);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX - 20, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX - 35, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.bala + "/" + gp.player.maxBala);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX - 35, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.strength);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX-20, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.attack);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX-20, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.exp);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX-20, textY);
    		textY += lineHeight;
    		
    		value = String.valueOf(gp.player.nextLevelExp);
    		textX = getXAlignToRightText(value,tailX);
    		g2.drawString(value, tailX-20, textY);
    		textY += lineHeight - 20;
    		
    		g2.drawImage(gp.player.currentWeapon.down1, tailX - 130, textY - 10, null);
    		textY += gp.tileSize;
    	}
    	
    	public void drawInventory() {
    		
    		int frameX = gp.tileSize*10;
    		int frameY = gp.tileSize;
    		int frameWidth = gp.tileSize*7;
    		int frameHeight = gp.tileSize*5;
    		drawSubWindow(frameX,frameY, frameWidth, frameHeight);
    		
    		final int slotXstart = frameX + 20;
    		final int slotYstart = frameY + 20;
    		int slotX = slotXstart;
    		int slotY = slotYstart;
    		int slotSize = gp.tileSize+3;
    		
    		for(int i = 0; i < gp.player.inventory.size(); i++) {
    			
    			if(gp.player.inventory.get(i) == gp.player.currentWeapon) {
    				g2.setColor(new Color(240,190,90));
    				g2.fillRoundRect(slotX, slotY, gp.tileSize, gp.tileSize, 10, 10);
    			}
    			
    			g2.drawImage(gp.player.inventory.get(i).down1, slotX, slotY, null);
    			slotX += slotSize;
    			
    			if(i == 4 || i == 9 || i == 14) {
    				slotX = slotXstart;
    				slotY += slotSize;
    			}
    			
    		}
    		
    		int cursorX = slotXstart + (slotSize * slotCol);
    		int cursorY = slotYstart + (slotSize * slotRow);
    		int cursorWidth = gp.tileSize;
    		int cursorHeight = gp.tileSize;
    		
    		g2.setColor(Color.white);
    		g2.setStroke(new BasicStroke(2));
    		g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);
    		
    		int dFrameX = frameX;
    		int dFrameY = frameY + frameHeight;
    		int dFrameWidth = frameWidth;
    		int dFrameHeight = gp.tileSize * 3;
    		drawSubWindow(dFrameX, dFrameY, dFrameWidth, dFrameHeight);

    		int textX = dFrameX + 20;
    		int textY = dFrameY + gp.tileSize;
    		g2.setFont(g2.getFont().deriveFont(16F));
    		
    		int itemIndex = getItemIndexOnSlot();
    		
    		if(itemIndex < gp.player.inventory.size()) {
    			
    			for(String line: gp.player.inventory.get(itemIndex).description.split("\n")) {
    				
    				g2.drawString(line, textX, textY);
    				textY += 32;
    				
    			}
    			
    		}
    		
    	}
    	public int getItemIndexOnSlot() {
    		int itemIndex = slotCol + (slotRow*5);
    		return itemIndex;
    	}
    	
    	public void drawSubWindow(int x, int y, int width, int height) {
    		
    		Color c = new Color(0, 0, 0, 200);
    		g2.setColor(c);
    		g2.fillRoundRect(x, y, width, height, 35, 35);
    		
    		c = new Color(255, 255, 255);
    		g2.setColor(c);
    		g2.setStroke(new BasicStroke(5));
    		g2.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
    	}
    	public void drawGameOverScreen() {
    		
    		g2.setColor(new Color(0, 0, 0, 150));
    		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

    		int x;
    		int y;
    		String text;

    		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 110f));

    		//has muerto
    		text = "Has Muerto";
    		g2.setColor(Color.black);
    		x = getXforCenteredText(text);
    		y = gp.tileSize*4;
    		g2.drawString(text, x, y);

    		g2.setColor(Color.white);
    		g2.drawString(text, x-4, y-4);

    		//reintentar
    		g2.setFont(g2.getFont().deriveFont(50f));
    		text = "Reintentar";
    		x = getXforCenteredText(text);
    		y += gp.tileSize*4;
    		g2.drawString(text, x, y);
    		
    		if(gameOverCommandNum == 0) {
        	    g2.drawString(">", x-gp.tileSize, y);
        	}
    		
    		//Salir
    		text = "Salir";
    		x = getXforCenteredText(text);
    		y += 55;
    		g2.drawString(text, x, y);
    		
    		if(gameOverCommandNum == 1) {
        	    g2.drawString(">", x-gp.tileSize, y);
        	}
    		
    	}
    	
    	public void drawGameVictoryScreen() {
    	    
    	    g2.setColor(new Color(0, 0, 0, 150));
    	    g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
    	    
    	    int x, y;
    	    String text;
    	    
    	    // MENSAJE PRINCIPAL DE VICTORIA
    	    g2.setFont(arial_80B);
    	    g2.setColor(Color.YELLOW);
    	    
    	    text = "¡VICTORIA!";
    	    x = getXforCenteredText(text);
    	    y = gp.tileSize * 3;
    	    g2.drawString(text, x, y);
    	    
    	    // Mensaje de felicitación
    	    g2.setFont(arial_40);
    	    g2.setColor(Color.WHITE);
    	    text = "Has encontrado el Pergamino Legendario.";
    	    x = getXforCenteredText(text);
    	    y += gp.tileSize * 2;
    	    g2.drawString(text, x, y);
    	    
    	    // Tiempo de Juego
    	    g2.setFont(arial_40);
    	    g2.setColor(Color.CYAN);
    	    
    	    text = "Tiempo de Juego: " + dFormat.format(playTime);
    	    x = getXforCenteredText(text);
    	    y += gp.tileSize * 2;
    	    g2.drawString(text, x, y);
    	    
    	    // Volver al Menú
    	    g2.setFont(arial_40);
    	    g2.setColor(Color.WHITE);
    	    text = "Presiona ENTER para volver al Menú";
    	    x = getXforCenteredText(text);
    	    y += gp.tileSize * 2;
    	    g2.drawString(text, x, y);
    	    
    	    // Lógica para volver al menú
    	    if (gp.keyH.enterPressed == true) {
    	        gp.gameState = gp.titleState; // Regresar a la pantalla de título
    	        gp.keyH.enterPressed = false; // Reiniciar para evitar bucles
    	    }
    	}
    	
    	public void drawOptionsScreen() {
    		
    		g2.setColor(Color.white);
    		g2.setFont(g2.getFont().deriveFont(30F));
    		
    		int frameX = gp.tileSize*5;
    		int frameY = gp.tileSize;
    		int frameWidth = gp.tileSize*10;
    		int frameHeight = gp.tileSize*10;
    		drawSubWindow(frameX, frameY, frameWidth, frameHeight);
    		
    		switch(subState) {
    		case 0: 
    			options_top(frameX, frameY);
    			break;
    		case 1: 
    			options_fullScreenNotification(frameX, frameY);
    			break;
    		case 2: 
    			options_control(frameX, frameY);
    			break;
    		case 3: 
    			options_endGameConfirmation(frameX, frameY);
    			break;
    		}
    		
    		gp.keyH.enterPressed = false;
    	}
    	public void options_top(int frameX, int frameY) {
    		
    		int textX;
    		int textY;
    		
    		// TITLE
    		String text = "OPCIONES";
    		textX = getXforCenteredText(text);
    		textY = frameY + gp.tileSize;
    		g2.drawString(text, textX, textY);

    		// Pantalla Completa on/off
    		textX = frameX + gp.tileSize;
    		textY += gp.tileSize*2;
    		g2.drawString("Pantalla Completa", textX, textY);
    		if(commandNum == 0) {
    			g2.drawString(">", textX-25, textY);
    			if(gp.keyH.enterPressed == true) {
    				if(gp.fullScreenOn == false) {
    					gp.fullScreenOn = true;
    				}
    				else if(gp.fullScreenOn == true) {
    					gp.fullScreenOn = false;
    				}
    				gp.keyH.enterPressed = false;
    				subState = 1;
    			}
    			
    		}

    		// MUSICA
    		textY += gp.tileSize;
    		g2.drawString("Musica", textX, textY);
    		if(commandNum == 1) {
    			g2.drawString(">", textX-25, textY);
    		}

    		// Efectos de sonido
    		textY += gp.tileSize;
    		g2.drawString("Efectos de Sonido", textX, textY);
    		if(commandNum == 2) {
    			g2.drawString(">", textX-25, textY);
    		}
    		
    		// CONTROLES
    		textY += gp.tileSize;
    		g2.drawString("Controles", textX, textY);
    		if(commandNum == 3) {
    			g2.drawString(">", textX-25, textY);
    			if(gp.keyH.enterPressed == true) {
    				subState = 2;
    				commandNum = 0;
    			}
    		}
    		
    		// Salir del juego
    		textY += gp.tileSize;
    		g2.drawString("Salir del juego", textX, textY);
    		if(commandNum == 4) {
    			g2.drawString(">", textX-25, textY);
    			if(gp.keyH.enterPressed == true) {
    				subState = 3;
    				commandNum = 0;
    			}
    		}
    		
    		// ATRAS
    		textY += gp.tileSize*2;
    		g2.drawString("Volver Atras", textX, textY);
    		if(commandNum == 5) {
    			g2.drawString(">", textX-25, textY);
    			if(gp.keyH.enterPressed == true) {
    				gp.gameState = gp.playState;
    				commandNum = 0;
    			}
    		}
    		
    		// cuadrado pantalla completa
    		textX = frameX + gp.tileSize*7;
    		textY = frameY + gp.tileSize*2 + 24;
    		g2.setStroke(new BasicStroke(3));
    		g2.drawRect(textX, textY, 24, 24);
    		if(gp.fullScreenOn == true) {
    			g2.fillRect(textX, textY, 24, 24);
    		}
    		
    		// cuadrado musica
    		int volumeBarX = frameX + gp.tileSize*7;
    		int volumeBarY = frameY + gp.tileSize*3 + 24;
    		int barWidth = 120;
    		int barHeight = 24;
    		g2.drawRect(volumeBarX, volumeBarY, barWidth, barHeight);
    		g2.fillRect(volumeBarX, volumeBarY, gp.musicVolumeScale * (barWidth/6), barHeight); // Dibujar barra de volumen de música
    		
    		// cuadrado Efectos de sonido
    		volumeBarY = frameY + gp.tileSize*4 + 24;
    		g2.drawRect(volumeBarX, volumeBarY, barWidth, barHeight);
    		g2.fillRect(volumeBarX, volumeBarY, gp.seVolumeScale * (barWidth/6), barHeight); // Dibujar barra de volumen de SE
    		
    		gp.config.saveConfig();
    		
    	}
    	public void options_fullScreenNotification(int frameX, int frameY) {
    		
    		int textX = frameX + gp.tileSize;
    		int textY = frameY + gp.tileSize*3;
    		
    		currentDialogue = "Los cambias se realizaran \ndespues de reiniciar \nel Juego";
    		
    		for (String line: currentDialogue.split("\n")) {
    		    g2.drawString(line, textX, textY);
    		    textY+= 40;
    		}
    		
    		// Atras (dentro de pantalla completa)
    		textY = frameY + gp.tileSize*9;
    		g2.drawString("Volver Atras", textX, textY);

    		if (commandNum == 0) {
    		    g2.drawString(">", textX-25, textY);
    		    if (gp.keyH.enterPressed == true) {
    		        subState = 0;
    		    }
    		}
    	}
    	public void options_control (int frameX, int frameY) {

    	    int textX;
    	    int textY;

    	    // TITLE
    	    String text = "CONTROLES";
    	    textX = getXforCenteredText(text);
    	    textY = frameY + gp.tileSize;
    	    g2.drawString(text, textX, textY);


    	    textX = frameX + gp.tileSize;
    	    textY += gp.tileSize;
    	    g2.drawString("Moverse", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Confirmar/Atacar", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Disparar", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Inventario", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Mapa", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Pausa", textX, textY); textY+=gp.tileSize;
    	    g2.drawString("Opciones", textX, textY); textY+=gp.tileSize;
    	    
    	    textX = frameX + gp.tileSize*6;
    	    textY = frameY + gp.tileSize*2;
    	    g2.drawString("WASD", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("ENTER", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("F", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("E", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("M", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("P", textX+10, textY); textY += gp.tileSize;
    	    g2.drawString("ESC", textX+10, textY); textY += gp.tileSize;

    	    // Volver Atras (dentro de Opciones)
    	    textX = frameX + gp.tileSize;
    	    textY = frameY + gp.tileSize*9;
    	    g2.drawString("Volver Atras", textX, textY);

    	    if (commandNum == 0) {
    	        g2.drawString(">", textX-25, textY);
    	        if (gp.keyH.enterPressed == true) {
    	            subState = 0;
    	            commandNum = 3;
    	        }
    	    }

    	}
    	public void options_endGameConfirmation(int frameX, int frameY) {
    		
    		int textX = frameX + gp.tileSize-10;
    		int textY = frameY + gp.tileSize*3;
    		
    		currentDialogue = "Salir del juego y Volver al menu";
    		
    		for (String line: currentDialogue.split("\n")) {
    		    g2.drawString(line, textX, textY);
    		    textY+= 40;
    		}
    		// SI
    		String text = "Si";
    		textX = getXforCenteredText(text);
    		textY = gp.tileSize*6;
    		g2.drawString(text, textX, textY);
    		if (commandNum == 0) {
    		    g2.drawString(">", textX-25, textY);
    		    if (gp.keyH.enterPressed == true) {
    		        subState = 0;
    		        gp.gameState = gp.titleState;
    		    }
    		}

    		// NO
    		text = "No";
    		textX = getXforCenteredText(text);
    		textY += gp.tileSize;
    		g2.drawString(text, textX, textY);
    		if (commandNum == 1) {
    		    g2.drawString(">", textX-25, textY);
    		    if (gp.keyH.enterPressed == true) {
    		        subState = 0;
    		        commandNum = 4;
    		    }
    		}
    		
    	}
    	
    	public int getXforCenteredText(String text) {

    	    int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
    	    int x = gp.screenWidth/2 - length/2;
    	    return x;
    	}
    	public int getXAlignToRightText(String text, int tailX) {

    	    int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
    	    int x = tailX - length;
    	    return x;
    	}
}