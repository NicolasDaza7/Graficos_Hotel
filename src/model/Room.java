package model;

public class Room {
    private int RoomNumber;
    private String Type;
    private String state;
    private String employeeName;

    public Room(int RoomNumber, String Type, String state, String employeeName) {
        this.RoomNumber = RoomNumber;
        this.Type = Type;
        this.state = state;
        this.employeeName = employeeName;
    }
    public Room() {
    }
    public int getRoomNumber() {
        return RoomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        RoomNumber = roomNumber;
    }
    public String getType() {
        return Type;
    }
    public void setType(String type) {
        Type = type;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }


    // Metodos get y set

    @Override
    public String toString() {
        return "Habitación: " + RoomNumber + ", Tipo: " + Type + ", Estado: " + state + ", Encargado: " + employeeName;
    }
}
