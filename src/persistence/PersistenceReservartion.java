package persistence;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import config.Config;
import model.ReservationHotel;

public class PersistenceReservartion {
    private List<ReservationHotel> listReservations;
    private Config config;

    public PersistenceReservartion() {
        this.listReservations = new ArrayList<>();
        this.config = Config.getInstance();
        try {
            this.loadFileJSON();
        } catch (Exception e) {
            // ignored - loadFileJSON prints stack if file read fails
        }
        if (this.listReservations == null) {
            this.listReservations = new ArrayList<>();
        }
        // ensure the JSON file exists
        this.dumpFileJSON(null);
    }

    // Metodo para cargar el archivo JSON
    private void loadFileJSON() {
		String rutaArchivo = config.getPathFiles().concat(config.getReservationFileJSON());

		try (FileReader reader = new FileReader(rutaArchivo)) {
			Gson gson = new Gson();
			ReservationHotel[] reservationsArray = gson.fromJson(reader, ReservationHotel[].class);
			if (reservationsArray != null) {
				this.listReservations = new ArrayList<>(Arrays.asList(reservationsArray));
			} else {
				this.listReservations = new ArrayList<>();
			}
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
			rutaArchivo = config.getPathFiles().concat(config.getReservationFileJSON());
		}

		try (FileWriter writer = new FileWriter(rutaArchivo)) {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			gson.toJson(this.listReservations, writer);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
    
    // Metodo para actualizar un objeto en una posicion determinada
    public Boolean upDatePet(ReservationHotel newReservationHotel) {
		ReservationHotel actualReservation = new ReservationHotel();
		int index = -1;
		for (int i = 0; i < this.listReservations.size(); i++) {
			if (this.listReservations.get(i).getCode() == newReservationHotel.getCode()) {
				actualReservation = this.listReservations.get(i);
				index = i;
			}
		}

		if (index == -1) {
			return false;
		}

		actualReservation.setDepartureDate(newReservationHotel.getDepartureDate());
		actualReservation.setRoomNumber(newReservationHotel.getRoomNumber());
		this.listReservations.set(index, actualReservation);
		this.dumpFileJSON(null);
		return true;

	}
		

	// Metodo para agregar un nuevo objeto
	public Boolean addReservation(ReservationHotel reservation) {
		// Si el reservation no trae código (0 o negativo), generar uno automáticamente
		if (reservation.getCode() <= 0) {
			reservation.setCode(generateCode());
		}

		// Evitar duplicados por código
		if (Objects.isNull(this.findReservationByCode(reservation.getCode()))) {
			this.listReservations.add(reservation);
			this.dumpFileJSON(null);
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

    // Metofido para borrar un objeto
	public Boolean deleteReservation(int code) {
		int index = -1;
		for (int i = 0; i < this.listReservations.size(); i++) {
			if (this.listReservations.get(i).getCode() == code) {
				index = i;
			}
		}
		if (index == -1) {
			return false;
		}
		this.listReservations.remove(index);
		this.dumpFileJSON(null);
		return true;
	}

	// Metodo para hacer soft delete (cambiar status a 1)
	public Boolean softDeleteReservation(int code) {
		for (ReservationHotel r : this.listReservations) {
			if (r.getCode() == code) {
				r.setStatus(1); // Marcar como eliminada
				this.dumpFileJSON(null);
				return true;
			}
		}
		return false;
	}

	// Metodo para actualizar una reservación
	public Boolean updateReservation(ReservationHotel reservation) {
		for (ReservationHotel r : this.listReservations) {
			if (r.getCode() == reservation.getCode()) {
				r.setDepartureDate(reservation.getDepartureDate());
				r.setEntryDate(reservation.getEntryDate());
				r.setCustomerName(reservation.getCustomerName());
				r.setRoomNumber(reservation.getRoomNumber());
				this.dumpFileJSON(null);
				return true;
			}
		}
		return false;
	}	// Metodo para buscar un objeto por codigo y evitar que esten duplicados
	public ReservationHotel findReservationByCode(int code) {
		for (ReservationHotel reservationHotel : this.listReservations) {
			if (reservationHotel.getCode() == code) {
				return reservationHotel;
			}
		}
		return null;
	}
    // Metodo encargado de generar automaticamente el codigo
    public int generateCode() {
        int lastCode = 0;
        for (ReservationHotel reservationHotel : this.listReservations) {
            if (reservationHotel.getCode() > lastCode) {
                lastCode = reservationHotel.getCode();
            }
        }
        return lastCode + 1;
    }
    
    // Metodo para mostrar el contenido del archivo
    public List<ReservationHotel> getAllReservations() {
        return this.listReservations;
    }
}
