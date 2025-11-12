package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class EmployeeManagementWindow extends JFrame {
    
    private PanelLeftEmployeeMainWindow panelLeftEmployeeMainWindow;
    private PanelEmployeeMainWindow panelEmployeeMainWindow;
    private HandlingEmployeeEventsMainWindow handlingEmployeeEventsMainWindow;
    
    public EmployeeManagementWindow() {
        this.initComponents();
        this.addComponents();
    }
    
    public void initComponents() {
        RegisterScreen();
        initializeComponents();
    }
    
    public void addComponents() {
        this.add(panelLeftEmployeeMainWindow, BorderLayout.WEST);
        this.add(panelEmployeeMainWindow, BorderLayout.CENTER);
    }
    
    public void RegisterScreen() {
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
    }
    
    public void initializeComponents() {
        this.handlingEmployeeEventsMainWindow = new HandlingEmployeeEventsMainWindow(this);
        this.panelLeftEmployeeMainWindow = new PanelLeftEmployeeMainWindow();
        this.panelEmployeeMainWindow = new PanelEmployeeMainWindow(this);
    }
    
    public HandlingEmployeeEventsMainWindow getHandlingEmployeeEventsMainWindow() {
        return this.handlingEmployeeEventsMainWindow;
    }
    
    public PanelEmployeeMainWindow getPanelEmployeeMainWindow() {
        return this.panelEmployeeMainWindow;
    }
    
    public PanelLeftEmployeeMainWindow getPanelLeftEmployeeMainWindow() {
        return this.panelLeftEmployeeMainWindow;
    }
}
