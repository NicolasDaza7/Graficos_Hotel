package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class PanelRightRegisterWindow extends JPanel {

    private StyledTextField inputUserName;
    private StyledTextField inputPassword;
    private StyledTextField inputConfirmPassword;
    private JLabel lblMessageError;
    private JButton btAccept;
    private JButton btBack;
    private LoginWindow loginWindow;

    public PanelRightRegisterWindow(LoginWindow loginWindow) {
        this.loginWindow = loginWindow;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(280, 400));
        setLayout(new GridLayout(8, 1, 5, 5));
        setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("CREAR CUENTA");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        this.inputUserName = new StyledTextField(Boolean.FALSE);
        this.inputPassword = new StyledTextField(Boolean.TRUE);
        this.inputConfirmPassword = new StyledTextField(Boolean.TRUE);
        this.lblMessageError = new JLabel();
        this.lblMessageError.setHorizontalAlignment(SwingConstants.CENTER);
        this.lblMessageError.setForeground(Color.RED);
        this.lblMessageError.setVisible(false);

        this.btAccept = new JButton("Aceptar");
        this.btAccept.setActionCommand(HandlingEventsLoginWindow.VALIDATE_SIGNUP);
        this.btAccept.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

        this.btBack = new JButton("Volver");
        this.btBack.setActionCommand(HandlingEventsLoginWindow.GET_BACK);
        this.btBack.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

        this.add(title);
        this.add(new JLabel("Nombre de usuario:"));
        this.add(this.inputUserName);
        this.add(new JLabel("Contraseña:"));
        this.add(this.inputPassword);
        this.add(this.inputConfirmPassword);
        this.add(this.lblMessageError);
        JPanel panelButtons = new JPanel();
        panelButtons.add(btAccept);
        panelButtons.add(btBack);
        this.add(panelButtons);
    }

    public StyledTextField getInputUserName() { return inputUserName; }
    public StyledTextField getInputPassword() { return inputPassword; }
    public StyledTextField getInputConfirmPassword() { return inputConfirmPassword; }
    public JLabel getLblMessageError() { return lblMessageError; }
}
