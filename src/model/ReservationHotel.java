package model;

import java.io.Serializable;

public class ReservationHotel implements Serializable {
    private static final long serialVersionUID = 1L;
    private int code;
    private String entryDate;
    private String departureDate;
    private String customerName;
    private int roomNumber;
    private int status; // 0 - exist, 1 - deleted

    public ReservationHotel(int code, String entryDate, String departureDate, String customerName, int roomNumber) {
        this.code = code;
        this.entryDate = entryDate;
        this.departureDate = departureDate;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.status = 0; // Por defecto, existe (no eliminada)
    }
    public ReservationHotel() {
        this.status = 0; // Por defecto, existe
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getEntryDate() {
        return entryDate;
    }
    public void setEntryDate(String entryDate) {
        this.entryDate = entryDate;
    }
    public String getDepartureDate() {
        return departureDate;
    }
    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reserva{codigo=" + code + ", cliente='" + customerName + "', entrada='" + entryDate + "', salida='" + departureDate + "', habitacion=" + roomNumber + "}";
    }

    
}
