package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import controller.Control;
import constants.CommonConstants;

public class HandlingReservationEventsMainWindow implements ActionListener {
    
    public static final String ADD_RESERVATION = "ADD_RESERVATION";
    public static final String VIEW_RESERVATIONS = "VIEW_RESERVATIONS";
    public static final String EDIT_RESERVATION = "EDIT_RESERVATION";
    public static final String DELETE_RESERVATION = "DELETE_RESERVATION";
    public static final String GO_BACK = "GO_BACK";
    
    private final ReservationManagementWindow reservationWindow;
    private final Control control;
    
    public HandlingReservationEventsMainWindow(ReservationManagementWindow reservationWindow) {
        this.reservationWindow = reservationWindow;
        this.control = new Control();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
        case ADD_RESERVATION:
            addReservation();
            break;
        case VIEW_RESERVATIONS:
            viewReservations();
            break;
        case EDIT_RESERVATION:
            editReservation();
            break;
        case DELETE_RESERVATION:
            deleteReservation();
            break;
        case GO_BACK:
            goBack();
            break;
        }
    }
    
    private void addReservation() {
        try {
            // Validar que existan habitaciones
            java.util.List<model.Room> rooms = control.getAllRooms();
            if (rooms == null || rooms.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay habitaciones registradas. Crea una habitación primero.");
                return;
            }
            
            // Crear lista de códigos de habitaciones DISPONIBLES
            java.util.List<String> availableRooms = new java.util.ArrayList<>();
            for (model.Room r : rooms) {
                if (r.getState().equals(CommonConstants.AVAILABLE_ROOM)) {
                    availableRooms.add(String.valueOf(r.getRoomNumber()));
                }
            }
            
            if (availableRooms.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay habitaciones disponibles. Todas están ocupadas.");
                return;
            }
            
            String[] roomNumbers = availableRooms.toArray(new String[0]);
            
            String entry = javax.swing.JOptionPane.showInputDialog(null, "Fecha entrada (YYYY-MM-DD):");
            if (entry == null) return;
            String exit = javax.swing.JOptionPane.showInputDialog(null, "Fecha salida (YYYY-MM-DD):");
            if (exit == null) return;
            String customer = javax.swing.JOptionPane.showInputDialog(null, "Nombre del cliente:");
            if (customer == null) return;
            
            // Mostrar combo de habitaciones DISPONIBLES
            javax.swing.JComboBox<String> comboRoom = new javax.swing.JComboBox<>(roomNumbers);
            javax.swing.JOptionPane.showConfirmDialog(null, comboRoom, "Selecciona número de habitación (solo disponibles)", javax.swing.JOptionPane.OK_CANCEL_OPTION);
            String room = (String) comboRoom.getSelectedItem();
            if (room == null) return;
            
            // Crear reserva con estado OCUPADA y empleado logueado
            String emp = AccountSession.getUserName();
            control.addReservation(entry, exit, customer, room);
            
            // Cambiar estado de la habitación a OCUPADA
            java.util.List<model.Room> allRooms = control.getAllRooms();
            for (model.Room r : allRooms) {
                if (r.getRoomNumber() == Integer.parseInt(room)) {
                    control.updateRoom(room, r.getType(), CommonConstants.BUSY_ROOM, emp);
                    break;
                }
            }
            
            JOptionPane.showMessageDialog(null, "Reservación agregada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al agregar reservación: " + ex.getMessage());
        }
    }
    
    private void viewReservations() {
        try {
            java.util.List<model.ReservationHotel> res = control.getAllReservations();
            if (res == null || res.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay reservaciones registradas.");
                return;
            }
            // Filtrar solo las que NO están eliminadas (status = 0)
            StringBuilder sb = new StringBuilder();
            for (model.ReservationHotel r : res) {
                if (r.getStatus() == 0) { // Solo mostrar las no eliminadas
                    sb.append(r.toString()).append("\n");
                }
            }
            if (sb.length() == 0) {
                JOptionPane.showMessageDialog(null, "No hay reservaciones activas.");
            } else {
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al leer reservaciones: " + ex.getMessage());
        }
    }
    
    private void editReservation() {
        try {
            String code = JOptionPane.showInputDialog(null, "Código de la reservación a editar:");
            if (code == null || code.trim().isEmpty()) return;
            
            // Buscar reservación
            java.util.List<model.ReservationHotel> allRes = control.getAllReservations();
            model.ReservationHotel foundRes = null;
            for (model.ReservationHotel r : allRes) {
                if (r.getCode() == Integer.parseInt(code) && r.getStatus() == 0) {
                    foundRes = r;
                    break;
                }
            }
            
            if (foundRes == null) {
                JOptionPane.showMessageDialog(null, "Reservación no encontrada o ya fue eliminada.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Reservación encontrada:\n" + foundRes.toString());
            
            String newExitDate = JOptionPane.showInputDialog(null, "Nueva fecha de salida (YYYY-MM-DD):");
            if (newExitDate == null || newExitDate.trim().isEmpty()) return;
            
            // Actualizar solo la fecha de salida
            foundRes.setDepartureDate(newExitDate);
            control.updateReservation(foundRes);
            
            JOptionPane.showMessageDialog(null, "Fecha de salida actualizada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al editar reservación: " + ex.getMessage());
        }
    }
    
    private void deleteReservation() {
        String code = javax.swing.JOptionPane.showInputDialog(null, "Código de la reservación a eliminar:");
        if (code == null || code.trim().isEmpty()) return;
        int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar la reservación " + code + "?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm != javax.swing.JOptionPane.YES_OPTION) return;
        try {
            // Hacer soft delete (cambiar status a 1, no eliminar del archivo)
            control.softDeleteReservation(code);
            JOptionPane.showMessageDialog(null, "Reservación eliminada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar reservación: " + ex.getMessage());
        }
    }
    
    private void goBack() {
        reservationWindow.dispose();
    }
    
    public ReservationManagementWindow getReservationWindow() {
        return reservationWindow;
    }
}
