package controller;

import java.util.List;

import model.Employee;
import model.Room;
import model.ReservationHotel;
import persistence.PersistenceEmployee;
import persistence.PersistenceRoom;
import persistence.PersistenceReservartion;

public class Control {
    

    private PersistenceEmployee pEmployee;
    private PersistenceRoom pRoom;
    private PersistenceReservartion pReservation;

    public Control() {
        this.pEmployee = new PersistenceEmployee();
        this.pRoom = new PersistenceRoom();
        this.pReservation = new PersistenceReservartion();
    }

    public void addEmployee(String id, String name, String password) {
        int _id = Integer.parseInt(id);
        Employee e = new Employee(_id, name, password);
        pEmployee.addEmployee(e);
    }

    public List<Employee> getAllEmployees() {
        return pEmployee.getAllEmployees();
    }

    public void deleteEmployee(String id) {
        int _id = Integer.parseInt(id);
        pEmployee.deleteEmployeeById(_id);
    }

    public void updateEmployee(String id, String name, String password) {
        int _id = Integer.parseInt(id);
        Employee e = new Employee(_id, name, password);
        pEmployee.updateEmployee(e);
    }

    public void addRoom(String number, String type, String state, String empName) {
        int num = Integer.parseInt(number);
        Room r = new Room(num, type, state, empName);
        pRoom.addRoom(r);
    }

    public List<Room> getAllRooms() {
        return pRoom.getAllRooms();
    }

    public void deleteRoom(String number) {
        int num = Integer.parseInt(number);
        pRoom.deleteRoom(num);
    }

    public void updateRoom(String number, String type, String state, String empName) {
        int num = Integer.parseInt(number);
        Room r = new Room(num, type, state, empName);
        pRoom.updateRoom(r);
    }

    public void addReservation(String entry, String exit, String name, String room) {
        int roomNumber = Integer.parseInt(room);
        ReservationHotel r = new ReservationHotel(0, entry, exit, name, roomNumber);
        pReservation.addReservation(r);
    }

    public List<ReservationHotel> getAllReservations() {
        return pReservation.getAllReservations();
    }

    public void deleteReservation(String code) {
        int c = Integer.parseInt(code);
        pReservation.deleteReservation(c);
    }

    public void softDeleteReservation(String code) {
        int c = Integer.parseInt(code);
        pReservation.softDeleteReservation(c);
    }

    public void updateReservation(ReservationHotel reservation) {
        pReservation.updateReservation(reservation);
    }
}
