package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class MainWindow extends JFrame {
    
    private PanelNorthMainWindow panelNorthMainWindow;
    private PanelSouthMainWindow panelSouthMainWindow;
    private HandlingMainWindowEvents handlingMainWindowEvents;

    public MainWindow() {
        this.initComponents();
        this.addComponents();
    }


    public void addComponents() {
        this.add(panelNorthMainWindow, BorderLayout.NORTH);
        this.add(panelSouthMainWindow, BorderLayout.CENTER);
    }

    private void initComponents() {
        setUpScreen();
        initializeComponents();
    }

    private void setUpScreen() {
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
    }

    private void initializeComponents() {
        this.handlingMainWindowEvents = new HandlingMainWindowEvents(this);
        this.panelNorthMainWindow = new PanelNorthMainWindow();
        this.panelSouthMainWindow = new PanelSouthMainWindow(this.handlingMainWindowEvents);
    }
    
    public HandlingMainWindowEvents getHandlingMainWindowEvents() {
        return this.handlingMainWindowEvents;
    }
    
    public PanelNorthMainWindow getPanelNorthMainWindow() {
        return this.panelNorthMainWindow;
    }
    
    public PanelSouthMainWindow getPanelSouthMainWindow() {
        return this.panelSouthMainWindow;
    }

    public static void main(String[] args) {
        MainWindow mainWindow = new MainWindow();
        mainWindow.setVisible(true);
    }
}
