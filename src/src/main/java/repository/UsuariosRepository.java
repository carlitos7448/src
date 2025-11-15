package main.java.repository;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import main.java.db.conexion;
import main.java.model.Usuarios;
import java.util.ArrayList;
import java.util.List;

public class UsuariosRepository {

    public void insertarUsuario(Usuarios usuarios) {
       String sql = "INSERT INTO USUARIOS (NOMBRE, EDAD) VALUES (?, ?)";

        try (Connection connection = conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, usuarios.getNombre());
            preparedStatement.setLong(2, usuarios.getEdad());

            preparedStatement.executeUpdate();

            System.out.println( "USUARIO INSERTADO CORRECTAMANRTE");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // poner a las entidades con susu atribtos ordenados en listas 
    public List<Usuarios> listarUsurios() {
        /*creamos consulta sql */
        String sql = "SELECT *FROM USUARIOS";
        /*creamos variable donde guardaremos el usuario ( esta vacia ) */
        List<Usuarios> usuarios = new ArrayList<>();

        try ( Connection connection = conexion.getConnection()){
            /*creamos el estado de la consola que ejecitamos */

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery();


    
            
                 /* Recorremos el resultado para agregar 1 por 1 los usuarios a la lista */

            while (resultSet.next()){
                usuarios.add(new Usuarios(
                    resultSet.getLong("ID"),
                    resultSet.getString("NOMBRE"),
                    resultSet.getLong("EDAD")
                ));
            }
             /* Atrapamos cualquier error */
        } catch (Exception e) {
            e.printStackTrace();
        }
         /* Retornamos el usuario */
        return usuarios;
    } 



    // Mostrar debido su ID ingresado
    public void consultarUsuarioPorId(Long id) {
        String sql = "SELECT * FROM USUARIOS WHERE ID = ?";
        try (Connection connection = conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql); // Crear PreparedStatement y conecta con la base de datos
            preparedStatement.setLong(1, id); // Establecer el valor del parámetro ID
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Usuarios usuario = new Usuarios(
                    resultSet.getLong("ID"),
                    resultSet.getString("NOMBRE"),
                    resultSet.getLong("EDAD")
                );
                System.out.println("Usuario encontrado: " + usuario.getNombre());
                System.out.println("Edad: " + usuario.getEdad());
                System.out.println("ID: " + usuario.getId() + "\n");
            } else {
                System.out.println("Usuario no encontrado con ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Eliminar debido su ID ingresado
    public void eliminarUsuarioPorId(Long id) {
        String sql = "DELETE FROM USUARIOS WHERE ID = ?"; // Comando SQL correspondiente
        try (Connection connection = conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql); // Crear PreparedStatement y conecta con la base de datos
            preparedStatement.setLong(1, id); // Establecer el valor del parámetro ID y el uno es para
            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Usuario eliminado correctamente con ID: " + id);
            } else {
                System.out.println("No se encontró ningún usuario con ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Editar 
    public void editarUsuarioPorId(Long id, String nuevoNombre, Long nuevaEdad) {
        String sql = "UPDATE USUARIOS SET NOMBRE = ?, EDAD = ? WHERE ID = ?";
        try (Connection connection = conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nuevoNombre);
            preparedStatement.setLong(2, nuevaEdad);
            preparedStatement.setLong(3, id);
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Usuario actualizado correctamente con ID: " + id);
            } else {
                System.out.println("No se encontró ningún usuario con ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}