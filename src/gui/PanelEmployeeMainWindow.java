package gui;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelEmployeeMainWindow extends JPanel {
    
    private JLabel lblTitle;
    private JLabel lblSpaces;
    private JButton btnAddEmployee;
    private JButton btnViewEmployees;
    private JButton btnEditEmployee;
    private JButton btnDeleteEmployee;
    private JButton btnGoBack;
    
    public PanelEmployeeMainWindow(EmployeeManagementWindow employeeWindow) {
        setLayout(new GridLayout(8, 1, 5, 5));
        setBackground(GUIUtils.getPrincipalcolor());
        
        lblTitle = new JLabel("Administrar Empleados");
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        lblTitle.setForeground(GUIUtils.getSecondaryColor());
        this.add(lblTitle);
        
        lblSpaces = new JLabel();
        this.add(lblSpaces);
        
        btnAddEmployee = new JButton("Agregar Empleado");
        btnAddEmployee.setActionCommand(HandlingEmployeeEventsMainWindow.ADD_EMPLOYEE);
        btnAddEmployee.addActionListener(employeeWindow.getHandlingEmployeeEventsMainWindow());
        this.add(btnAddEmployee);
        
        btnViewEmployees = new JButton("Ver Empleados");
        btnViewEmployees.setActionCommand(HandlingEmployeeEventsMainWindow.VIEW_EMPLOYEES);
        btnViewEmployees.addActionListener(employeeWindow.getHandlingEmployeeEventsMainWindow());
        this.add(btnViewEmployees);
        
        btnEditEmployee = new JButton("Editar Empleado");
        btnEditEmployee.setActionCommand(HandlingEmployeeEventsMainWindow.EDIT_EMPLOYEE);
        btnEditEmployee.addActionListener(employeeWindow.getHandlingEmployeeEventsMainWindow());
        this.add(btnEditEmployee);
        
        btnDeleteEmployee = new JButton("Eliminar Empleado");
        btnDeleteEmployee.setActionCommand(HandlingEmployeeEventsMainWindow.DELETE_EMPLOYEE);
        btnDeleteEmployee.addActionListener(employeeWindow.getHandlingEmployeeEventsMainWindow());
        this.add(btnDeleteEmployee);
        
        btnGoBack = new JButton("Volver");
        btnGoBack.setActionCommand(HandlingEmployeeEventsMainWindow.GO_BACK);
        btnGoBack.addActionListener(employeeWindow.getHandlingEmployeeEventsMainWindow());
        this.add(btnGoBack);
    }
    
    public JButton getBtnAddEmployee() {
        return btnAddEmployee;
    }
    
    public JButton getBtnViewEmployees() {
        return btnViewEmployees;
    }
    
    public JButton getBtnEditEmployee() {
        return btnEditEmployee;
    }
    
    public JButton getBtnDeleteEmployee() {
        return btnDeleteEmployee;
    }
    
    public JButton getBtnGoBack() {
        return btnGoBack;
    }
}
