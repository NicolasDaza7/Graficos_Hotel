package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class RoomManagementWindow extends JFrame {
    
    private PanelLeftRoomMainWindow panelLeftRoomMainWindow;
    private PanelRoomMainWindow panelRoomMainWindow;
    private HandlingRoomEventsMainWindow handlingRoomEventsMainWindow;
    
    public RoomManagementWindow() {
        this.initComponents();
        this.addComponents();
    }
    
    public void initComponents() {
        RegisterScreen();
        initializeComponents();
    }
    
    public void addComponents() {
        this.add(panelLeftRoomMainWindow, BorderLayout.WEST);
        this.add(panelRoomMainWindow, BorderLayout.CENTER);
    }
    
    public void RegisterScreen() {
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
    }
    
    public void initializeComponents() {
        this.handlingRoomEventsMainWindow = new HandlingRoomEventsMainWindow(this);
        this.panelLeftRoomMainWindow = new PanelLeftRoomMainWindow();
        this.panelRoomMainWindow = new PanelRoomMainWindow(this);
    }
    
    public HandlingRoomEventsMainWindow getHandlingRoomEventsMainWindow() {
        return this.handlingRoomEventsMainWindow;
    }
    
    public PanelRoomMainWindow getPanelRoomMainWindow() {
        return this.panelRoomMainWindow;
    }
    
    public PanelLeftRoomMainWindow getPanelLeftRoomMainWindow() {
        return this.panelLeftRoomMainWindow;
    }
}
