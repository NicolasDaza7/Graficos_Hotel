package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class Config {
    private static Config config;
	
	private String pathFiles;
	
    private String reservationFileJSON;

    private String nameFileSER;

    private String  roomFileJSON;
    
    private Properties properties;

    private Config() {
		this.properties= new Properties();
		try (FileInputStream entrada = new FileInputStream("resource/config/appconfig.properties")) {
			properties.load(entrada);
                        this.pathFiles = properties.getProperty("app.config.path.files");
                        this.nameFileSER =  properties.getProperty("app.config.path.file.name.ser");
                        // Read distinct properties for room and reservation JSON files
                        this.roomFileJSON = properties.getProperty("app.config.path.file.name.roomjson");
                        this.reservationFileJSON = properties.getProperty("app.config.path.file.name.reservationjson");
		} catch (IOException ex) {
            System.err.println("Error al cargar el archivo properties de configuración: " + ex.getMessage());
        }
	}
    public static Config getInstance() {
		if(Objects.isNull(config)) {
			config = new Config();
		}
		return config;
	}
    public static Config getConfig() {
        return config;
    }
    public static void setConfig(Config config) {
        Config.config = config;
    }
    public String getPathFiles() {
        return pathFiles;
    }
    public void setPathFiles(String pathFiles) {
        this.pathFiles = pathFiles;
    }
    public String getReservationFileJSON() {
        return reservationFileJSON;
    }
    public void setReservationFileJSON(String reservationFileJSON) {
        this.reservationFileJSON = reservationFileJSON;
    }
    public String getNameFileSER() {
        return nameFileSER;
    }
    public void setNameFileSER(String nameFileSER) {
        this.nameFileSER = nameFileSER;
    }
    public String getRoomFileJSON() {
        return roomFileJSON;
    }
    public void setRoomFileJSON(String roomFileJSON) {
        this.roomFileJSON = roomFileJSON;
    }
    public Properties getProperties() {
        return properties;
    }
    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    
}
