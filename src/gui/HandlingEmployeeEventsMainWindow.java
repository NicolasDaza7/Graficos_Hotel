package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import controller.Control;

public class HandlingEmployeeEventsMainWindow implements ActionListener {
    
    public static final String ADD_EMPLOYEE = "ADD_EMPLOYEE";
    public static final String VIEW_EMPLOYEES = "VIEW_EMPLOYEES";
    public static final String EDIT_EMPLOYEE = "EDIT_EMPLOYEE";
    public static final String DELETE_EMPLOYEE = "DELETE_EMPLOYEE";
    public static final String GO_BACK = "GO_BACK";
    
    private final EmployeeManagementWindow employeeWindow;
    private final Control control;
    
    public HandlingEmployeeEventsMainWindow(EmployeeManagementWindow employeeWindow) {
        this.employeeWindow = employeeWindow;
        this.control = new Control();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
        case ADD_EMPLOYEE:
            addEmployee();
            break;
        case VIEW_EMPLOYEES:
            viewEmployees();
            break;
        case EDIT_EMPLOYEE:
            editEmployee();
            break;
        case DELETE_EMPLOYEE:
            deleteEmployee();
            break;
        case GO_BACK:
            goBack();
            break;
        }
    }
    
    private void addEmployee() {
        try {
            String id = javax.swing.JOptionPane.showInputDialog(null, "ID del empleado (dejar vacío para autogenerar):");
            if (id == null) return;
            String name = javax.swing.JOptionPane.showInputDialog(null, "Nombre del empleado:");
            if (name == null) return;
            String pass = javax.swing.JOptionPane.showInputDialog(null, "Contraseña:");
            if (pass == null) return;
            if (id.trim().isEmpty()) {
                // generate a new id based on existing
                int next = 1;
                for (model.Employee e : control.getAllEmployees()) {
                    if (e != null && e.getId() >= next) next = e.getId() + 1;
                }
                id = String.valueOf(next);
            }
            control.addEmployee(id, name, pass);
            JOptionPane.showMessageDialog(null, "Empleado agregado correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al agregar empleado: " + ex.getMessage());
        }
    }
    
    private void viewEmployees() {
        try {
            java.util.List<model.Employee> employees = control.getAllEmployees();
            if (employees == null || employees.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (model.Employee e : employees) {
                sb.append("ID: ").append(e.getId())
                  .append(" | Nombre: ").append(e.getName())
                  .append(" | Contraseña: ").append(e.getPassword())
                  .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al leer empleados: " + ex.getMessage());
        }
    }
    
    private void editEmployee() {
        try {
            String searchType = (String) JOptionPane.showInputDialog(null, 
                "¿Buscar empleado por:\n1. ID\n2. Nombre", 
                "Seleccionar criterio", 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                new Object[]{"ID", "Nombre"}, 
                "ID");
            
            if (searchType == null) return;
            
            java.util.List<model.Employee> employees = control.getAllEmployees();
            if (employees == null || employees.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
                return;
            }
            
            model.Employee foundEmployee = null;
            
            if ("ID".equals(searchType)) {
                String idInput = JOptionPane.showInputDialog(null, "Ingresa el ID del empleado:");
                if (idInput == null || idInput.trim().isEmpty()) return;
                int id = Integer.parseInt(idInput);
                for (model.Employee e : employees) {
                    if (e.getId() == id) {
                        foundEmployee = e;
                        break;
                    }
                }
            } else {
                String nameInput = JOptionPane.showInputDialog(null, "Ingresa el nombre del empleado:");
                if (nameInput == null || nameInput.trim().isEmpty()) return;
                for (model.Employee e : employees) {
                    if (e.getName().equalsIgnoreCase(nameInput)) {
                        foundEmployee = e;
                        break;
                    }
                }
            }
            
            if (foundEmployee == null) {
                JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Empleado encontrado:\nID: " + foundEmployee.getId() + "\nNombre: " + foundEmployee.getName());
            
            String newPassword = JOptionPane.showInputDialog(null, "Nueva contraseña:");
            if (newPassword == null || newPassword.trim().isEmpty()) return;
            String confirmPassword = JOptionPane.showInputDialog(null, "Confirmar contraseña:");
            if (confirmPassword == null) return;
            
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden.");
                return;
            }
            
            foundEmployee.setPassword(newPassword);
            control.updateEmployee(String.valueOf(foundEmployee.getId()), foundEmployee.getName(), newPassword);
            JOptionPane.showMessageDialog(null, "Contraseña actualizada correctamente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID debe ser un número.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al editar empleado: " + ex.getMessage());
        }
    }
    
    private void deleteEmployee() {
        String id = javax.swing.JOptionPane.showInputDialog(null, "ID del empleado a eliminar:");
        if (id == null || id.trim().isEmpty()) return;
        int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar al empleado " + id + "?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm != javax.swing.JOptionPane.YES_OPTION) return;
        try {
            control.deleteEmployee(id);
            JOptionPane.showMessageDialog(null, "Empleado eliminado (si existía) y persistido.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar empleado: " + ex.getMessage());
        }
    }
    
    private void goBack() {
        employeeWindow.dispose();
    }
    
    public EmployeeManagementWindow getEmployeeWindow() {
        return employeeWindow;
    }
}
