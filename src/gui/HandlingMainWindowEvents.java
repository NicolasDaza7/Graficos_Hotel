package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HandlingMainWindowEvents implements ActionListener {
    
    public static final String ADMIN_ROOMS = "ADMIN_ROOMS";
    public static final String ADMIN_EMPLOYEES = "ADMIN_EMPLOYEES";
    public static final String ADMIN_RESERVATIONS = "ADMIN_RESERVATIONS";
    
    private final MainWindow mainWindow;
    
    public HandlingMainWindowEvents(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
        case ADMIN_ROOMS:
            openRoomManagement();
            break;
        case ADMIN_EMPLOYEES:
            openEmployeeManagement();
            break;
        case ADMIN_RESERVATIONS:
            openReservationManagement();
            break;
        }
    }
    
    private void openRoomManagement() {
        RoomManagementWindow roomWindow = new RoomManagementWindow();
        roomWindow.setVisible(true);
    }
    
    private void openEmployeeManagement() {
        EmployeeManagementWindow employeeWindow = new EmployeeManagementWindow();
        employeeWindow.setVisible(true);
    }
    
    private void openReservationManagement() {
        ReservationManagementWindow reservationWindow = new ReservationManagementWindow();
        reservationWindow.setVisible(true);
    }
    
    public MainWindow getMainWindow() {
        return mainWindow;
    }
}
