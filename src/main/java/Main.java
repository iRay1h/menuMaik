import java.util.Scanner;

import model.Usuarios;
import repository.UsuariosRepository;

public class Main {
    public static void main(String[] args) {
        /* Creamos el scanner */
        Scanner scanner = new Scanner(System.in);

        int menu = 0;

        while (menu!=6) {

            System.out.println(
                    "Que desea hacer? \n 1. Crear usuario \n 2. lista de usuarios \n 3. Buscar por nombre \n 4. Actualizar usuario \n 5. Eliminar usuario \n 6. Cerrar Menu");

            menu = scanner.nextInt();
            UsuariosRepository usuariosRepository = new UsuariosRepository();

            switch (menu) {
                case 1:
                    /* Instanciamos nuestra clase */
                    scanner.nextLine();
                    System.out.print("Ingrese el nombre del usuario: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese la edad del usuario: ");
                    Long edad = scanner.nextLong();

                    /* Creamos un usuario nuevo con los datos solicitados previamente */
                    Usuarios usuario = new Usuarios(nombre, edad);

                    /* LLamamos nuestro metodo insertar usuario pasandole el usuario nuevo creado */
                    usuariosRepository.insertarUsuario(usuario);
                    break;

                /* -------------------------------------------------------------- */

                case 2:

                    scanner.nextLine();
                    System.out.println("Lista de usuarios");

                    /* Recorremos la lista de usuarios retornada de nuestro repository */
                    for (Usuarios usuarios : usuariosRepository.listarUsuarios()) {
                        /* Imprimimos nuestra lista de usuario concatenando en llave valor */
                        System.out.println("id " + usuarios.getId() + "\n" +
                                "nombre " + usuarios.getNombre() + "\n" +
                                "edad " + usuarios.getEdad());
                    }

                    scanner.nextLine();

                    break;

                case 3:

                    scanner.nextLine();
                    // Buscar usuario por nombre
                    System.out.print("Ingrese el nombre del usuario: ");
                    String nombreBuscado = scanner.nextLine();
                    Usuarios nombreEncontrado = usuariosRepository.BuscarUsuario(nombreBuscado.toLowerCase());

                    if (nombreEncontrado != null) {
                        System.out.println("Usuario encontrado: id: " + nombreEncontrado.getId()
                                + ", nombre: " + nombreEncontrado.getNombre()
                                + ", edad: " + nombreEncontrado.getEdad());
                    }

                    break;

                case 4:
                    scanner.nextLine();
                    // Actualizar usuario
                    System.out.println("Ingrese el nombre del Usuario que quiere Actualizar");
                    String nombre2 = scanner.next();
                    Usuarios UsuarioActualizado = usuariosRepository.BuscarUsuario(nombre2);

                    if (UsuarioActualizado != null) {

                        System.out.println("Ingrese nueva edad");
                        Long Edad = scanner.nextLong();
                        UsuarioActualizado.getNombre();
                        UsuarioActualizado.setEdad(Edad);

                        boolean Actualizado = UsuariosRepository.actualizarUsuario(UsuarioActualizado);

                        if (UsuarioActualizado != null) {
                            System.out.println("Usuario actualizado: id: " + UsuarioActualizado.getId()
                                    + ", nombre: " + UsuarioActualizado.getNombre()
                                    + ", edad: " + UsuarioActualizado.getEdad());
                        }

                    }

                    break;
                case 5:

                    scanner.nextLine();

                    /* Eliminar usuario */

                    System.out.println("Imgrese el id del usuario que deseas eliminar ");
                    long id = scanner.nextLong();

                    Usuarios UsuarioEliminado = usuariosRepository.EliminarUsuario(id);

                    break;

                default:
                    break;
            }
        }
    }
}