package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

// import controller.Control;

public class PanelRightLoginWindow extends JPanel {

    // private Control control;
    private JLabel lblTitle;
	private JLabel lblUserName;
	private StyledTextField inputUserName;
	private JLabel lblPassword;
	private StyledTextField inputPassword;
	private JButton btforgetPassword;
	private JButton buttonLogin;
	private JButton buttonRegister;
	private JLabel lbMessageError1;
	private LoginWindow loginWindow;

	public PanelRightLoginWindow(LoginWindow loginWindow) {
		this.loginWindow = loginWindow;
		// this.control = new Control();

		setBackground(Color.getColor("#E3E4FA"));
		setPreferredSize(new Dimension(280, 70));
		setLayout(new GridLayout(12, 1));
		setBorder(new EmptyBorder(0,15,0,15));

		this.lblTitle = new JLabel("USER LOGIN");
		this.lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		this.lblUserName = new JLabel("Nombre de usuario:");
		this.inputUserName = new StyledTextField(Boolean.FALSE);
		this.lblPassword = new JLabel("Contraseña:");
		this.inputPassword = new StyledTextField(Boolean.TRUE);
		this.btforgetPassword = new JButton("Olvido su contraseña");
		this.btforgetPassword.setBorderPainted(false);
		this.btforgetPassword.setContentAreaFilled(false);

		this.btforgetPassword.setActionCommand(HandlingEventsLoginWindow.FORGET_PASSWORD);
		this.btforgetPassword.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());
		this.btforgetPassword.setHorizontalAlignment(SwingConstants.RIGHT);
		this.buttonLogin = new JButton("Aceptar");
		this.buttonLogin.setBackground(GUIUtils.getPrincipalcolor());
		this.buttonLogin.setForeground(Color.WHITE);
		this.buttonLogin.setFocusable(false);
		this.buttonLogin.setBorder(new LineBorder(GUIUtils.getPrincipalcolor()));
		this.buttonLogin.setActionCommand(HandlingEventsLoginWindow.VALIDATE_LOGIN);
		this.buttonLogin.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

		this.buttonRegister = new JButton("Crea tu cuenta");
		this.buttonRegister.setBorderPainted(false);
		this.buttonRegister.setContentAreaFilled(false);
		this.buttonRegister.setActionCommand(HandlingEventsLoginWindow.CREATE_ACCOUNT);
		this.buttonRegister.addActionListener(this.loginWindow.getHandlingEventsLoginWindow());

		this.lbMessageError1 = new JLabel();
		this.lbMessageError1.setForeground(Color.RED);
		this.lbMessageError1.setHorizontalAlignment(SwingConstants.CENTER);
		this.lbMessageError1.setVisible(false);

	        JPanel panelSeparator1 = new JPanel();
	        panelSeparator1.setBackground(Color.WHITE);
	        JPanel panelSeparator2 = new JPanel();
	        panelSeparator2.setBackground(Color.WHITE);
	        JPanel panelSeparator3 = new JPanel();
	        panelSeparator3.setBackground(Color.WHITE);
	        JPanel panelSeparator4 = new JPanel();
	        panelSeparator4.setBackground(Color.WHITE);
	        JPanel panelSeparator5 = new JPanel();
	        panelSeparator5.setBackground(Color.WHITE);

	        this.add(lblTitle);
	        //this.add(panelSeparator1);
	        this.add(lblUserName);
	        this.add(inputUserName);
	        this.add(panelSeparator2);
	        this.add(lblPassword);
	        this.add(inputPassword);
	        //this.add(panelSeparator3);
	        this.add(btforgetPassword);
	        this.add(panelSeparator4);
	        this.add(buttonLogin);
	        //this.add(panelSeparator5);
	        this.add(lbMessageError1);
	        this.add(panelSeparator5);
	        this.add(buttonRegister);

	    }
	// getters for handler
	public StyledTextField getInputUserName() {
		return this.inputUserName;
	}

	public StyledTextField getInputPassword() {
		return this.inputPassword;
	}

	public JLabel getLblMessageError1() {
		return this.lbMessageError1;
	}

}
