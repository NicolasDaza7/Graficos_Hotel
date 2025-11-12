package gui;

import java.awt.BorderLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import model.*;
import persistence.PersistenceEmployee;
import controller.Control;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class HandlingEventsLoginWindow implements ActionListener {
    
	// Constantes para los comandos
	public static final String VALIDATE_LOGIN = "VALIDATE_LOGIN";
	public static final String FORGET_PASSWORD = "FORGET_PASSWORD";
	public static final String CREATE_ACCOUNT = "CREATE_ACCOUNT";
	public static final String VALIDATE_SIGNUP = "VALIDATE_SIGNUP";
	public static final String VALIDATE_FORGET_PASSWORD = "VALIDATE_FORGET_PASSWORD";
	public static final String GET_BACK = "GET_BACK";

	private final LoginWindow loginWindow;
	private final PersistenceEmployee persistenceEmployee;
	private final Control control;

	public HandlingEventsLoginWindow(LoginWindow loginWindow) {
		this.loginWindow = loginWindow;
		this.persistenceEmployee = new PersistenceEmployee();
		this.control = new Control();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
		case VALIDATE_LOGIN:
			validateLogin();
			break;
		case FORGET_PASSWORD:
			showPanelForgetPassword();
			break;
		case CREATE_ACCOUNT:
			showPanelSignUp();
			break;
		case VALIDATE_SIGNUP:
			validateRegister();
			break;
		case VALIDATE_FORGET_PASSWORD:
			validateForgetPassword();
			break;
		case GET_BACK:
			showPanelLogin();
			break;
		}
	}

	/**
	 * Valida las credenciales de inicio de sesión
	 */
	private void validateLogin() {
		String username = loginWindow.getPanelRightLoginWindow().getInputUserName().getTextValue();
		String password = loginWindow.getPanelRightLoginWindow().getInputPassword().getTextValue();

		if (username.isEmpty() || password.isEmpty()) {
			showError(loginWindow.getPanelRightLoginWindow().getLblMessageError1(),
					"Por favor complete todos los campos.");
			return;
		}

		List<Employee> employees = control.getAllEmployees();
		if (employees == null || employees.isEmpty()) {
			showError(loginWindow.getPanelRightLoginWindow().getLblMessageError1(),
					"No hay empleados registrados.");
			return;
		}

		// Primero intentar por nombre usando búsqueda binaria (ordenar por nombre)
		List<Employee> byName = new ArrayList<>(employees);
		Collections.sort(byName, Comparator.comparing(e -> e.getName().toLowerCase()));
		Employee found = binarySearchByName(byName, username);

		// Si no se encuentra por nombre, y el username es numérico, buscar por id
		if (found == null) {
			try {
				int id = Integer.parseInt(username);
				List<Employee> byId = new ArrayList<>(employees);
				Collections.sort(byId, Comparator.comparingInt(Employee::getId));
				found = binarySearchById(byId, id);
			} catch (NumberFormatException ex) {
				// no es numérico -> no buscar por id
			}
		}

		if (found != null && password.equals(found.getPassword())) {
			// login exitoso
			AccountSession.setUserName(found.getName());
			AccountSession.setPasswordUser(found.getPassword());
			JOptionPane.showMessageDialog(null, "Login correcto. Bienvenido " + found.getName());
			// Abrir MainWindow y cerrar LoginWindow
			MainWindow mainWindow = new MainWindow();
			mainWindow.setVisible(true);
			loginWindow.dispose();
		} else {
			showError(loginWindow.getPanelRightLoginWindow().getLblMessageError1(),
					"El usuario no se encuentra registrado, o la contraseña no es correcta.");
		}
	}

	private Employee binarySearchByName(List<Employee> list, String name) {
		int low = 0, high = list.size() - 1;
		String needle = name.toLowerCase();
		while (low <= high) {
			int mid = (low + high) / 2;
			String midName = list.get(mid).getName().toLowerCase();
			int cmp = midName.compareTo(needle);
			if (cmp == 0) return list.get(mid);
			if (cmp < 0) low = mid + 1; else high = mid - 1;
		}
		return null;
	}

	private Employee binarySearchById(List<Employee> list, int id) {
		int low = 0, high = list.size() - 1;
		while (low <= high) {
			int mid = (low + high) / 2;
			int midId = list.get(mid).getId();
			if (midId == id) return list.get(mid);
			if (midId < id) low = mid + 1; else high = mid - 1;
		}
		return null;
	}

	/**
	 * Valida el registro de un nuevo usuario
	 */
	private void validateRegister() {
		String username = this.loginWindow.getPanelRightRegisterWindow().getInputUserName().getTextValue();
		String password = this.loginWindow.getPanelRightRegisterWindow().getInputPassword().getTextValue();
		String confirmPassword = loginWindow.getPanelRightRegisterWindow().getInputConfirmPassword().getTextValue();

		if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
			showError(this.loginWindow.getPanelRightRegisterWindow().getLblMessageError(),
					"Por favor complete todos los campos.");
			return;
		}

		if (!password.equals(confirmPassword)) {
			showError(this.loginWindow.getPanelRightRegisterWindow().getLblMessageError(), "La contraseña no coincide.");
			return;
		}


		if (this.persistenceEmployee.findUserByUsername(username)) {
			showError(this.loginWindow.getPanelRightRegisterWindow().getLblMessageError(),
					"El usuario ya se encuentra registrado.");
			return;
		}

		// crear nuevo empleado y persistir a traves del controlador (que delega a PersistenceEmployee)
		int nextId = 1;
		for (Employee e : control.getAllEmployees()) {
			if (e != null && e.getId() >= nextId) nextId = e.getId() + 1;
		}
		control.addEmployee(String.valueOf(nextId), username, password);
		AccountSession.setUserName(username);
		AccountSession.setPasswordUser(password);
		JOptionPane.showMessageDialog(null, "Registro exitoso. Bienvenido " + username);
		// Abrir MainWindow y cerrar LoginWindow
		MainWindow mainWindow = new MainWindow();
		mainWindow.setVisible(true);
		loginWindow.dispose();
	}

	/**
	 * Valida la nueva contraseña
	 */

	private void validateForgetPassword() {
		String username = this.loginWindow.getPanelRightRecoverPasswordWindow().getInputUserName().getTextValue();
		String newPassword = this.loginWindow.getPanelRightRecoverPasswordWindow().getInputnewPassword().getTextValue();
		String confirmNewPassword = loginWindow.getPanelRightRecoverPasswordWindow().getInputConfirmNewPassword()
				.getTextValue();

		if (username.isEmpty() || newPassword.isEmpty() || confirmNewPassword.isEmpty()) {
			showError(this.loginWindow.getPanelRightRecoverPasswordWindow().getLblMessageError(),
					"Por favor complete todos los campos.");
			return;
		}

		if (!newPassword.equals(confirmNewPassword)) {
			showError(this.loginWindow.getPanelRightRegisterWindow().getLblMessageError(), "La contraseña no coincide.");
			return;
		}

		if (this.persistenceEmployee.findUserByUsername(username)) {
			// cambiar la contraseña y persistir
			boolean updated = this.persistenceEmployee.updateEmployeePassword(username, newPassword);
			if (updated) {
				Window ventana = SwingUtilities.getWindowAncestor(this.loginWindow.getPanelRightRecoverPasswordWindow());
				if (ventana != null) ventana.setVisible(false);
				AccountSession.setUserName(username);
				AccountSession.setPasswordUser(newPassword);
				JOptionPane.showMessageDialog(null, "Contraseña actualizada exitosamente.");
			} else {
				showError(this.loginWindow.getPanelRightRecoverPasswordWindow().getLblMessageError(),
					"No se pudo actualizar la contraseña.");
			}
		} else {
			showError(this.loginWindow.getPanelRightRecoverPasswordWindow().getLblMessageError(),
					"El usuario no se encuentra registrado.");
		}

	}

	/**
	 * Muestra el panel de inicio de sesión
	 */
	private void showPanelLogin() {
		clearSignUpPanel();
		clearRecoverPasswordPanel();
		this.loginWindow.getPanelRightRecoverPasswordWindow().setVisible(false);
		this.loginWindow.getPanelRightRegisterWindow().setVisible(false);
		this.loginWindow.getPanelRightLoginWindow().setVisible(true);
	}

	/**
	 * Muestra el panel de registro
	 */
	private void showPanelSignUp() {
		clearLoginPanel();
		this.loginWindow.getPanelRightLoginWindow().setVisible(false);
		this.loginWindow.add(loginWindow.getPanelRightRegisterWindow(), BorderLayout.EAST);
		this.loginWindow.getPanelRightRegisterWindow().setVisible(true);
	}

	/**
	 * Muestra el panel de recuperar contraseña
	 */
	private void showPanelForgetPassword() {
		clearLoginPanel();
		this.loginWindow.getPanelRightLoginWindow().setVisible(false);
		this.loginWindow.add(this.loginWindow.getPanelRightRecoverPasswordWindow(), BorderLayout.EAST);
		this.loginWindow.getPanelRightRecoverPasswordWindow().setVisible(true);
	}

	/**
	 * Limpia el panel de login
	 */
	private void clearLoginPanel() {
		loginWindow.getPanelRightLoginWindow().getInputUserName().setText("");
		loginWindow.getPanelRightLoginWindow().getInputPassword().setText("");
		loginWindow.getPanelRightLoginWindow().getLblMessageError1().setVisible(false);
	}

	/**
	 * Limpia el panel de registro
	 */
	private void clearSignUpPanel() {
		loginWindow.getPanelRightRegisterWindow().getInputUserName().setText("");
		loginWindow.getPanelRightRegisterWindow().getInputPassword().setText("");
		loginWindow.getPanelRightRegisterWindow().getInputConfirmPassword().setText("");
		loginWindow.getPanelRightRegisterWindow().getLblMessageError().setVisible(false);
	}

	/**
	 * Limpia el panel de recuperar contraseña
	 */
	private void clearRecoverPasswordPanel() {
		loginWindow.getPanelRightRecoverPasswordWindow().getInputUserName().setText("");
		loginWindow.getPanelRightRecoverPasswordWindow().getInputnewPassword().setText("");
		loginWindow.getPanelRightRecoverPasswordWindow().getInputConfirmNewPassword().setText("");
		loginWindow.getPanelRightRecoverPasswordWindow().getLblMessageError().setVisible(false);
	}

	/**
	 * Método auxiliar para mostrar mensajes de error
	 */
	private void showError(JLabel label, String message) {
		label.setText(message);
		label.setVisible(true);
	}
    public LoginWindow getLoginWindow() {
        return loginWindow;
    }
}
