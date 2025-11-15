package main.java.repository;

import java.util.Scanner;

import main.java.model.Usuarios;
    

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuariosRepository usuariosRepository = new UsuariosRepository();
        int opcion;

        do {
            System.out.println("\nCRUD USUARIOS");
            System.out.println("1. Crear usuario");
            System.out.println("2. Lista de los usuarios");
            System.out.println("3. Consultar usuario por ID");
            System.out.println("4. Editar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del usuario: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese la edad del usuario: ");
                    Long edad = scanner.nextLong();
                    scanner.nextLine(); 
                    
                    Usuarios usuario = new Usuarios(nombre, edad);
                    usuariosRepository.insertarUsuario(usuario);
                    break;
                    
                case 2:
                    System.out.println("\nLista de usuarios:");
                    for (Usuarios usuarios : usuariosRepository.listarUsurios()) {
                        System.out.println("ID: " + usuarios.getId() + 
                            " | Nombre: " + usuarios.getNombre() + 
                            " | Edad: " + usuarios.getEdad());
                    }
                    break;
                    
                case 3:
                    System.out.print("Ingrese el ID del usuario a consultar: ");
                    Long idConsulta = scanner.nextLong();
                    scanner.nextLine(); 
                    usuariosRepository.consultarUsuarioPorId(idConsulta);
                    break;
                    
                case 4:
                    System.out.print("Ingrese el ID del usuario a editar: ");
                    Long idEditar = scanner.nextLong();
                    scanner.nextLine(); 
                    
                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();
                    
                    System.out.print("Ingrese la nueva edad: ");
                    Long nuevaEdad = scanner.nextLong();
                    scanner.nextLine(); 
                    
                    usuariosRepository.editarUsuarioPorId(idEditar, nuevoNombre, nuevaEdad);
                    break;
                    
                case 5:
                    System.out.print("Ingrese el ID del usuario a eliminar: ");
                    Long idEliminar = scanner.nextLong();
                    scanner.nextLine(); 
                    usuariosRepository.eliminarUsuarioPorId(idEliminar);
                    break;
                    
                case 0:
                    System.out.println("¡Hasta pronto!");
                    break;
                    
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        scanner.close();
    }
}