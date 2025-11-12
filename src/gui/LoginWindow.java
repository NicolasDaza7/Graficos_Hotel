package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class LoginWindow extends JFrame {

    private PanelLeftLoginWindow panelLeftLoginWindow;
    private PanelRightLoginWindow panelRightLoginWindow;
    private HandlingEventsLoginWindow handlingEventsLoginWindow;
    private PanelRightRegisterWindow panelRightRegisterWindow;
    private PanelRightRecoverPasswordWindow panelRightRecoverPasswordWindow;

    public LoginWindow() {
        this.initComponents();
        this.addComponents();
    }

    public void initComponents() {
        RegisterScreeen();
        initializeComponents();
    }

    public void addComponents(){
        this.add(panelLeftLoginWindow, BorderLayout.WEST);
        this.add(panelRightLoginWindow, BorderLayout.EAST);
    }
    
    public void RegisterScreeen(){
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
    }

    public void initializeComponents(){
        //Primero crea el controlador para que los paneles puedan adjuntarle detectores de eventos.
        this.handlingEventsLoginWindow = new HandlingEventsLoginWindow(this);
        this.panelLeftLoginWindow = new PanelLeftLoginWindow();
        this.panelRightLoginWindow = new PanelRightLoginWindow(this);
        this.panelRightRegisterWindow = new PanelRightRegisterWindow(this);
        this.panelRightRecoverPasswordWindow = new PanelRightRecoverPasswordWindow(this);
    }

    public HandlingEventsLoginWindow getHandlingEventsLoginWindow() {
        return this.handlingEventsLoginWindow;
    }

    public PanelRightLoginWindow getPanelRightLoginWindow() {
        return this.panelRightLoginWindow;
    }

    public PanelLeftLoginWindow getPanelLeftLoginWindow() {
        return this.panelLeftLoginWindow;
    }

    public PanelRightRegisterWindow getPanelRightRegisterWindow() {
        return this.panelRightRegisterWindow;
    }

    public PanelRightRecoverPasswordWindow getPanelRightRecoverPasswordWindow() {
        return this.panelRightRecoverPasswordWindow;
    }

    public static void main(String[] args) {
        LoginWindow loginWindow = new LoginWindow();
        loginWindow.setVisible(true);
    }
}
