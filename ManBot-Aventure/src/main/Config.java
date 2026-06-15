package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Config {
	
	GamePanel gp;
	
	private final String CONFIG_FILE_NAME = "configuracion.txt";
	
	public Config(GamePanel gp) {
		this.gp = gp;
	}
	
	public void saveConfig() {
        try {
            FileWriter fw = new FileWriter(CONFIG_FILE_NAME);
            PrintWriter pw = new PrintWriter(fw);

            // Configuración de pantalla completa
            if (gp.fullScreenOn == true) {
                pw.println("FullScreen=on");
            } else {
                pw.println("FullScreen=off");
            }


            pw.close();

        } catch (IOException e) {
            System.out.println("Error al guardar la configuración: " + e.getMessage());
        }
    }

    public void loadConfig() {
        try {
            FileReader fr = new FileReader(CONFIG_FILE_NAME);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                
                if(line.contains("=")) {
                    String[] parts = line.split("=");

                    if (parts[0].equals("FullScreen")) {
                        if (parts[1].equals("on")) {
                            gp.fullScreenOn = true;
                        }
                        if (parts[1].equals("off")) {
                            gp.fullScreenOn = false;
                        }
                    }
                    // Agrega manejo de otras configuraciones aquí
                }
            }

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("Archivo de configuración no encontrado. Usando valores por defecto.");
        } catch (IOException e) {
            System.out.println("Error al cargar la configuración: " + e.getMessage());
        }
    }
}
