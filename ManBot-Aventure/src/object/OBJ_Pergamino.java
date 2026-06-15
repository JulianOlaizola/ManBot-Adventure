package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Pergamino extends Entity {

    GamePanel gp;
    public static final String objName = "Pergamino";

    public OBJ_Pergamino (GamePanel gp) {
        super(gp);
        
        this.gp = gp;
        
        type = type_pickupOnly;
        name = objName;
        down1 = setup("/objects/pergamino", gp.tileSize, gp.tileSize);
        
        
        
    }
    
}