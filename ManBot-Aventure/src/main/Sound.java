package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Sound {

	Clip clip;
	URL soundURL[] = new URL[30];
	FloatControl fc;
	float volumeTable[] = new float[7];
	
	public Sound() {
		
		soundURL[0] = getClass().getResource("/sound/Posible-musica-overworld.wav");
		soundURL[1] = getClass().getResource("/sound/Atacar-con-espada.wav");
		soundURL[2] = getClass().getResource("/sound/Golpe-a-Manbot.wav");
		soundURL[3] = getClass().getResource("/sound/Moverse-entre-opciones-menu.wav");
		soundURL[4] = getClass().getResource("/sound/Disparo.wav");
		soundURL[5] = getClass().getResource("/sound/Boss-Battle.wav");
		
		volumeTable[0] = -80f; // Silencio total
		volumeTable[1] = -12f;
		volumeTable[2] = -5f;
		volumeTable[3] = 1f; // Nivel por defecto
		volumeTable[4] = 5f;
		volumeTable[5] = 9f;
		volumeTable[6] = 12f; // Volumen máximo
	}
	
	public void setFile(int i) {
		
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
			
			fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
			
		}catch(Exception e) {
			
		}
		
	}
	
	public void play() {
		
		clip.start();
		
	}
	
	public void loop() {
		
		clip.loop(Clip.LOOP_CONTINUOUSLY);
		
	}
	
	public void stop() {
		
		clip.stop();
		
	}
	
	public void checkVolume(int volumeScale) {
		if (fc != null && volumeScale >= 0 && volumeScale < volumeTable.length) {
			fc.setValue(volumeTable[volumeScale]);
		}
	}
}