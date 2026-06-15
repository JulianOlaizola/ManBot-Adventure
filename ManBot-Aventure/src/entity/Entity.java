package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;
import monster.MON_Robot2;
import entity.Projectile; // Importación necesaria para Projectile


public class Entity {
	
	public GamePanel gp;
	public int worldX, worldY;
	public int speed;
	
	public BufferedImage up1, up2, up3, up4, down1, down2, down3, down4, down5, down6, down7, left1, left2, left3, left4, right1, right2, right3, right4;
	public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
	public String direction = "down";
	
	public int spriteCounter = 0;
	public int spriteNum = 1;
	public int spriteCounterAttack = 0;
	public Rectangle solidArea = new Rectangle(32, 32, 48, 16);
	public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
	public int solidAreaDefaultX = 8;
	public int solidAreaDefaultY = 32;
	public boolean collisionOn = false;
	public int actionLockCounter = 0;
	public String dialogue[] = new String[20];
	public int dialogueIndex = 0;
	public boolean temp = false;
	public boolean invincible = false;
	public boolean attacking = false;
	public boolean alive = true;
	public boolean dying = false;
	public boolean hpBarOn = false;
	public boolean onPath = false;
	public boolean spleep = false;
	public boolean drawing = true;
	
	public int invincibleCounter = 0;
	public int dyingCounter = 0;
	public int hpBarCounter = 0;
	public int shotAvailableCounter = 0;
	
	public int getAttackImageW;
    public int getAttackImageH;
	
	public BufferedImage image, image2, image3;
	public String name;
	public boolean collision = false;
	public int type;
	public int type_player = 0;
	public int type_npc = 1;
	public int type_monster = 2;
	public int type_sword1 = 3;
	public int type_sword2= 4;
	public int type_consumable = 5;
	public int type_pickupOnly = 6;
	
	public int maxLife;
	public int life;
	public int maxBala;
	public int bala;
	public int level;
	public int strength;
	public int attack;
	public int exp;
	public int nextLevelExp;
	public Entity currentWeapon;
	public Projectile projectile; 
	public boolean boss;
	
	public int attackValue;
	public String description = "";
	public int useCost;
	
	public Entity(GamePanel gp) {
		this.gp = gp;
		
		getAttackImageW = gp.tileSize; 
        getAttackImageH = gp.tileSize;
	}
	
	public int getScreenX() {
		int screenX = worldX - gp.player.worldX + gp.player.screenX;
		return screenX;
	}
	public int getScreenY() {
		int screenY = worldY - gp.player.worldY + gp.player.screenY;
		return screenY;
	}
	public int getCenterX() {
		return worldX + getAttackImageW / 2;
	}

	public int getCenterY() {
		return worldY + getAttackImageH / 2;
	}
	
	public int getXDistance(Entity target) {
	    int xDistance = Math.abs(getCenterX() - target.getCenterX());
	    return xDistance;
	}

	public int getYDistance(Entity target) {
	    int yDistance = Math.abs(getCenterY() - target.getCenterY());
	    return yDistance;
	}
	
	public void setAction() {
		
	}
	public void damageReaction() {
		
	}
	public void speak() {
		
	}
	public void use(Entity entity) {
		
	}
	public void checkDrop() {
		
	}
	public void dropItem(Entity droppedItem) {
		
		for(int i = 0; i< gp.obj.length; i++) {
			if(gp.obj[gp.currentMap][i] == null) {
				gp.obj[gp.currentMap][i] = droppedItem;
				gp.obj[gp.currentMap][i].worldX = worldX;
				gp.obj[gp.currentMap][i].worldY = worldY;
				break;
				
			}
		}
		
	}

	public int getTileDistance(Entity target) {
	    int tileDistance = (getXDistance(target) + getYDistance(target)) / gp.tileSize;
	    return tileDistance;
	}

	public int getGoalCol(Entity target) {
	    int goalCol = (target.worldX + target.solidArea.x) / gp.tileSize;
	    return goalCol;
	}

	public int getGoalRow(Entity target) {
	    int goalRow = (target.worldY + target.solidArea.y) / gp.tileSize;
	    return goalRow;
	}
	
	public void checkCollision() {
		
		collisionOn = false;
		gp.cChecker.CheckerTile(this);
		gp.cChecker.checkObject(this, false);
		gp.cChecker.checkEntity(this, gp.npc);
		gp.cChecker.checkEntity(this, gp.monster);
		boolean contactPlayer = gp.cChecker.checkPlayer(this);
		
		if(this.type == type_monster && contactPlayer == true) {
			if(gp.player.invincible == false) {
				gp.player.life -= 1;
				gp.player.invincible = true;
			}
		}
		
	}
	public void update() {
		
		if(spleep == false) {
			
			 if (dying == false) {
					
					setAction();
					
					if (attacking == true) {
			            attacking();
			            return;
			        }
					
					checkCollision();
					
					if(collisionOn == false) {
						
						switch(direction) {
						case "up":
							worldY -= speed;
							break;
						case "down":
							worldY += speed;
							break;
						case "left":
							worldX -= speed;
							break;
						case "right":
							worldX += speed;
							break;
						}
					}

					if (attacking == false) {
				spriteCounter++;
					if(spriteCounter > 11) {
						if(spriteNum == 1) {
							spriteNum = 2;
			}
						else if(spriteNum == 2) {
							spriteNum = 3;
			}
						else if(spriteNum == 3) {
							spriteNum = 4;
			}
						else if(spriteNum == 4) {
			 				spriteNum = 1;
			 				}
						spriteCounter = 0;
						}
					}
				}
					
					if(invincible == true) {
						invincibleCounter++;
						if(invincibleCounter > 40) {
							invincible = false;
							invincibleCounter = 0;
						}
					}
			
		}
		
	}
	
	public void checkStopChasingOrNot(Entity target, int distance, int rate) {
	    if (getTileDistance(target) > distance) {
	        int i = new Random().nextInt(rate);
	        if (i == 0) {
	            onPath = false;
	        }
	    }
	}

	public void checkStartChasingOrNot(Entity target, int distance, int rate) {
	    if (getTileDistance(target) < distance) {
	        int i = new Random().nextInt(rate);
	        if (i == 0) {
	            onPath = true;
	        }
	    }
	}

	public void getRandomDirection() {
	    actionLockCounter++;
	    
	    if(actionLockCounter == 120) {
	        
	        Random random = new Random();
	        int i = random.nextInt(100) + 1;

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
	
	public boolean inCamera() {
		boolean inCamera = false;
		
		if(worldX + gp.tileSize*7 > gp.player.worldX - gp.player.screenX &&
				worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
				worldY + gp.tileSize*7 > gp.player.worldY - gp.player.screenY &&
				worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
			inCamera = true;
			}
			return inCamera;
		}

	public void draw(Graphics2D g2) {
		
		BufferedImage image = null;
		
		if(inCamera() == true) {
			
			int tempScreenX = getScreenX();
            int tempScreenY = getScreenY();
            
            
            if (attacking == true) {
                
                int currentEntitySize = gp.tileSize;
                if (this.type == type_monster && this.name != null && this.name.equals("MANBOTRON")) { 
                    currentEntitySize = gp.tileSize * 5;
                }
                if (this.type == type_monster && this.name != null && this.name.equals("Robot2")) { 
                    currentEntitySize = gp.tileSize + 45; // El tamaño base del cuerpo del Robot 2
                }
                

                switch (direction) {
                    case "up":
                        tempScreenY = getScreenY() - (getAttackImageH - currentEntitySize); // El offset es la diferencia total
                        switch (spriteNum) {
                            case 1: image = attackUp1; break;
                            case 2: image = attackUp2; break;
                            default: image = attackUp1; break;
                        }
                        break;
                    case "down":
                        switch (spriteNum) {
                            case 1: image = attackDown1; break;
                            case 2: image = attackDown2; break;
                            default: image = attackDown1; break;
                        }
                        break;
                    case "left":
                        tempScreenX = getScreenX() - (getAttackImageW - currentEntitySize);
                        switch (spriteNum) {
                            case 1: image = attackLeft1; break;
                            case 2: image = attackLeft2; break;
                            default: image = attackLeft1; break;
                        }
                        break;
                    case "right":
                        tempScreenX = getScreenX() + (getAttackImageW - currentEntitySize);
                        switch (spriteNum) {
                            case 1: image = attackRight1; break;
                            case 2: image = attackRight2; break;
                            default: image = attackRight1; break;
                        }
                        break;
                }
            }
            if (attacking == false) {
			    switch(direction) {
			    case "up":
				    if(spriteNum == 1) { image = up1; }
				    else if(spriteNum == 2) { image = up2; }
				    else if(spriteNum == 3) { image = up3; }
				    else if(spriteNum == 4) { image = up4; }
                    else { image = up1; }
				    break;
			    case "down":
			        if(spriteNum == 1) { image = down1; }
			        else if(spriteNum == 2) { image = down2; }
			        else if(spriteNum == 3) { image = down3; }
			        else if(spriteNum == 4) { image = down4; }
                    else { image = down1; }
				    break;
			    case "left":
				    if(spriteNum == 1) { image = left1; }
				    else if(spriteNum == 2) { image = left2; }
				    else if(spriteNum == 3) { image = left3; }
				    else if(spriteNum == 4) { image = left4; }
                    else { image = left1; }
				    break;
			    case "right":
				    if(spriteNum == 1) { image = right1; }
				    else if(spriteNum == 2) { image = right2; }
				    else if(spriteNum == 3) { image = right3; }
				    else if(spriteNum == 4) { image = right4; }
                    else { image = right1; }
				    break;
			    }
            }
			
			
			
			if(invincible == true) {
				
				hpBarOn = true;
				hpBarCounter = 0;
				
				if(invincibleCounter % 10 < 5) {

					changeAlpha(g2, 0.6f);
				} else {

					changeAlpha(g2, 1);
				}
			}
			if(dying == true) {
				dyingAnimation(g2);
			}
			
            if (image != null) {
			    g2.drawImage(image, tempScreenX, tempScreenY, getAttackImageW, getAttackImageH, null);
            }
          /*  
            //dibujar colision
            if (type == type_monster) { 
                g2.setColor(new Color(0, 0, 255, 150)); 
                
                int solidAreaScreenX = getScreenX() + solidAreaDefaultX; 
                
                int solidAreaScreenY = getScreenY() + solidAreaDefaultY;

                g2.fillRect(solidAreaScreenX, solidAreaScreenY, solidArea.width, solidArea.height);
            }
			
           */
			changeAlpha(g2, 1f);
			
			
		}
		
	}
	public void moveTowardPlayer(int interval) {
		
		actionLockCounter ++;

		if (actionLockCounter > interval) {
		    if (getXDistance(gp.player) > getYDistance(gp.player)) {
		        if (gp.player.getCenterX() < getCenterX()) {
		            direction = "left";
		        } else {
		            direction = "right";
		        }
		    } else if (getXDistance(gp.player) < getYDistance(gp.player)) {
		        if (gp.player.getCenterY() < getCenterY()) {
		            direction = "up";
		        } else {
		            direction = "down";
		        }
		    }
		    actionLockCounter = 0;
		}
	}

	public void attacking() {
	
	spriteCounter++;
	
	if(spriteCounter <=5) {
		spriteNum = 1;
	}
	if(spriteCounter > 5 && spriteCounter <= 25) {
		spriteNum = 2;
		
		int currentWorldX = worldX;
		int currentWorldY = worldY;
		int solidAreaWidth = solidArea.width;
		int solidAreaHeight = solidArea.height;
		
		int attackWorldX = worldX;
		int attackWorldY = worldY;

		switch(direction) {
		case "up":	
			attackWorldY -= solidArea.height;
			break;
		case "down":	
			attackWorldY += solidArea.height;
			break;
		case "left":	
			attackWorldX -= solidArea.width;
			break;
		case "right":	
			attackWorldX += solidArea.width;
			break;
		}
		
		solidArea.width = attackArea.width;
		solidArea.height = attackArea.height;

		worldX = attackWorldX;
		worldY = attackWorldY;

		if(type == type_monster) {
			if(gp.cChecker.checkPlayer(this) == true) {
				if(gp.player.invincible == false) {
				    
				    int damage = attack;
				    if(damage <= 0) {
				        damage = 1;
				    }
				    
				    gp.player.life -= damage;
				    gp.player.invincible = true;
				}
			}
		}
		else {
			int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
			gp.player.damageMonster(monsterIndex, attack);
		}

		worldX = currentWorldX;
		worldY = currentWorldY;
		solidArea.width = solidAreaWidth;
		solidArea.height = solidAreaHeight;
		
		
	}

    if(spriteCounter > 25 && spriteCounter <= 30) {
        spriteNum = 2;	
    }
    
	if(spriteCounter > 30) {
        
        spriteNum = 1;
		spriteCounter = 0;	
		attacking = false;
	}
}
	
	public void checkAttackOrNot(int rate, int straight, int horizontal) {
		
		boolean targetInRange = false;
		int xDis = getXDistance (gp.player);
		int yDis = getYDistance (gp.player);

		switch(direction) {
		case "up":
		    if (gp.player.getCenterY() < getCenterY() && yDis < straight && xDis < horizontal) {
		        targetInRange = true;
		    }
		    break;
		case "down":
		    if (gp.player.getCenterY() > getCenterY() && yDis < straight && xDis < horizontal) {
		        targetInRange = true;
		    }
		    break;
		case "left":
		    if (gp.player.getCenterX() < getCenterX() && xDis < straight && yDis < horizontal) {
		        targetInRange = true;
		    }
		    break;
		case "right":
		    if (gp.player.getCenterX() > getCenterX() && xDis < straight && yDis < horizontal) {
		        targetInRange = true;
		    }
		    break;
		}
		
		if(targetInRange == true) {
		    int i = new Random().nextInt(rate);
		    if(i == 0) {
		        attacking = true;
		        spriteNum = 1;
		        spriteCounter = 0;
		        shotAvailableCounter = 0;
		    }
		}
		
	}
	public void dyingAnimation(Graphics2D g2) {
		
		dyingCounter++;
		
		if(dyingCounter <= 5) {
			changeAlpha(g2,0f);

		}
		if(dyingCounter > 5 && dyingCounter <= 10) {
			changeAlpha(g2,1f);

		}
		if(dyingCounter > 10 && dyingCounter <= 15) {
			changeAlpha(g2,0f);

		}
		if(dyingCounter > 20 && dyingCounter <= 25) {
			changeAlpha(g2,1f);

		}
		if(dyingCounter > 30 && dyingCounter <= 35) {
			changeAlpha(g2,0f);

		}
		if(dyingCounter > 35 && dyingCounter <= 40) {
			changeAlpha(g2,1f);

		}
		if(dyingCounter > 40) {
			dying = false;

		}
		
	}
	
	public void changeAlpha(Graphics2D g2, float alphaValue) {
		
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
		
	}
	
	
	public BufferedImage setup(String imagePath, int width, int height) {

	    UtilityTool uTool = new UtilityTool();
	    BufferedImage image = null;
	    
	    String cacheKey = imagePath + "_" + width + "x" + height;

	    if (gp.imageCache.containsKey(cacheKey)) {
	        return gp.imageCache.get(cacheKey);
	    }
	    

	    try {
	        image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
	        image = uTool.scaledImage(image, width, height);

	        gp.imageCache.put(cacheKey, image);

	    }catch(IOException e) {
	        e.printStackTrace();
	    }

	    return image;
	}
	public void searchPath(int goalCol, int goalRow) {

		int startCol = (worldX + solidArea.x)/gp.tileSize;
		int startRow = (worldY + solidArea.y)/gp.tileSize;

		gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow, this);

		if (gp.pFinder.search() == true) {

			int nextX = gp.pFinder.pathList.get(0).col * gp.tileSize;
			int nextY = gp.pFinder.pathList.get(0).row * gp.tileSize;
			
			int enCenterX = worldX + solidArea.x + solidArea.width/2;
			int enCenterY = worldY + solidArea.y + solidArea.height/2;
            
            int nextTileCenterX = nextX + gp.tileSize/2;
            int nextTileCenterY = nextY + gp.tileSize/2;

            if (Math.abs(enCenterX - nextTileCenterX) >= Math.abs(enCenterY - nextTileCenterY)) {
                
                if (enCenterX < nextTileCenterX) {
                    direction = "right";
                } else {
                    direction = "left";
                }
            }
            else {
                if (enCenterY > nextTileCenterY) {
                    direction = "up";
                } else {
                    direction = "down";
                }
            }
		}
	}
}