import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TareaDAO tareaDAO = new TareaDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- MENÚ TAREAS ---");
            System.out.println("1. Insertar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Actualizar tarea");
            System.out.println("4. Eliminar tarea");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(scanner.nextLine());

            try {
                switch (opcion) {
                    case 1 -> insertarTarea();
                    case 2 -> listarTareas();
                    case 3 -> actualizarTarea();
                    case 4 -> eliminarTarea();
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }

        } while (opcion != 0);
    }

    private static void insertarTarea() throws SQLException {
        System.out.print("Id usuario: ");
        int idUsuario = Integer.parseInt(scanner.nextLine());
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        System.out.print("Fecha creación (YYYY-MM-DD): ");
        String fecha = scanner.nextLine();

        Tarea t = new Tarea(idUsuario, descripcion, estado, fecha);
        tareaDAO.insertar(t);
        System.out.println("Tarea insertada correctamente.");
    }

    private static void listarTareas() throws SQLException {
        List<Tarea> lista = tareaDAO.listar();
        for (Tarea t : lista) {
            System.out.println(
                t.getIdTareas() + " | " +
                t.getIdUsuario() + " | " +
                t.getDescripcion() + " | " +
                t.getEstado() + " | " +
                t.getFechaCreacion()
            );
        }
    }

    private static void actualizarTarea() throws SQLException {
        System.out.print("Id de la tarea a actualizar: ");
        int idTarea = Integer.parseInt(scanner.nextLine());
        System.out.print("Nueva descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Nuevo estado: ");
        String estado = scanner.nextLine();
        System.out.print("Nueva fecha creación (YYYY-MM-DD): ");
        String fecha = scanner.nextLine();

        Tarea t = new Tarea();
        t.setIdTareas(idTarea);
        t.setDescripcion(descripcion);
        t.setEstado(estado);
        t.setFechaCreacion(fecha);

        tareaDAO.actualizar(t);
        System.out.println("Tarea actualizada correctamente.");
    }

    private static void eliminarTarea() throws SQLException {
        System.out.print("Id de la tarea a eliminar: ");
        int idTarea = Integer.parseInt(scanner.nextLine());
        tareaDAO.eliminar(idTarea);
        System.out.println("Tarea eliminada correctamente.");
    }
}
