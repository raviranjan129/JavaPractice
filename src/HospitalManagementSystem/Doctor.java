package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {
    private Connection connection;
    private Scanner scanner;

    public Doctor(Connection connection, Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    public void viewdoctors(){
        String query="select * from Doctors";

        try{
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            ResultSet resultSet=preparedStatement.executeQuery();
            System.out.println("---- Doctors ----");
            System.out.printf("%-5s %-15s %-20s\n", "ID", "Name", "Specialization");

            while (resultSet.next()){
                int id=resultSet.getInt("id");
                String name=resultSet.getString("name");
                String specialization=resultSet.getString("specialization");
                System.out.printf("%-5d %-15s %-20s\n", id, name, specialization);            }
        }catch (SQLException e){
                 e.printStackTrace();
        }
    }

    public boolean getdoctorById(int id){
        String query="Select * from Doctors where id=?";

        try{
            PreparedStatement preparedStatement=connection.prepareStatement(query);
           preparedStatement.setInt(1,id);
           ResultSet resultSet=preparedStatement.executeQuery();
           if(resultSet.next()){
               return  true;
           }else {
               return  false;
           }
        }catch (SQLException e){
            e.printStackTrace();
        }
    return  false;
    }
}
