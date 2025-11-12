package gui;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelRoomMainWindow extends JPanel {
    
    private JLabel lblTitle;
    private JLabel lblSpaces;
    private JButton btnAddRoom;
    private JButton btnViewRooms;
    private JButton btnEditRoom;
    private JButton btnDeleteRoom;
    private JButton btnGoBack;
    
    public PanelRoomMainWindow(RoomManagementWindow roomWindow) {
        setLayout(new GridLayout(8, 1, 5, 5));
        setBackground(GUIUtils.getPrincipalcolor());
        
        lblTitle = new JLabel("Administrar Habitaciones");
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(GUIUtils.getSecondaryColor());
        this.add(lblTitle);
        
        lblSpaces = new JLabel();
        this.add(lblSpaces);
        
        btnAddRoom = new JButton("Agregar Habitación");
        btnAddRoom.setActionCommand(HandlingRoomEventsMainWindow.ADD_ROOM);
        btnAddRoom.addActionListener(roomWindow.getHandlingRoomEventsMainWindow());
        this.add(btnAddRoom);
        
        btnViewRooms = new JButton("Ver Habitaciones");
        btnViewRooms.setActionCommand(HandlingRoomEventsMainWindow.VIEW_ROOMS);
        btnViewRooms.addActionListener(roomWindow.getHandlingRoomEventsMainWindow());
        this.add(btnViewRooms);
        
        btnEditRoom = new JButton("Editar Habitación");
        btnEditRoom.setActionCommand(HandlingRoomEventsMainWindow.EDIT_ROOM);
        btnEditRoom.addActionListener(roomWindow.getHandlingRoomEventsMainWindow());
        this.add(btnEditRoom);
        
        btnDeleteRoom = new JButton("Eliminar Habitación");
        btnDeleteRoom.setActionCommand(HandlingRoomEventsMainWindow.DELETE_ROOM);
        btnDeleteRoom.addActionListener(roomWindow.getHandlingRoomEventsMainWindow());
        this.add(btnDeleteRoom);
        
        btnGoBack = new JButton("Volver");
        btnGoBack.setActionCommand(HandlingRoomEventsMainWindow.GO_BACK);
        btnGoBack.addActionListener(roomWindow.getHandlingRoomEventsMainWindow());
        this.add(btnGoBack);
    }
    
    public JButton getBtnAddRoom() {
        return btnAddRoom;
    }
    
    public JButton getBtnViewRooms() {
        return btnViewRooms;
    }
    
    public JButton getBtnEditRoom() {
        return btnEditRoom;
    }
    
    public JButton getBtnDeleteRoom() {
        return btnDeleteRoom;
    }
    
    public JButton getBtnGoBack() {
        return btnGoBack;
    }
}
