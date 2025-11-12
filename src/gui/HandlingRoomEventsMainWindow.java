package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import controller.Control;
import enums.ETypeRoom;
import constants.CommonConstants;

public class HandlingRoomEventsMainWindow implements ActionListener {
    
    public static final String ADD_ROOM = "ADD_ROOM";
    public static final String VIEW_ROOMS = "VIEW_ROOMS";
    public static final String EDIT_ROOM = "EDIT_ROOM";
    public static final String DELETE_ROOM = "DELETE_ROOM";
    public static final String GO_BACK = "GO_BACK";
    
    private final RoomManagementWindow roomWindow;
    private final Control control;
    
    public HandlingRoomEventsMainWindow(RoomManagementWindow roomWindow) {
        this.roomWindow = roomWindow;
        this.control = new Control();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
        case ADD_ROOM:
            addRoom();
            break;
        case VIEW_ROOMS:
            viewRooms();
            break;
        case EDIT_ROOM:
            editRoom();
            break;
        case DELETE_ROOM:
            deleteRoom();
            break;
        case GO_BACK:
            goBack();
            break;
        }
    }
    
    private void addRoom() {
        String number = JOptionPane.showInputDialog(null, "Número de habitación (dejar vacío para autogenerar):");
        if (number == null) return;
        
        // Mostrar combo de tipos de habitación
        ETypeRoom[] types = ETypeRoom.values();
        String[] typeLabels = new String[types.length];
        for (int i = 0; i < types.length; i++) {
            typeLabels[i] = mapEnumToLabel(types[i]);
        }
        JComboBox<String> comboType = new JComboBox<>(typeLabels);
        JOptionPane.showConfirmDialog(null, comboType, "Selecciona tipo de habitación", JOptionPane.OK_CANCEL_OPTION);
        String selectedType = (String) comboType.getSelectedItem();
        if (selectedType == null) return;
        
        String emp = AccountSession.getUserName();
        String state = CommonConstants.AVAILABLE_ROOM; // Por defecto DISPONIBLE
        
        try {
            if (number.trim().isEmpty()) number = "0"; // será autogenerado
            control.addRoom(number, selectedType, state, emp);
            JOptionPane.showMessageDialog(null, "Habitación agregada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al agregar habitación: " + ex.getMessage());
        }
    }
    
    private String mapEnumToLabel(ETypeRoom type) {
        switch(type) {
            case SIMPLE_ROOM: return "Sencilla";
            case DOUBLE_ROOM: return "Doble";
            case SUITE_ROOM: return "Suite";
            default: return type.toString();
        }
    }
    
    private void viewRooms() {
        try {
            java.util.List<model.Room> rooms = control.getAllRooms();
            if (rooms == null || rooms.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay habitaciones registradas.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (model.Room r : rooms) {
                sb.append(r.toString()).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al leer habitaciones: " + ex.getMessage());
        }
    }
    
    private void editRoom() {
        try {
            String number = JOptionPane.showInputDialog(null, "Número de habitación a editar:");
            if (number == null || number.trim().isEmpty()) return;
            
            // Buscar habitación
            java.util.List<model.Room> rooms = control.getAllRooms();
            model.Room foundRoom = null;
            for (model.Room r : rooms) {
                if (r.getRoomNumber() == Integer.parseInt(number)) {
                    foundRoom = r;
                    break;
                }
            }
            
            if (foundRoom == null) {
                JOptionPane.showMessageDialog(null, "Habitación no encontrada.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Habitación encontrada:\n" + foundRoom.toString());
            
            // Mostrar combo de tipos de habitación
            ETypeRoom[] types = ETypeRoom.values();
            String[] typeLabels = new String[types.length];
            for (int i = 0; i < types.length; i++) {
                typeLabels[i] = mapEnumToLabel(types[i]);
            }
            JComboBox<String> comboType = new JComboBox<>(typeLabels);
            JOptionPane.showConfirmDialog(null, comboType, "Selecciona nuevo tipo de habitación", JOptionPane.OK_CANCEL_OPTION);
            String selectedType = (String) comboType.getSelectedItem();
            if (selectedType == null) return;
            
            // Mostrar combo de estados
            String[] states = {CommonConstants.AVAILABLE_ROOM, CommonConstants.BUSY_ROOM};
            JComboBox<String> comboState = new JComboBox<>(states);
            JOptionPane.showConfirmDialog(null, comboState, "Selecciona nuevo estado", JOptionPane.OK_CANCEL_OPTION);
            String selectedState = (String) comboState.getSelectedItem();
            if (selectedState == null) return;
            
            // Si cambia de OCUPADO a DISPONIBLE, mostrar si tiene reservas
            if (foundRoom.getState().equals(CommonConstants.BUSY_ROOM) && selectedState.equals(CommonConstants.AVAILABLE_ROOM)) {
                java.util.List<model.ReservationHotel> allRes = control.getAllReservations();
                StringBuilder reservations = new StringBuilder();
                for (model.ReservationHotel r : allRes) {
                    if (r.getRoomNumber() == foundRoom.getRoomNumber() && r.getStatus() == 0) {
                        reservations.append(r.toString()).append("\n");
                    }
                }
                
                if (reservations.length() > 0) {
                    int confirm = JOptionPane.showConfirmDialog(null, 
                        "Esta habitación tiene reserva(s):\n" + reservations.toString() + "\n¿Confirmar cambio de estado a DISPONIBLE?", 
                        "Confirmación", 
                        JOptionPane.YES_NO_OPTION);
                    if (confirm != JOptionPane.YES_OPTION) return;
                    
                    // Si confirma, cambiar status de la reserva a 1 (eliminada)
                    for (model.ReservationHotel r : allRes) {
                        if (r.getRoomNumber() == foundRoom.getRoomNumber() && r.getStatus() == 0) {
                            control.softDeleteReservation(String.valueOf(r.getCode()));
                        }
                    }
                }
            }
            
            String emp = AccountSession.getUserName();
            control.updateRoom(number, selectedType, selectedState, emp);
            JOptionPane.showMessageDialog(null, "Habitación actualizada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar habitación: " + ex.getMessage());
        }
    }
    
    private void deleteRoom() {
        String number = JOptionPane.showInputDialog(null, "Número de habitación a eliminar:");
        if (number == null || number.trim().isEmpty()) return;
        int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar la habitación " + number + "?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm != javax.swing.JOptionPane.YES_OPTION) return;
        try {
            control.deleteRoom(number);
            JOptionPane.showMessageDialog(null, "Habitación eliminada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar habitación: " + ex.getMessage());
        }
    }
    
    private void goBack() {
        roomWindow.dispose();
    }
    
    public RoomManagementWindow getRoomWindow() {
        return roomWindow;
    }
}
