package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection connection = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword()
        ); Statement statement = connection.createStatement()) {

            //Introducir el país
            System.out.print("Introduce el país: ");
            String pais = sc.nextLine();

            String consulta = "SELECT C.NOMBRE, C.ID_CICLISTA, C.NACIONALIDAD, C.EDAD\n" +
                    "FROM CICLISTA C JOIN EQUIPO E USING (ID_EQUIPO)\n" +
                    "WHERE PAIS = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(consulta);

            //País según lo indicado en consola
            preparedStatement.setString(1, pais);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                while (resultSet.next()) {
                    String nombre = resultSet.getString("NOMBRE");
                    int id_ciclista = resultSet.getInt("ID_CICLISTA");
                    int edad = resultSet.getInt("EDAD");
                    String nacionalidad = resultSet.getString("NACIONALIDAD");

                    System.out.println("-------------------");
                    System.out.println("Ciclista: "+nombre);
                    System.out.println("ID: "+id_ciclista);
                    System.out.println("Edad: "+edad);
                    System.out.println("Nacionalidad: "+nacionalidad);
                }
                //Si no hay resultados.
            } else {
                System.out.println("No hay ningún equipo de ese país.");
            }
        } catch (SQLException e){
            System.out.println("ERROR -> "+e.getMessage());
        }
    }
}
