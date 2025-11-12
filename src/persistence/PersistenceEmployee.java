package persistence;

import java.util.ArrayList;
import java.util.List;

import model.Employee;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import config.Config;

public class PersistenceEmployee {
    private Config config;
    private List<Employee> listEmployees;

    public PersistenceEmployee() {
		this.listEmployees = new ArrayList<>();
		this.config = Config.getInstance();
		// try load existing serialized employees; if not present or empty, create default
		try {
			this.loadFileSerializate();
		} catch (Exception e) {
			// ignored - loadFileSerializate prints stack in case of IO issues
		}
		if (this.listEmployees == null || this.listEmployees.isEmpty()) {
			// create default user as requested
			this.listEmployees = new ArrayList<>();
			this.listEmployees.add(new Employee(1, "Nicolas", "1234"));
			this.dumpFileSerializate();
		}
    }

	// Public helper: check username/password
	public boolean findUserByUsernamePassword(String username, String password) {
		if (this.listEmployees == null) return false;
		for (Employee e : this.listEmployees) {
			if (e == null) continue;
			if (e.getName().equals(username) && e.getPassword().equals(password)) {
				return true;
			}
		}
		return false;
	}

	// Public helper: check username existence
	public boolean findUserByUsername(String username) {
		if (this.listEmployees == null) return false;
		for (Employee e : this.listEmployees) {
			if (e == null) continue;
			if (e.getName().equals(username)) {
				return true;
			}
		}
		return false;
	}

	// Public helper: update password for a given username and persist change
	public boolean updateEmployeePassword(String username, String newPassword) {
		if (this.listEmployees == null) return false;
		for (Employee e : this.listEmployees) {
			if (e == null) continue;
			if (e.getName().equals(username)) {
				e.setPassword(newPassword);
				this.dumpFileSerializate();
				return true;
			}
		}
		return false;
	}

    /** Volcado de informacion tipo SER. */
	private void dumpFileSerializate() {
		try (FileOutputStream fileOut = new FileOutputStream(this.config.getPathFiles().concat(config.getNameFileSER()));
				ObjectOutput out = new ObjectOutputStream(fileOut)) {
			out.writeObject(this.listEmployees);
		} catch (IOException i) {
			i.printStackTrace();
		}

	}

    /** Cargue de informacion tipo Ser. */
	@SuppressWarnings("unchecked")
	private void loadFileSerializate() {
		try (FileInputStream fileIn = new FileInputStream(
				this.config.getPathFiles().concat(this.config.getNameFileSER()));
				ObjectInputStream in = new ObjectInputStream(fileIn)) {
			this.listEmployees = (List<Employee>) in.readObject();
		} catch (IOException i) {
			i.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

    // Metodo para agregar un nuevo empleado
    public Boolean addEmployee(Employee employee) {
        this.listEmployees.add(employee);
        this.dumpFileSerializate();
        return Boolean.TRUE;
    }

	// Metodo para eliminar un empleado por id
	public Boolean deleteEmployeeById(int id) {
		Employee toRemove = null;
		for (Employee e : this.listEmployees) {
			if (e.getId() == id) {
				toRemove = e;
				break;
			}
		}
		if (toRemove != null) {
			this.listEmployees.remove(toRemove);
			this.dumpFileSerializate();
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

	// Metodo para eliminar un empleado por nombre
	public Boolean deleteEmployeeByName(String name) {
		Employee toRemove = null;
		for (Employee e : this.listEmployees) {
			if (e.getName().equals(name)) {
				toRemove = e;
				break;
			}
		}
		if (toRemove != null) {
			this.listEmployees.remove(toRemove);
			this.dumpFileSerializate();
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

	// Metodo para actualizar un empleado
	public Boolean updateEmployee(Employee employee) {
		for (Employee e : this.listEmployees) {
			if (e.getId() == employee.getId()) {
				e.setName(employee.getName());
				e.setPassword(employee.getPassword());
				this.dumpFileSerializate();
				return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}

    // Metodos get y set de la lista de empleados
    public List<Employee> getAllEmployees() {
        return this.listEmployees;
    }
    public void setAllEmployees(List<Employee> listEmployees) {
        this.listEmployees = listEmployees;
    }
}
