package gui;

import java.awt.BorderLayout;

import javax.swing.JPanel;

public class PanelSouthMainWindow extends JPanel {
    
    private PanelLeftSouthMainWindow panelLeftSouthMainWindow;
    private PanelCenterSouthMainWindow panelCenterSouthMainWindow;
    private PanelRightSouthMainWindow panelRightSouthMainWindow;
    
    public PanelSouthMainWindow(HandlingMainWindowEvents handler){
        this.initComponents();
        this.addComponents(handler);
    }

    public void initComponents() {
        setLayout(new BorderLayout());
        setBackground(GUIUtils.getPrincipalcolor());
    }

    public void addComponents(HandlingMainWindowEvents handler){
        this.panelLeftSouthMainWindow = new PanelLeftSouthMainWindow();
        this.panelCenterSouthMainWindow = new PanelCenterSouthMainWindow();
        this.panelRightSouthMainWindow = new PanelRightSouthMainWindow();
        
        // Conectar los botones al handler
        panelLeftSouthMainWindow.getBtnAdminRooms().setActionCommand(HandlingMainWindowEvents.ADMIN_ROOMS);
        panelLeftSouthMainWindow.getBtnAdminRooms().addActionListener(handler);
        
        panelCenterSouthMainWindow.getBtnAdminEmployees().setActionCommand(HandlingMainWindowEvents.ADMIN_EMPLOYEES);
        panelCenterSouthMainWindow.getBtnAdminEmployees().addActionListener(handler);
        
        panelRightSouthMainWindow.getBtnAdminReservations().setActionCommand(HandlingMainWindowEvents.ADMIN_RESERVATIONS);
        panelRightSouthMainWindow.getBtnAdminReservations().addActionListener(handler);
        
        this.add(panelLeftSouthMainWindow, BorderLayout.WEST);
        this.add(panelCenterSouthMainWindow, BorderLayout.CENTER);
        this.add(panelRightSouthMainWindow, BorderLayout.EAST);
    }
    
    public PanelLeftSouthMainWindow getPanelLeftSouthMainWindow() {
        return panelLeftSouthMainWindow;
    }
    
    public PanelCenterSouthMainWindow getPanelCenterSouthMainWindow() {
        return panelCenterSouthMainWindow;
    }
    
    public PanelRightSouthMainWindow getPanelRightSouthMainWindow() {
        return panelRightSouthMainWindow;
    }
}
