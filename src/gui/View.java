// package gui;

// import java.util.Scanner;
// import java.util.List;
// import controller.Control;
// import model.Employee;

// public class View {

//     private Scanner sc;
//     private Control control;
//     private Employee loggedEmployee;

//     public View() {
//         this.sc = new Scanner(System.in);
//         this.control = new Control();
//         this.loggedEmployee = null;
//     }

//     public void start() {
//         // Login rápido antes de mostrar el menú
//         if (!login()) {
//             System.out.println("No se pudo iniciar sesión. Saliendo");
//             return;
//         }

//         boolean exit = false;
//         while (!exit) {
//             System.out.println("MENU PRINCIPAL");
//             System.out.println("1. Habitaciones");
//             System.out.println("2. Reservas");
//             System.out.println("3. Empleados");
//             System.out.println("4. Salir");
//             String option = sc.nextLine();

//             switch (option) {
//                 case "1":
//                     menuRooms();
//                     break;
//                 case "2":
//                     menuReservations();
//                     break;
//                 case "3":
//                     menuEmployees();
//                     break;
//                 case "4":
//                     exit = true;
//                     break;
//             }
//         }
//     }

//     private boolean login() {
//         System.out.println("== Login rápido ==");
//         int attempts = 3;
//         List<Employee> employees = control.getAllEmployees();

//         while (attempts > 0) {
//             System.out.print("Usuario (nombre o id) (o 'exit' para salir): (Nicolas, 1)  ");
//             String user = sc.nextLine();
//             if (user.equalsIgnoreCase("exit")) {
//                 return false;
//             }
//             System.out.print("Contraseña: ");
//             String pass = sc.nextLine();

//             if (employees != null) {
//                 for (Employee e : employees) {
//                     if (e == null) continue;
//                     String idStr = String.valueOf(e.getId());
//                     if (user.equalsIgnoreCase(e.getName()) || user.equals(idStr)) {
//                         if (pass.equals(e.getPassword())) {
//                             System.out.println("Login correcto. Bienvenido " + e.getName());
//                             this.loggedEmployee = e;
//                             return true;
//                         }
//                     }
//                 }
//             }

//             attempts--;
//             System.out.println("Credenciales inválidas. Intentos restantes: " + attempts);
//         }

//         System.out.println("Demasiados intentos fallidos.");
//         return false;
//     }

//     private void menuRooms() {
//         System.out.println("MENU HABITACIONES");
//         System.out.println("1. Agregar Habitación");
//         System.out.println("2. Mostrar Habitaciones");
//         System.out.println("3. Actualizar Habitación");
//         String option = sc.nextLine();

//         if (option.equals("1")) {
//             System.out.println("Numero de Habitación:");
//             String number = sc.nextLine();
//             System.out.println("Tipo:");
//             String type = sc.nextLine();
//             System.out.println("Estado:");
//             String state = sc.nextLine();
//             String empName = (loggedEmployee != null) ? loggedEmployee.getName() : "";
//             System.out.println("Empleado Encargado: " + empName);
//             control.addRoom(number, type, state, empName);
//         }
//         if (option.equals("2")) {
//             List<model.Room> rooms = control.getAllRooms();
//             if (rooms == null || rooms.isEmpty()) {
//                 System.out.println("No hay habitaciones registradas.");
//             } else {
//                 System.out.println("Habitaciones registradas:");
//                 for (model.Room room : rooms) {
//                     System.out.println(room);
//                 }
//             }
//         }
//         if (option.equals("3")) {
//             System.out.println("Numero de Habitación:");
//             String number = sc.nextLine();
//             System.out.println("Nuevo Tipo:");
//             String type = sc.nextLine();
//             System.out.println("Nuevo Estado:");
//             String state = sc.nextLine();
//             String empName = (loggedEmployee != null) ? loggedEmployee.getName() : "";
//             System.out.println("Nuevo Empleado Encargado: " + empName);
//             control.updateRoom(number, type, state, empName);
//         }
//     }

//     private void menuReservations() {
//         System.out.println("MENU RESERVAS");
//         System.out.println("1. Agregar Reserva");
//         System.out.println("2. Mostrar Reservas");
//         System.out.println("3. Eliminar Reserva");
//         String option = sc.nextLine();

//         if (option.equals("1")) {
//             System.out.println("Fecha Entrada (YYYY-MM-DDTHH:MM):");
//             String entry = sc.nextLine();
//             System.out.println("Fecha Salida (YYYY-MM-DDTHH:MM):");
//             String exit = sc.nextLine();
//             System.out.println("Nombre Cliente:");
//             String name = sc.nextLine();
//             System.out.println("Numero Habitación:");
//             String room = sc.nextLine();
//             control.addReservation(entry, exit, name, room);
//         }
//         if (option.equals("2")) {
//             List<model.ReservationHotel> reservations = control.getAllReservations();
//             if ( reservations == null || reservations.isEmpty()) {
//                 System.out.println("No hay reservas registradas.");
//             } else {
//                 System.out.println("Reservas registradas:");
//                 for (model.ReservationHotel res : reservations) {
//                     System.out.println(res);
//                 }
//             }
//         }
//         if (option.equals("3")) {
//             System.out.println("Código Reserva:");
//             String code = sc.nextLine();
//             control.deleteReservation(code);
//         }
//     }

//     private void menuEmployees() {
//         System.out.println("MENU EMPLEADOS");
//         System.out.println("1. Agregar Empleado");
//         System.out.println("2. Mostrar Empleados");
//         String option = sc.nextLine();

//         if (option.equals("1")) {
//             System.out.println("Id:");
//             String id = sc.nextLine();
//             System.out.println("Nombre:");
//             String name = sc.nextLine();
//             System.out.println("Contraseña:");
//             String pass = sc.nextLine();
//             control.addEmployee(id, name, pass);
//         }
//         if (option.equals("2")) {
//             List<model.Employee> employees = control.getAllEmployees();
//             if (employees == null || employees.isEmpty()) {
//                 System.out.println("No hay empleados registrados.");
//             } else {
//                 for (model.Employee emp : employees) {
//                     System.out.println(emp);
//                 }
//             }
            
//         }
//     }
// }
