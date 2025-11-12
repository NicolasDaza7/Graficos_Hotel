package gui;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelReservationMainWindow extends JPanel {
    
    private JLabel lblTitle;
    private JLabel lblSpaces;
    private JButton btnAddReservation;
    private JButton btnViewReservations;
    private JButton btnEditReservation;
    private JButton btnDeleteReservation;
    private JButton btnGoBack;
    
    public PanelReservationMainWindow(ReservationManagementWindow reservationWindow) {
        setLayout(new GridLayout(8, 1, 5, 5));
        setBackground(GUIUtils.getPrincipalcolor());
        
        lblTitle = new JLabel("Administrar Reservas");
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(GUIUtils.getSecondaryColor());
        this.add(lblTitle);
        
        lblSpaces = new JLabel();
        this.add(lblSpaces);
        
        btnAddReservation = new JButton("Agregar Reserva");
        btnAddReservation.setActionCommand(HandlingReservationEventsMainWindow.ADD_RESERVATION);
        btnAddReservation.addActionListener(reservationWindow.getHandlingReservationEventsMainWindow());
        this.add(btnAddReservation);
        
        btnViewReservations = new JButton("Ver Reservas");
        btnViewReservations.setActionCommand(HandlingReservationEventsMainWindow.VIEW_RESERVATIONS);
        btnViewReservations.addActionListener(reservationWindow.getHandlingReservationEventsMainWindow());
        this.add(btnViewReservations);
        
        btnEditReservation = new JButton("Editar Reserva");
        btnEditReservation.setActionCommand(HandlingReservationEventsMainWindow.EDIT_RESERVATION);
        btnEditReservation.addActionListener(reservationWindow.getHandlingReservationEventsMainWindow());
        this.add(btnEditReservation);
        
        btnDeleteReservation = new JButton("Eliminar Reserva");
        btnDeleteReservation.setActionCommand(HandlingReservationEventsMainWindow.DELETE_RESERVATION);
        btnDeleteReservation.addActionListener(reservationWindow.getHandlingReservationEventsMainWindow());
        this.add(btnDeleteReservation);
        
        btnGoBack = new JButton("Volver");
        btnGoBack.setActionCommand(HandlingReservationEventsMainWindow.GO_BACK);
        btnGoBack.addActionListener(reservationWindow.getHandlingReservationEventsMainWindow());
        this.add(btnGoBack);
    }
    
    public JButton getBtnAddReservation() {
        return btnAddReservation;
    }
    
    public JButton getBtnViewReservations() {
        return btnViewReservations;
    }
    
    public JButton getBtnEditReservation() {
        return btnEditReservation;
    }
    
    public JButton getBtnDeleteReservation() {
        return btnDeleteReservation;
    }
    
    public JButton getBtnGoBack() {
        return btnGoBack;
    }
}
