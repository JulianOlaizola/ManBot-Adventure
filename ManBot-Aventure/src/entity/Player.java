package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;
import main.UtilityTool;
import object.OBJ_Bala;
import object.OBJ_Espada1;
import object.OBJ_Key;

public class Player extends Entity{

		GamePanel gp;
		KeyHandler keyH;
		
		public final int screenX;
		public final int screenY;
		int hasKey = 0;
		int hasKeyBlue = 0;
		public ArrayList<Entity> inventory = new ArrayList<>();
		public final int maxinvetorySize = 20;
		
		public Player(GamePanel gp, KeyHandler keyH) {
			
			super(gp);
			
			this.gp = gp;
			this.keyH = keyH;
			
			screenX = gp.screenWidth/2 - (gp.tileSize/2);
			screenY = gp.screenHeight/2- (gp.tileSize/2);
			
			// colision del personaje principal
			solidArea = new Rectangle();
			solidArea.x = 8;
			solidArea.y = 16;
			solidAreaDefaultX = solidArea.x;
			solidAreaDefaultY = solidArea.y;
			solidArea.width = 32;
			solidArea.height = 32;
			
			attackArea.width = 36;
			attackArea.height = 36;
			
			setDefaultValues();
			getPlayerImage(); 
			getPlayerAttackImage();
			setItems();
		}
		public int getAttack() {
			
			return strength + currentWeapon.attackValue;
		}
		
		public void setDefaultValues() {
			
			// DONDE APARECE EN PERSANAJE
			worldX = gp.tileSize * 35;   //35   //210  //70    //150
			worldY = gp.tileSize * 97; 	 //97    //90 // 150  //180
			speed = 4;
			direction = "down";
			
			// VIDA DEL PERSONAJE
			level = 1;
			maxLife = 6;
			life = maxLife;
			maxBala = 4;
			bala = maxBala;
			strength = 0;
			exp = 0;
			nextLevelExp = 10;
			currentWeapon = new OBJ_Espada1(gp);
			projectile = new OBJ_Bala(gp);
			attack = getAttack();
		}
		public void setDefaultPositions() {
		    worldX = gp.tileSize * 35;
		    worldY = gp.tileSize * 97;
		    direction = "down";
		}
		public void restoreLifeAndBala() {
		    life = maxLife;
		    bala = maxBala;
		    invincible = false;
		}
		
		public void setItems() {
			
			inventory.clear();
			inventory.add(currentWeapon);
			
		}
		public void getPlayerImage() {
			
			up1 = setup("/player/GUNbotArriba1", gp.tileSize, gp.tileSize);
			up2 = setup("/player/GUNbotArriba2", gp.tileSize, gp.tileSize);
			up3 = setup("/player/GUNbotArriba1", gp.tileSize, gp.tileSize);
			up4 = setup("/player/GUNbotArriba3", gp.tileSize, gp.tileSize);
			down1 = setup("/player/GUNbotAbajo1", gp.tileSize, gp.tileSize);
			down2 = setup("/player/GUNbotAbajo2", gp.tileSize, gp.tileSize);
			down3 = setup("/player/GUNbotAbajo1", gp.tileSize, gp.tileSize);
			down4 = setup("/player/GUNbotAbajo3", gp.tileSize, gp.tileSize);
			left1 = setup("/player/GUNbotIzquierda1", gp.tileSize, gp.tileSize);
			left2 = setup("/player/GUNbotIzquierda2", gp.tileSize, gp.tileSize);
			left3 = setup("/player/GUNbotIzquierda1", gp.tileSize, gp.tileSize);
			left4 = setup("/player/GUNbotIzquierda3", gp.tileSize, gp.tileSize);
			right1 = setup("/player/GUNbotDerecha1", gp.tileSize, gp.tileSize);
			right2 = setup("/player/GUNbotDerecha2", gp.tileSize, gp.tileSize);
			right3 = setup("/player/GUNbotDerecha1", gp.tileSize, gp.tileSize);
			right4 = setup("/player/GUNbotDerecha3", gp.tileSize, gp.tileSize);
		}
		public void getPlayerAttackImage() {
			
			if(currentWeapon.type == type_sword1) {
			
			attackUp1 = setup("/player/AtaqueArriba1", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
			attackUp2 = setup("/player/AtaqueArriba2", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
			attackDown1 = setup("/player/AtaqueAbajo1", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
			attackDown2 = setup("/player/AtaqueAbajo2", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
			attackLeft1 = setup("/player/AtaqueIzquierda1", gp.tileSize*2, gp.tileSize);
			attackLeft2 = setup("/player/AtaqueIzquierda2", gp.tileSize*2, gp.tileSize);
			attackRight1 = setup("/player/AtaqueDerecha1", gp.tileSize*2, gp.tileSize);
			attackRight2 = setup("/player/AtaqueDerecha2", gp.tileSize*2, gp.tileSize);
			
			}
			
			if(currentWeapon.type == type_sword2) {
				
				attackUp1 = setup("/player/AtaqueVioletaArriba1", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
				attackUp2 = setup("/player/AtaqueVioletaArriba2", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
				attackDown1 = setup("/player/AtaqueVioletaAbajo1", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
				attackDown2 = setup("/player/AtaqueVioletaAbajo2", gp.tileSize, gp.tileSize*2); // agregar al segundo tileSise *2 para cuando sea de 16x32
				attackLeft1 = setup("/player/AtaqueVioletaIzquierda1", gp.tileSize*2, gp.tileSize);
				attackLeft2 = setup("/player/AtaqueVioletaIzquierda2", gp.tileSize*2, gp.tileSize);
				attackRight1 = setup("/player/AtaqueVioletaDerecha1", gp.tileSize*2, gp.tileSize);
				attackRight2 = setup("/player/AtaqueVioletaDerecha2", gp.tileSize*2, gp.tileSize);
				
				}
			
		}
		
			public void update() {
				
				gp.eHandler.checkEvent();
			
			if(attacking == true) {
				attacking();
			}
			
			// para hacer si el personaje comienze moviendo o quieto
			else if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true || keyH.enterPressed) {
			
				if(keyH.upPressed == true) {
					direction = "up";
				}
				else if(keyH.downPressed == true) {
					direction = "down";
				}
				else if(keyH.leftPressed == true) {
					direction = "left";
				}
				else if(keyH.rightPressed == true) {
					direction = "right";
				}
				
				// checar las colisiones de los bloques
				collisionOn = false;
				gp.cChecker.CheckerTile(this);
				
				//checar las colisiones de los objetos
				int objIndex = gp.cChecker.checkObject(this, true);
				pickUpObject(objIndex);
				
				//checar las colisiones de los npc
				int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
				interectionNPC(npcIndex);
				
				//checar las colisiones de los mounstruos
				int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
				contactMonster(monsterIndex);
				
				// si la collison es falsa, el jugador puede moverse
				if(collisionOn == false && keyH.enterPressed == false) {
					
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
				
				keyH.enterPressed = false;
				
				// Velocidad en cambio de imagen del personaje
				spriteCounter++;
				if(spriteCounter > 11) { // esto de aca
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
			
			else if (gp.gameState == gp.cutsceneState) {
		    }
			
			if(gp.keyH.shotKeyPressed == true && projectile.alive == false && shotAvailableCounter == 30 && projectile.haveResource(this) == true) {
				
				projectile.set(worldX, worldY, direction, true, this);
				
				projectile.subtracResource(this);
				
				gp.projectileList.add(projectile);
				
				gp.playSE(4);
				
				shotAvailableCounter = 0;
				
			}
			
			// tiempo entre daño y daño
			if(invincible == true) {
				invincibleCounter++;
				if(invincibleCounter > 60) {
					invincible = false;
					invincibleCounter = 0;
				}
			}
			//para que no se repita la bala
			if(shotAvailableCounter < 30) {
				shotAvailableCounter++;
			}
			
			//para cuando el player se quede sin vida
			if(life <= 0) {
				gp.gameState = gp.gameOverState;
				gp.ui.commandNum = 0;
				gp.ui.gameOverCommandNum = 0;
			}
			
		}
		
		public void pickUpObject(int i) {
			
			if(i != 999) {
				
				//agarrar objetos
				if(gp.obj[gp.currentMap][i].type == type_pickupOnly) {
					
					String objectName = gp.obj[gp.currentMap][i].name;
					
					switch(objectName) {
				    case "BalaAlmacenar":
				    	
				        if (gp.player.bala < 4) {

				            gp.player.bala += 1;
				            
				            gp.obj[gp.currentMap][i] = null;
				            
				        } else {
				        	
				        }
				        break;
				}
					
				}
				
				//agarrar objetos del inventario
				else {
					String objectName = gp.obj[gp.currentMap][i].name;
					boolean objectUsedOrCollected = false;
					
					if(objectName.equals("llave") || objectName.equals("llaveAzul") || objectName.equals("Gasolina") || objectName.equals("Espada de Obsidiana") || objectName.equals("Tuercas")) { // Asegúrate de incluir todos los objetos que deben ser recogidos
						if(inventory.size() != maxinvetorySize) {
							
							inventory.add(gp.obj[gp.currentMap][i]);
							objectUsedOrCollected = true;
							
						}
					}
					
					switch(objectName) {
					case "llave":
						hasKey ++;
						break;
					case "puerta":
						if(hasKey > 0) {
							objectUsedOrCollected = true;
							hasKey--;
							for(int j = 0; j < inventory.size(); j++) {
								if(inventory.get(j) != null && inventory.get(j).name.equals("llave")) {
									inventory.remove(j);
									break;
								}
							}
						}
						break;
					case "llaveAzul":
						hasKeyBlue ++;
						break;
					case "puertaAzul":
						if(hasKeyBlue > 0) {
							objectUsedOrCollected = true;
							hasKeyBlue--;
							for(int j = 0; j < inventory.size(); j++) {
								if(inventory.get(j) != null && inventory.get(j).name.equals("llaveAzul")) {
									inventory.remove(j);
									break;
								}
							}
						}
						break;
		                
					case "Espada de Obsidiana":
						break;
		            case "Gasolina":
		                break;	
		            case "Tuercas":
		            	break;
					
					}
		
					if (objectUsedOrCollected == true) {
			             gp.obj[gp.currentMap][i] = null;
			        }
				}
				
			}
		}
		
		public void interectionNPC(int i) {
			
			if(gp.keyH.enterPressed == true) {
			
			if(i != 999) {
					gp.gameState = gp.dialogueState;
					gp.npc[gp.currentMap][i].speak();
				
			}
			else {
				gp.playSE(1);
					attacking = true;
				}
		
			}
		}
		public void damageMonster(int i, int attack) {
			
			if(i != 999) {
				
				if(gp.monster[gp.currentMap][i].invincible == false) {
					
					gp.playSE(2);
					int damage = attack;
					if(damage <= 0) {
						damage = 0;
					}
					
					gp.monster[gp.currentMap][i].life -= damage; //para aumentar el daño del personaje
					gp.monster[gp.currentMap][i].invincible = true;
					gp.monster[gp.currentMap][i].damageReaction();
					
					if(gp.monster[gp.currentMap][i].life <= 0) {
						
						gp.monster[gp.currentMap][i].dying = true;
						gp.monster[gp.currentMap][i].alive = false;
						exp += gp.monster[gp.currentMap][i].exp;
						checkLevelUp();
						
					}
					
				}
				
			}
			
			
		}
		public void checkLevelUp() {
			
			if(exp >= nextLevelExp) {
				
				level++;
				nextLevelExp = nextLevelExp*2;
				maxLife += 2;
				strength++;
				attack = getAttack();
				
			}
			
		}
		public void contactMonster(int i) {
			
			if(i != 999) {
				
				if(invincible == false && gp.monster[gp.currentMap][i].dying == false) {
					gp.playSE(2);
					life -= 1;
					invincible = true;
				}
				
			}
		}
		public void selectItem() {
			
			int itemIndex = gp.ui.getItemIndexOnSlot();
			
			if(itemIndex < inventory.size()) {
				
				Entity selectedItem = inventory.get(itemIndex);
				
				if(selectedItem.type == type_sword1 || selectedItem.type == type_sword2) {
					
					currentWeapon = selectedItem;
					attack = getAttack();
					getPlayerAttackImage();
					
				}
				
				if(selectedItem.type == type_consumable) {
					
					selectedItem.use(this);
					inventory.remove(itemIndex);
					
				}
				
			}
			
		}
 		public void draw(Graphics2D g2) {
			
		// Rectangulo inicial 
	//		g2.setColor(Color.white);
	//		g2.fillRect(screenX, screenY, gp.tileSize, gp.tileSize);
			
			BufferedImage image = null;
			int tempScreenX = screenX;
			int tempScreenY = screenY;
			
			switch(direction) {
			case "up":
				if(attacking == false) {
					if(spriteNum == 1) {
						image = up1;
					}
					if(spriteNum == 2) {
						image = up2;
					}
					if(spriteNum == 3) {
						image = up3;
					}
					if(spriteNum == 4) {
						image = up4;
					}
				}
				if(attacking == true) {
					tempScreenY = screenY - gp.tileSize;
					if(spriteNum == 1) {
						image = attackUp1;
					}
					if(spriteNum == 2) {
						image = attackUp2;
					}
				}
				break;
			case "down":
				if(attacking == false) {
					if(spriteNum == 1) {
						image = down1;
					}
					if(spriteNum == 2) {
						image = down2;
					}
					if(spriteNum == 3) {
						image = down3;
					}
					if(spriteNum == 4) {
						image = down4;
					}
				}
				if(attacking == true) {
					if(spriteNum == 1) {
						image = attackDown1;
					}
					if(spriteNum == 2) {
						image = attackDown2;
					}
				}
				break;
			case "left":
				if(attacking == false) {
					if(spriteNum == 1) {
						image = left1;
					}
					if(spriteNum == 2) {
						image = left2;
					}
					if(spriteNum == 3) {
						image = left3;
					}
					if(spriteNum == 4) {
						image = left4;
					}
				}
				if(attacking == true) {
					tempScreenX = screenX - gp.tileSize;
					if(spriteNum == 1) {
						image = attackLeft1;
					}
					if(spriteNum == 2) {
						image = attackLeft2;
					}
				}
				break;
			case "right":
				if(attacking == false) {
					if(spriteNum == 1) {
						image = right1;
					}
					if(spriteNum == 2) {
						image = right2;
					}
					if(spriteNum == 3) {
						image = right3;
					}
					if(spriteNum == 4) {
						image = right4;
					}
				}
				if(attacking == true) {
					if(spriteNum == 1) {
						image = attackRight1;
					}
					if(spriteNum == 2) {
						image = attackRight2;
					}
				}
				break;
			}
			
			if(invincible == true) {
				if(invincibleCounter % 10 < 5) {
					g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f)); 
				} else {
					g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
				}
			}
			if(drawing == true) {
				g2.drawImage(image, tempScreenX, tempScreenY, null);
			}
			
			
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
		}
}