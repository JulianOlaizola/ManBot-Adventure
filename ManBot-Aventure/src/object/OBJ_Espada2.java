package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Espada2 extends Entity{

		public OBJ_Espada2(GamePanel gp) {
			super(gp);
			
			type = type_sword2;
			name = "Espada de Obsidiana";
			down1 = setup("/objects/espada2",gp.tileSize, gp.tileSize);
			attackValue = 4; //aumanter el daño de la espada
			description = "[" + name + " + 4] \nUna espada de Obsidiana adandonada en \nuna cueva";
		}
		
}
