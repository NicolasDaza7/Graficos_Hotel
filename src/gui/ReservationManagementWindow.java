package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class ReservationManagementWindow extends JFrame {
    
    private PanelLeftReservationMainWindow panelLeftReservationMainWindow;
    private PanelReservationMainWindow panelReservationMainWindow;
    private HandlingReservationEventsMainWindow handlingReservationEventsMainWindow;
    
    public ReservationManagementWindow() {
        this.initComponents();
        this.addComponents();
    }
    
    public void initComponents() {
        RegisterScreen();
        initializeComponents();
    }
    
    public void addComponents() {
        this.add(panelLeftReservationMainWindow, BorderLayout.WEST);
        this.add(panelReservationMainWindow, BorderLayout.CENTER);
    }
    
    public void RegisterScreen() {
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
    }
    
    public void initializeComponents() {
        this.handlingReservationEventsMainWindow = new HandlingReservationEventsMainWindow(this);
        this.panelLeftReservationMainWindow = new PanelLeftReservationMainWindow();
        this.panelReservationMainWindow = new PanelReservationMainWindow(this);
    }
    
    public HandlingReservationEventsMainWindow getHandlingReservationEventsMainWindow() {
        return this.handlingReservationEventsMainWindow;
    }
    
    public PanelReservationMainWindow getPanelReservationMainWindow() {
        return this.panelReservationMainWindow;
    }
    
    public PanelLeftReservationMainWindow getPanelLeftReservationMainWindow() {
        return this.panelLeftReservationMainWindow;
    }
}
