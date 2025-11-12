package persistence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.Room;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import config.Config;


public class PersistenceRoom {
    private List<Room> listRooms;
    private Config config;

    public PersistenceRoom(){
		this.listRooms = new ArrayList<>();
		this.config = Config.getInstance();
		try {
			this.loadFileJSON();
		} catch (Exception e) {
			// if load fails, ensure file is created with empty list
		}
		if (this.listRooms == null) {
			this.listRooms = new ArrayList<>();
		}
		// ensure the JSON file exists (dump current list, may create file)
		this.dumpFileJSON(null);
    }

    // Metodo para cargar el archivo JSON
    private void loadFileJSON() {
		String rutaArchivo = config.getPathFiles().concat(config.getRoomFileJSON());

		try (FileReader reader = new FileReader(rutaArchivo)) {
			Gson gson = new Gson();
			Room[] roomsArray = gson.fromJson(reader, Room[].class);
			this.listRooms = new ArrayList<>(Arrays.asList(roomsArray));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

    // Metodo para volcar el archivo JSON
    private void dumpFileJSON(String fullPath) {
		String rutaArchivo = null;
		if (fullPath != null) {
			rutaArchivo = fullPath;
		} else {
			rutaArchivo = config.getPathFiles().concat(config.getRoomFileJSON());
		}

		try (FileWriter writer = new FileWriter(rutaArchivo)) {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			gson.toJson(this.listRooms, writer);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
    
    // Metodo para agregar un nuevo objeto
	public Boolean addRoom(Room room) {
		// Si el room no trae número de habitación (0 o negativo), generar uno automáticamente
		if (room.getRoomNumber() <= 0) {
			room.setRoomNumber(this.generateCode());
		}

		// Evitar duplicados por código
		if (Objects.isNull(this.findRoomByCode(room.getRoomNumber()))) {
			this.listRooms.add(room);
			this.dumpFileJSON(null);
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}
			

    // Metodo para buscar un objeto por codigo y evitar que esten duplicados
	public Room findRoomByCode(int code) {
		for (Room room : this.listRooms) {
			if (room.getRoomNumber() == code) {
				return room;
			}
		}
		return null;
	}
    // Metodo encargado de generar automaticamente el codigo
    public int generateCode() {
        int lastRoomNumber = 0;
        for (Room room : this.listRooms) {
            if (room.getRoomNumber() > lastRoomNumber) {
                lastRoomNumber = room.getRoomNumber();
            }
        }
        return lastRoomNumber + 1;
    }

    // Metodo para mostrar el contenido del archivo
    public List<Room> getAllRooms() {
        return this.listRooms;
    }

	// Metodo para actualizar un objeto Room en una posicion determinada
	public Boolean updateRoom(Room newRoom) {
		Room actualRoom = new Room();
		int index = -1;
		for (int i = 0; i < this.listRooms.size(); i++) {
			if (this.listRooms.get(i).getRoomNumber() == newRoom.getRoomNumber()) {
				actualRoom = this.listRooms.get(i);
				index = i;
			}
		}

		if (index == -1) {
			return false;
		}

		actualRoom.setType(newRoom.getType());
		actualRoom.setState(newRoom.getState());
		actualRoom.setEmployeeName(newRoom.getEmployeeName());
		this.listRooms.set(index, actualRoom);
		this.dumpFileJSON(null);
		return true;

	}

	// Metodo para eliminar una habitacion por codigo
	public Boolean deleteRoom(int code) {
		Room toRemove = null;
		for (Room room : this.listRooms) {
			if (room.getRoomNumber() == code) {
				toRemove = room;
				break;
			}
		}
		if (toRemove != null) {
			this.listRooms.remove(toRemove);
			this.dumpFileJSON(null);
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

}
