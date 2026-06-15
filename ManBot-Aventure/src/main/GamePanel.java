package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.swing.JPanel;

import ai.PathFinder;
import entity.Entity;
import entity.Player;
import tile.Map;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {
	
	final int originalTileSize = 16;
	final int scale = 3;
	
	public final int tileSize = originalTileSize * scale;
	public final int maxScreenCol = 20;
	public final int maxScreenRow = 12;
	public final int screenWidth = tileSize * maxScreenCol;
	public final int screenHeight = tileSize * maxScreenRow;
	
	
	// determina el limita del mapa
	public final int maxWorldCol = 250;  // X
	public final int maxWorldRow = 260;	// Y
	public final int maxMap = 10;
	public int currentMap = 0; //mapa actual
	public final int worldWidth = tileSize * maxWorldCol;
	public final int worldHeight = tileSize * maxWorldRow;
	
	//pantalla completa
	int screenWidth2 = screenWidth;
	int screenHeight2 = screenHeight;
	BufferedImage tempScreen;
	Graphics2D g2;
	public boolean fullScreenOn = false;
	
	int FPS = 60;
	
	public TileManager tileM = new TileManager(this);
	public KeyHandler keyH = new KeyHandler(this);
	public Sound music = new Sound();
	public Sound se = new Sound();
	public int musicVolumeScale = 3;
	public int seVolumeScale = 3;
	Thread gameThread;
	public PathFinder pFinder = new PathFinder(this);
	
	public java.util.HashMap<String, BufferedImage> imageCache = new java.util.HashMap<>();
	public CollisionChecker cChecker = new CollisionChecker(this);
	public AssetSetter aSetter = new AssetSetter(this);
	public Player player = new Player(this,keyH);
	public entity.Entity obj[][] = new entity.Entity[maxMap][100]; // cantidad de objetos al mismo tiempo
	public Entity npc[][] = new Entity[maxMap][10];
	public Entity monster[][] = new Entity[maxMap][200];
	public UI ui = new UI(this);
	public EventHandler eHandler = new EventHandler(this);
	public Config config = new Config(this);
	public Map map = new Map(this);
	public CutsceneManager csManager = new CutsceneManager(this);
	public ArrayList<Entity> entityList = new ArrayList<>();
	public ArrayList<Entity> projectileList = new ArrayList<>();
	
	
	// El estado del juego (jugando - pausado)
	public int gameState;
	public final int titleState = 0;
	public final int playState = 1;
	public final int pauseState = 2;
	public final int dialogueState = 3;
	public final int characterState = 4;
	public final int optionsState = 5;
	public final int gameOverState = 6;
	public final int mapState = 7;
	public final int cutsceneState = 8;
	
	public boolean bossBattleOn = false;

	
	public GamePanel() {
		
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}
	
	public void paintComponent(Graphics g) {
	    super.paintComponent(g);

	    Graphics2D g2 = (Graphics2D)g;
	    
	    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
	    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
	    
	    g2.dispose();
	}
	public void setupGame() {
		
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
		
		gameState = titleState;
		
		config.loadConfig();
		
		tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
		g2 = (Graphics2D)tempScreen.getGraphics();
		
	// PANTALLA COMPLETA
		
		if(fullScreenOn == true) {
			setFullScreen();
		}
		
	}
	public void retry() {
		
		removeTempEntity();
		bossBattleOn = false;
		player.setDefaultPositions();
		player.restoreLifeAndBala();
		aSetter.setNPC();
		aSetter.setMonster();
		
		currentMap = 0;
		
		gameState = playState;
		
	}
	public void restart() {
		
		player.setDefaultValues();
		player.setDefaultPositions();
		player.restoreLifeAndBala();
		player.setItems();
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
		
		currentMap = 0;
		
	}
	public void setFullScreen() {
		
		GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
		GraphicsDevice gd = ge.getDefaultScreenDevice();
		gd.setFullScreenWindow(Main.window);
		
		screenWidth2 = 	Main.window.getWidth();
		screenHeight2 = Main.window.getHeight();
	}
	
	public void startGameThread() {
		
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
	    double drawInterval = 1000000000/FPS;
	    double delta = 0;
	    long lastTime = System.nanoTime();
	    long currentTime;
	    long timer = 0;
	    int drawCount = 0;

	    while (gameThread != null) {

	        currentTime = System.nanoTime();

	        delta += (currentTime - lastTime) / drawInterval;
	        timer += (currentTime - lastTime);
	        lastTime = currentTime;

	        if (delta >= 1) {
	            update();
	            drawToTempScreen();
	            drawToScreen();
	            delta--;
	            drawCount++;
	        }

	        if (timer >= 1000000000) {
	   System.out.println("FPS:" + drawCount);
	            drawCount = 0;
	            timer = 0;
	        }

	    }
	}
	public void update(){
		
		if(gameState == playState) {
			//player
			player.update();
			//npc
			for(int i = 0; i < npc[1].length; i++) {
				if(npc[currentMap][i] != null) {
					npc[currentMap][i].update();
				}
			}
			for(int i = 0; i < monster[1].length; i++) {
				if(monster[currentMap][i] != null) {
					
					if(monster[currentMap][i].alive == true) { 
						monster[currentMap][i].update();
					}
					
					if(monster[currentMap][i].alive == false && monster[currentMap][i].dying == false) {
						monster[currentMap][i].checkDrop();
						monster[currentMap][i] = null;
					}
				}
			}
			for(int i = 0; i < projectileList.size(); i++) {
				if(projectileList.get(i) != null) {
					
					if(projectileList.get(i).alive == true) { 
						projectileList.get(i).update();
					}
					
					if(projectileList.get(i).alive == false) {
						projectileList.remove(i);
					}
				}
			}
			
		}
		if(gameState == pauseState) {
			
		}
		
	}
	public void drawToTempScreen() {
		
		//menu
				if(gameState == titleState) {
					ui.draw(g2);
				}
				else if(gameState == mapState) {
					map.drawFullMapScreen(g2);
				}
				
				else {
					
					// tile
					tileM.draw(g2);

					entityList.clear(); 
					
					entityList.add(player);
					
					csManager.draw(g2);

					for(int i = 0; i < npc[1].length; i++) {
					    if(npc[currentMap][i] != null) {
					        entityList.add(npc[currentMap][i]);
					    }
					}

					for(int i = 0; i < obj[1].length; i++) {
					    if(obj[currentMap][i] != null) {
					        entityList.add(obj[currentMap][i]);
					    }
					}
					
					for(int i = 0; i < monster[1].length; i++) {
					    if(monster[currentMap][i] != null) {
					        entityList.add(monster[currentMap][i]);
					    }
					}
					
					for(int i = 0; i < projectileList.size(); i++) {
					    if(projectileList.get(i) != null) {
					        entityList.add(projectileList.get(i));
					    }
					}
					

					Collections.sort(entityList, new Comparator<Entity>() {
					    @Override
					    public int compare(Entity e1, Entity e2) {
					        return Integer.compare(e1.worldY, e2.worldY);
					    }
					});
					
					for(int i = 0; i < entityList.size(); i++) {
					    entityList.get(i).draw(g2);
					}
					
					
					
					// UI
					ui.draw(g2);
				}
		
	}
	public void removeTempEntity() {
		
		for (int mapNum = 0; mapNum < maxMap; mapNum++) {
		    for (int i = 0; i < obj[1].length; i++) {
		        if (obj[mapNum][i] != null && obj[mapNum][i].temp == true) {
		            obj[mapNum][i] = null;
		        }
		    }
		}
		
	}
	
	
	public void playMusic(int i) {
	    music.setFile(i);
	    music.checkVolume(musicVolumeScale);
	    music.loop();
	}
	public void stopMusic() {
		if (music != null) { 
	        music.stop(); 
	    }
	}
	public void playSE(int i) {
	    se.setFile(i);
	    se.checkVolume(seVolumeScale);
	    se.play();
	}
	
	public void drawToScreen() {
					
	Graphics g = getGraphics();
	g.drawImage(tempScreen, 0, 0, screenWidth2, screenHeight2, null);
	g.dispose();
					
	}

}
