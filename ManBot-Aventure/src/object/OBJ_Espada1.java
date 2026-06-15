package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Espada1 extends Entity{

		public OBJ_Espada1(GamePanel gp) {
			super(gp);
			
			type = type_sword1;
			name = "Espada de Hierro";
			down1 = setup("/objects/espada1",gp.tileSize, gp.tileSize);
			attackValue = 1; //aumanter el daño de la espada
			description = "[" + name + " + 1] \nUna espada de Hierro herededa de tu padre";
		}
		
}
