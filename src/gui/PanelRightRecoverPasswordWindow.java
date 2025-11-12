package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;


public class PanelRightRecoverPasswordWindow extends JPanel {

    private StyledTextField inputUserName;
    private StyledTextField inputnewPassword;
    private StyledTextField inputConfirmNewPassword;
    private JLabel lblMessageError;
    private JButton btAccept;
    private JButton btBack;
    private LoginWindow loginWindow;

    public PanelRightRecoverPasswordWindow(LoginWindow loginWindow) {
        this.loginWindow = loginWindow;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(280, 400));
        setLayout(new GridLayout(8, 1, 5, 5));
        setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("RECUPERAR CONTRASEÑA");
        title.setHorizontalAlignment(SwingConstants.CENTER);

        this.inputUserName = new StyledTextField(Boolean.FALSE);
        this.inputnewPassword = new StyledTextField(Boolean.TRUE);
        this.inputConfirmNewPassword = new StyledTextField(Boolean.TRUE);
        this.lblMessageError = new JLabel();
        this.lblMessageError.setHorizontalAlignment(SwingConstants.CENTER);
        this.lblMessageError.setForeground(Color.RED);
        this.lblMessageError.setVisible(false);

        this.btAccept = new JButton("Aceptar");
        this.btAccept.setActionCommand(HandlingEventsLoginWindow.VALIDATE_FORGET_PASSWORD);
        this.btAccept.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

        this.btBack = new JButton("Volver");
        this.btBack.setActionCommand(HandlingEventsLoginWindow.GET_BACK);
        this.btBack.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

        this.add(title);
        this.add(new JLabel("Usuario a recuperar:"));
        this.add(this.inputUserName);
        this.add(new JLabel("Nueva contraseña:"));
        this.add(this.inputnewPassword);
        this.add(this.inputConfirmNewPassword);
        this.add(this.lblMessageError);
        JPanel panelButtons = new JPanel(new FlowLayout());
        panelButtons.add(btAccept);
        panelButtons.add(btBack);
        this.add(panelButtons);
    }

    public StyledTextField getInputUserName() { return inputUserName; }
    public StyledTextField getInputnewPassword() { return inputnewPassword; }
    public StyledTextField getInputConfirmNewPassword() { return inputConfirmNewPassword; }
    public JLabel getLblMessageError() { return lblMessageError; }
}
