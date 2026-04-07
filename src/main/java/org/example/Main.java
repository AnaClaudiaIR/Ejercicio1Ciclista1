package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Try para hacer la conexión
        try (Connection connection = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword()
        );  Statement statement = connection.createStatement()) {

            System.out.println("Conexión establecida."); //Aviso de la conexión establecida.

            //Consulta
            String consulta = "SELECT C.NOMBRE AS CICLISTA, C.ID_CICLISTA, C.NACIONALIDAD, C.EDAD, E.NOMBRE AS EQUIPO\n" +
                    "FROM CICLISTA C JOIN EQUIPO E USING (ID_EQUIPO)" +
                    " ORDER BY ID_CICLISTA";
            PreparedStatement preparedStatement = connection.prepareStatement(consulta);
            ResultSet resultSet = preparedStatement.executeQuery();

            //Mientras haya resultados --> imprimirlos
            while (resultSet.next()) {
                String id =  resultSet.getString("id_ciclista");
                String ciclista = resultSet.getString("ciclista");
                String nacionalidad = resultSet.getString("nacionalidad");
                String equipo = resultSet.getString("equipo");
                int edad = resultSet.getInt("edad");

                System.out.println(id + "-" +ciclista + "-" + nacionalidad + "-" + edad + "-" + equipo);
            }
        } catch (SQLException e){
            System.out.println("ERROR -> "+e.getMessage());
        }
    }
}
