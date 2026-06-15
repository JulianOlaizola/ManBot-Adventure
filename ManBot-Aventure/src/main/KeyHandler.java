package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	
	GamePanel gp;
	
	public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shotKeyPressed;
	
	public KeyHandler(GamePanel gp) {
		this.gp = gp;
	}
	
	@Override
	public void keyTyped(KeyEvent e) {

	}

	@Override
	public void keyPressed(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		// Cuando esta en el menu
		if(gp.gameState == gp.titleState) {
			
			if(code == KeyEvent.VK_W) {
				gp.ui.commandNum--;
				gp.playSE(3);
				if(gp.ui.commandNum < 0) {
					gp.ui.commandNum = 2;
				}
			}
			if(code == KeyEvent.VK_S) {
				gp.ui.commandNum++;
				gp.playSE(3);
				if(gp.ui.commandNum > 2) {
					gp.ui.commandNum = 0;
				}
			}
			if(code == KeyEvent.VK_ENTER) {
				if(gp.ui.commandNum == 0) {
					gp.gameState = gp.playState;
					gp.playMusic(0);
					gp.restart();
				}
				if(gp.ui.commandNum == 1) {
					gp.gameState = gp.playState;
					gp.playMusic(0);

				}
				if(gp.ui.commandNum == 2) {
					System.exit(0);
				}

			}
			
		}		
		//El estado cuando esta jugando
		else if(gp.gameState == gp.playState) {
		
			if(code == KeyEvent.VK_W) {
				upPressed = true;
			}
			if(code == KeyEvent.VK_S) {
				downPressed = true;
			}
			if(code == KeyEvent.VK_A) {
				leftPressed = true;
			}
			if(code == KeyEvent.VK_D) {
				rightPressed = true;
			}
			if(code == KeyEvent.VK_P) {
				gp.gameState = gp.pauseState;
			}
			if(code == KeyEvent.VK_E) {
				gp.gameState = gp.characterState;
			}
			if(code == KeyEvent.VK_ESCAPE) {
				gp.gameState = gp.optionsState;
			}
			if(code == KeyEvent.VK_ENTER) {
				enterPressed = true;
			}
			if(code == KeyEvent.VK_F) {
				shotKeyPressed = true;
			}
			if(code == KeyEvent.VK_M) {
			   gp.gameState = gp.mapState;
			}
	}
		
		//El estado cuando esta en Opciones
		else if(gp.gameState == gp.optionsState) {
			
			if(code == KeyEvent.VK_ESCAPE) {
				gp.gameState = gp.playState;
				
				if(gp.ui.subState != 0) {
					gp.ui.subState = 0;
				} else {
					gp.gameState = gp.playState;
				}
			}
			
			if(code == KeyEvent.VK_ENTER) {
				enterPressed = true;
				
				int maxCommandNum = 0;
				switch(gp.ui.subState) {
					case 0:
						if(gp.ui.commandNum == 0) {
							gp.gameState = gp.playState;
						}
						
						if(gp.ui.commandNum == 4) {
							gp.ui.subState = 3;
						}
						
						if(gp.ui.commandNum == 5) {
							System.exit(0);
						}
						break;
						
					case 3:
						if(gp.ui.commandNum == 0) {
							
							gp.stopMusic(); 
							
							gp.gameState = gp.titleState; 
							gp.restart(); 
						}
						if(gp.ui.commandNum == 1) {
							gp.ui.subState = 0;
						}
						break;
				}
			}
			
			int maxCommandNum = 0;
			switch(gp.ui.subState) {
			case 0:
				maxCommandNum = 5;
				break;
			case 3:
				maxCommandNum = 1;
				break;
			}
			
			if(code == KeyEvent.VK_W) {
				gp.ui.commandNum--;
				gp.playSE(3);
				if(gp.ui.commandNum < 0) {
					gp.ui.commandNum = maxCommandNum;
				}
			}
			if(code == KeyEvent.VK_S) {
				gp.ui.commandNum++;
				gp.playSE(3);
				if(gp.ui.commandNum > maxCommandNum) {
					gp.ui.commandNum = 0;
				}
			}
			
			if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
				if(gp.ui.commandNum == 1) { // Música
					if(gp.musicVolumeScale > 0) {
						gp.musicVolumeScale--;
						gp.music.checkVolume(gp.musicVolumeScale);
						gp.playSE(3);
					}
				}
				if(gp.ui.commandNum == 2) { // Efectos de Sonido
					if(gp.seVolumeScale > 0) {
						gp.seVolumeScale--;
						gp.se.checkVolume(gp.seVolumeScale);
						gp.playSE(3);
					}
				}
			}
			if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
				if(gp.ui.commandNum == 1) { // Música
					if(gp.musicVolumeScale < 6) {
						gp.musicVolumeScale++;
						gp.music.checkVolume(gp.musicVolumeScale);
						gp.playSE(3);
					}
				}
				if(gp.ui.commandNum == 2) { // Efectos de Sonido
					if(gp.seVolumeScale < 6) {
						gp.seVolumeScale++;
						gp.se.checkVolume(gp.seVolumeScale);
						gp.playSE(3);
					}
				}
			}
		}
		
		//El estado en cuando esta en pausa
		else if(gp.gameState == gp.pauseState) {
			if(code == KeyEvent.VK_P) {
				gp.gameState = gp.playState;
		}
			if(code == KeyEvent.VK_ENTER) {
				enterPressed = true;
			}
	}
			
		
		//El estado en cuando esta en dialogo
		else if(gp.gameState == gp.dialogueState) {
			if(code == KeyEvent.VK_ENTER) {
				gp.gameState = gp.playState;
			}
		}
		else if (gp.gameState == gp.cutsceneState) {   
		    if (code == KeyEvent.VK_ENTER) {
		    	gp.eHandler.startBossFight();
		    }
		}
		
		//El estado del jugador
		else if(gp.gameState == gp.characterState) {
			if(code == KeyEvent.VK_E) {
				gp.gameState = gp.playState;
			}
			if(code == KeyEvent.VK_W) {
				if(gp.ui.slotRow != 0) {
					gp.ui.slotRow--;
				}
			}
			if(code == KeyEvent.VK_A) {
				if(gp.ui.slotCol != 0) {
					gp.ui.slotCol--;
				}
			}
			if(code == KeyEvent.VK_S) {
				if(gp.ui.slotRow != 3) {
					gp.ui.slotRow++;
				}
			}
			if(code == KeyEvent.VK_D) {
				if(gp.ui.slotCol != 5) {
					gp.ui.slotCol++;
				}
			}
			if (gp.gameState == gp.characterState) {
			    if (code == KeyEvent.VK_ENTER) {
			        gp.player.selectItem();
			    }
			}
		}
		
		else if(gp.gameState == gp.gameOverState) {
			
			
			if(code == KeyEvent.VK_W) {
				gp.ui.gameOverCommandNum--;

				if(gp.ui.gameOverCommandNum < 0) {
					gp.ui.gameOverCommandNum = 1; 
				}
			}
			if(code == KeyEvent.VK_S) {
				gp.ui.gameOverCommandNum++;
				if(gp.ui.gameOverCommandNum > 1) {
					gp.ui.gameOverCommandNum = 0;
				}
			}
			if(code == KeyEvent.VK_ENTER) {
				if(gp.ui.gameOverCommandNum == 0) {
					gp.player.setDefaultValues();
					gp.gameState = gp.playState;
					gp.retry();
				}
				if(gp.ui.gameOverCommandNum == 1) {
					gp.gameState = gp.titleState;
					gp.ui.commandNum = 0;
					gp.ui.gameOverCommandNum = 0;
					gp.restart();
					gp.stopMusic();
				}
			}
		}
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W) {
			upPressed = false;
		}
		if(code == KeyEvent.VK_S) {
			downPressed = false;
		}
		if(code == KeyEvent.VK_A) {
			leftPressed = false;
		}
		if(code == KeyEvent.VK_D) {
			rightPressed = false;
		}
		if(code == KeyEvent.VK_F) {
			shotKeyPressed = false;
		
		}
		if(code == KeyEvent.VK_F) {
			shotKeyPressed = false;
		
		}
		if (code == KeyEvent.VK_M) {
		    if (gp.gameState == gp.mapState) {
		        gp.gameState = gp.playState;
		    } else if (gp.gameState == gp.playState) {
		        gp.gameState = gp.mapState;
		    }
		}
	}
}

