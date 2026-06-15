package main;

import entity.NPC_1;
import entity.NPC_2;
import entity.NPC_3;
import entity.NPC_4;
import entity.NPC_5;
import monster.MON_Boss;
import monster.MON_Robot1;
import monster.MON_Robot2;
import object.OBJ_BalaAlmacenar;
import object.OBJ_Door;
import object.OBJ_Door_Blue;
import object.OBJ_Espada2;
import object.OBJ_Gasolina_Vida;
import object.OBJ_Key;
import object.OBJ_Key_Blue;
import object.OBJ_Pergamino;
import object.OBJ_Tuercas_Vida;

public class AssetSetter {
	
	GamePanel gp;
	
	public AssetSetter(GamePanel gp) {
		this.gp = gp;
	}

	public void setObject() {
		
		int mapNum = 0;
		int i = 0;
		gp.obj[mapNum][i] = new OBJ_Gasolina_Vida(gp);
		gp.obj[mapNum][i].worldX = 194 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 95 * gp.tileSize;
		
		
		mapNum = 1;
		i++;
		gp.obj[mapNum][i] = new OBJ_Pergamino(gp);
		gp.obj[mapNum][i].worldX = 168 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 11 * gp.tileSize;
		i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 71 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 9 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 74 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 9 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 87 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 37 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 15 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 90 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 111 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 92 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 191 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 97 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 91 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 110 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 4 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 160 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key_Blue(gp);
		gp.obj[mapNum][i].worldX = 6 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 160 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 5 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 162 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 112 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 162 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 133 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 183 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 151 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 194 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 165 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 216 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 173 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 224 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Key(gp);
		gp.obj[mapNum][i].worldX = 204 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 255 * gp.tileSize;
		i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 103 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 10 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 114 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 28 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 85 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 44 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 131 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 75 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 88 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 112 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 109 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 112 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 114 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 125 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 181 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 137 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 21 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 149 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 156 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 175 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 204 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 179 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 156 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 180 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 156 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 214 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 170 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 224 * gp.tileSize;

i++;
		gp.obj[mapNum][i] = new OBJ_Door(gp);
		gp.obj[mapNum][i].worldX = 188 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 231 * gp.tileSize;
		
		i++;
		gp.obj[mapNum][i] = new OBJ_Door_Blue(gp);
		gp.obj[mapNum][i].worldX = 178 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 75 * gp.tileSize;
		
		i++;
		gp.obj[mapNum][i] = new OBJ_Door_Blue(gp);
		gp.obj[mapNum][i].worldX = 201 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.obj[mapNum][i] = new OBJ_Key_Blue(gp);
		gp.obj[mapNum][i].worldX = 1 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 1 * gp.tileSize;
		
		mapNum = 2;
		
		i++;
		gp.obj[mapNum][i] = new OBJ_Espada2(gp);
		gp.obj[mapNum][i].worldX = 142 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 81 * gp.tileSize;
		
		
		
		
	}
	public void setNPC() {
		
		int mapNum = 0;
		int i = 0;
		
		gp.npc[mapNum][i] = new NPC_1(gp);
		gp.npc[mapNum][i].worldX = gp.tileSize*39;
		gp.npc[mapNum][i].worldY = gp.tileSize*96;
		i++;
		gp.npc[mapNum][i] = new NPC_2(gp);
		gp.npc[mapNum][i].worldX = gp.tileSize*195;
		gp.npc[mapNum][i].worldY = gp.tileSize*97;
		i++;
		gp.npc[mapNum][i] = new NPC_3(gp);
		gp.npc[mapNum][i].worldX = gp.tileSize*60;
		gp.npc[mapNum][i].worldY = gp.tileSize*152;
		i++;
		gp.npc[mapNum][i] = new NPC_4(gp);
		gp.npc[mapNum][i].worldX = gp.tileSize*168;
		gp.npc[mapNum][i].worldY = gp.tileSize*175;
		
		mapNum = 1;
		i++;
		gp.npc[mapNum][i] = new NPC_5(gp);
		gp.npc[mapNum][i].worldX = gp.tileSize*184;
		gp.npc[mapNum][i].worldY = gp.tileSize*9;
	}
public void setMonster() {
		
	int mapNum = 0;
	int i = 0;

		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*129;
		gp.monster[mapNum][i].worldY = gp.tileSize*89;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*144;
		gp.monster[mapNum][i].worldY = gp.tileSize*95;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*146;
		gp.monster[mapNum][i].worldY = gp.tileSize*96;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*133;
		gp.monster[mapNum][i].worldY = gp.tileSize*103;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*136;
		gp.monster[mapNum][i].worldY = gp.tileSize*105;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*121;
		gp.monster[mapNum][i].worldY = gp.tileSize*110;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*124;
		gp.monster[mapNum][i].worldY = gp.tileSize*111;
		i++;
		gp.monster[mapNum][i] = new MON_Robot2(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*139;
		gp.monster[mapNum][i].worldY = gp.tileSize*160;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*129;
		gp.monster[mapNum][i].worldY = gp.tileSize*129;
		
		//para distingir entre enemigos de un mapa a otro
		mapNum = 1;
		i++;
		gp.monster[mapNum][0] = new MON_Boss(gp);
		gp.monster[mapNum][0].worldX = gp.tileSize*202;
		gp.monster[mapNum][0].worldY = gp.tileSize*56;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*112;
		gp.monster[mapNum][i].worldY = gp.tileSize*3;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*91;
		gp.monster[mapNum][i].worldY = gp.tileSize*7;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*120;
		gp.monster[mapNum][i].worldY = gp.tileSize*8;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*82;
		gp.monster[mapNum][i].worldY = gp.tileSize*14;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*88;
		gp.monster[mapNum][i].worldY = gp.tileSize*19;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*73;
		gp.monster[mapNum][i].worldY = gp.tileSize*22;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*76;
		gp.monster[mapNum][i].worldY = gp.tileSize*26;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*120;
		gp.monster[mapNum][i].worldY = gp.tileSize*30;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*87;
		gp.monster[mapNum][i].worldY = gp.tileSize*34;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*128;
		gp.monster[mapNum][i].worldY = gp.tileSize*37;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*85;
		gp.monster[mapNum][i].worldY = gp.tileSize*40;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*101;
		gp.monster[mapNum][i].worldY = gp.tileSize*42;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*63;
		gp.monster[mapNum][i].worldY = gp.tileSize*52;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*118;
		gp.monster[mapNum][i].worldY = gp.tileSize*53;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*100;
		gp.monster[mapNum][i].worldY = gp.tileSize*54;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*72;
		gp.monster[mapNum][i].worldY = gp.tileSize*55;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*171;
		gp.monster[mapNum][i].worldY = gp.tileSize*66;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*82;
		gp.monster[mapNum][i].worldY = gp.tileSize*74;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*118;
		gp.monster[mapNum][i].worldY = gp.tileSize*75;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*75;
		gp.monster[mapNum][i].worldY = gp.tileSize*77;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*163;
		gp.monster[mapNum][i].worldY = gp.tileSize*77;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*56;
		gp.monster[mapNum][i].worldY = gp.tileSize*78;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*79;
		gp.monster[mapNum][i].worldY = gp.tileSize*78;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*67;
		gp.monster[mapNum][i].worldY = gp.tileSize*87;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*51;
		gp.monster[mapNum][i].worldY = gp.tileSize*90;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*75;
		gp.monster[mapNum][i].worldY = gp.tileSize*90;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*25;
		gp.monster[mapNum][i].worldY = gp.tileSize*93;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*38;
		gp.monster[mapNum][i].worldY = gp.tileSize*93;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*115;
		gp.monster[mapNum][i].worldY = gp.tileSize*97;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*17;
		gp.monster[mapNum][i].worldY = gp.tileSize*99;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*133;
		gp.monster[mapNum][i].worldY = gp.tileSize*99;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*191;
		gp.monster[mapNum][i].worldY = gp.tileSize*100;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*41;
		gp.monster[mapNum][i].worldY = gp.tileSize*103;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*49;
		gp.monster[mapNum][i].worldY = gp.tileSize*103;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*34;
		gp.monster[mapNum][i].worldY = gp.tileSize*104;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*67;
		gp.monster[mapNum][i].worldY = gp.tileSize*104;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*131;
		gp.monster[mapNum][i].worldY = gp.tileSize*107;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*28;
		gp.monster[mapNum][i].worldY = gp.tileSize*109;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*117;
		gp.monster[mapNum][i].worldY = gp.tileSize*112;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*204;
		gp.monster[mapNum][i].worldY = gp.tileSize*112;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*78;
		gp.monster[mapNum][i].worldY = gp.tileSize*113;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*94;
		gp.monster[mapNum][i].worldY = gp.tileSize*113;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*91;
		gp.monster[mapNum][i].worldY = gp.tileSize*114;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*74;
		gp.monster[mapNum][i].worldY = gp.tileSize*116;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*176;
		gp.monster[mapNum][i].worldY = gp.tileSize*117;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*59;
		gp.monster[mapNum][i].worldY = gp.tileSize*119;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*192;
		gp.monster[mapNum][i].worldY = gp.tileSize*120;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*43;
		gp.monster[mapNum][i].worldY = gp.tileSize*124;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*125;
		gp.monster[mapNum][i].worldY = gp.tileSize*127;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*21;
		gp.monster[mapNum][i].worldY = gp.tileSize*129;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*144;
		gp.monster[mapNum][i].worldY = gp.tileSize*131;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*33;
		gp.monster[mapNum][i].worldY = gp.tileSize*134;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*113;
		gp.monster[mapNum][i].worldY = gp.tileSize*135;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*134;
		gp.monster[mapNum][i].worldY = gp.tileSize*137;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*194;
		gp.monster[mapNum][i].worldY = gp.tileSize*141;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*174;
		gp.monster[mapNum][i].worldY = gp.tileSize*143;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*183;
		gp.monster[mapNum][i].worldY = gp.tileSize*143;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*126;
		gp.monster[mapNum][i].worldY = gp.tileSize*146;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*45;
		gp.monster[mapNum][i].worldY = gp.tileSize*147;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*137;
		gp.monster[mapNum][i].worldY = gp.tileSize*147;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*211;
		gp.monster[mapNum][i].worldY = gp.tileSize*152;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*182;
		gp.monster[mapNum][i].worldY = gp.tileSize*153;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*111;
		gp.monster[mapNum][i].worldY = gp.tileSize*154;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*209;
		gp.monster[mapNum][i].worldY = gp.tileSize*157;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*114;
		gp.monster[mapNum][i].worldY = gp.tileSize*158;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*149;
		gp.monster[mapNum][i].worldY = gp.tileSize*161;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*145;
		gp.monster[mapNum][i].worldY = gp.tileSize*162;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*186;
		gp.monster[mapNum][i].worldY = gp.tileSize*162;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*122;
		gp.monster[mapNum][i].worldY = gp.tileSize*163;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*206;
		gp.monster[mapNum][i].worldY = gp.tileSize*163;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*156;
		gp.monster[mapNum][i].worldY = gp.tileSize*164;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*181;
		gp.monster[mapNum][i].worldY = gp.tileSize*164;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*151;
		gp.monster[mapNum][i].worldY = gp.tileSize*167;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*125;
		gp.monster[mapNum][i].worldY = gp.tileSize*169;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*8;
		gp.monster[mapNum][i].worldY = gp.tileSize*172;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*9;
		gp.monster[mapNum][i].worldY = gp.tileSize*175;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*147;
		gp.monster[mapNum][i].worldY = gp.tileSize*183;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*204;
		gp.monster[mapNum][i].worldY = gp.tileSize*183;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*181;
		gp.monster[mapNum][i].worldY = gp.tileSize*184;
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*131;
		gp.monster[mapNum][i].worldY = gp.tileSize*193;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*202;
		gp.monster[mapNum][i].worldY = gp.tileSize*193;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*197;
		gp.monster[mapNum][i].worldY = gp.tileSize*201;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*144;
		gp.monster[mapNum][i].worldY = gp.tileSize*203;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*189;
		gp.monster[mapNum][i].worldY = gp.tileSize*203;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*212;
		gp.monster[mapNum][i].worldY = gp.tileSize*205;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*180;
		gp.monster[mapNum][i].worldY = gp.tileSize*214;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*155;
		gp.monster[mapNum][i].worldY = gp.tileSize*223;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*161;
		gp.monster[mapNum][i].worldY = gp.tileSize*223;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*178;
		gp.monster[mapNum][i].worldY = gp.tileSize*224;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*154;
		gp.monster[mapNum][i].worldY = gp.tileSize*226;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*200;
		gp.monster[mapNum][i].worldY = gp.tileSize*240;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*204;
		gp.monster[mapNum][i].worldY = gp.tileSize*240;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*185;
		gp.monster[mapNum][i].worldY = gp.tileSize*241;

i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*206;
		gp.monster[mapNum][i].worldY = gp.tileSize*253;

		
		//aca mapa 2
		
		mapNum = 2;
		
		i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*160;
		gp.monster[mapNum][i].worldY = gp.tileSize*40;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*75;
		gp.monster[mapNum][i].worldY = gp.tileSize*40;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*124;
		gp.monster[mapNum][i].worldY = gp.tileSize*43;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*136;
		gp.monster[mapNum][i].worldY = gp.tileSize*44;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*145;
		gp.monster[mapNum][i].worldY = gp.tileSize*52;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*137;
		gp.monster[mapNum][i].worldY = gp.tileSize*52;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*83;
		gp.monster[mapNum][i].worldY = gp.tileSize*53;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*96;
		gp.monster[mapNum][i].worldY = gp.tileSize*54;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*60;
		gp.monster[mapNum][i].worldY = gp.tileSize*58;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*110;
		gp.monster[mapNum][i].worldY = gp.tileSize*61;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*87;
		gp.monster[mapNum][i].worldY = gp.tileSize*64;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*88;
		gp.monster[mapNum][i].worldY = gp.tileSize*64;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*161;
		gp.monster[mapNum][i].worldY = gp.tileSize*63;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*67;
		gp.monster[mapNum][i].worldY = gp.tileSize*67;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*114;
		gp.monster[mapNum][i].worldY = gp.tileSize*71;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*128;
		gp.monster[mapNum][i].worldY = gp.tileSize*78;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*97;
		gp.monster[mapNum][i].worldY = gp.tileSize*83;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*146;
		gp.monster[mapNum][i].worldY = gp.tileSize*92;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*112;
		gp.monster[mapNum][i].worldY = gp.tileSize*94;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*144;
		gp.monster[mapNum][i].worldY = gp.tileSize*95;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*161;
		gp.monster[mapNum][i].worldY = gp.tileSize*99;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*147;
		gp.monster[mapNum][i].worldY = gp.tileSize*100;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*50;
		gp.monster[mapNum][i].worldY = gp.tileSize*101;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*139;
		gp.monster[mapNum][i].worldY = gp.tileSize*101;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*40;
		gp.monster[mapNum][i].worldY = gp.tileSize*101;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*55;
		gp.monster[mapNum][i].worldY = gp.tileSize*110;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*87;
		gp.monster[mapNum][i].worldY = gp.tileSize*110;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*137;
		gp.monster[mapNum][i].worldY = gp.tileSize*111;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*125;
		gp.monster[mapNum][i].worldY = gp.tileSize*111;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*132;
		gp.monster[mapNum][i].worldY = gp.tileSize*123;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*57;
		gp.monster[mapNum][i].worldY = gp.tileSize*123;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*79;
		gp.monster[mapNum][i].worldY = gp.tileSize*135;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*85;
		gp.monster[mapNum][i].worldY = gp.tileSize*134;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*132;
		gp.monster[mapNum][i].worldY = gp.tileSize*136;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*48;
		gp.monster[mapNum][i].worldY = gp.tileSize*136;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*57;
		gp.monster[mapNum][i].worldY = gp.tileSize*137;
i++;
		gp.monster[mapNum][i] = new MON_Robot1(gp);
		gp.monster[mapNum][i].worldX = gp.tileSize*54;
		gp.monster[mapNum][i].worldY = gp.tileSize*137;
		
		mapNum = 3;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 25 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 15 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 90 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 16 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 65 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 19 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 13 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 21 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 23 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 38 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 74 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 38 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 96 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 38 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 12 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 44 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 65 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 55 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 98 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 58 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 37 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 62 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 18 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 64 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 88 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 64 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 35 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 86 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 69 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 89 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 91 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 89 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 54 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 98 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 98 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 113 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 20 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 115 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 44 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 116 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 62 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 117 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 91 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 122 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 27 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 124 * gp.tileSize;

		i++;
				gp.monster[mapNum][i] = new MON_Robot1(gp);
				gp.monster[mapNum][i].worldX = 44 * gp.tileSize;
				gp.monster[mapNum][i].worldY = 129 * gp.tileSize;
		
		
		
	}
	
}
