package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Patient {

    private Connection conn;
    private Scanner sc;

    public  Patient(Connection conn,Scanner sc){
        this.conn=conn;
        this.sc=sc;
    }

    public void addPatient() throws SQLException {
        System.out.print("Enter Patient name : ");
        String name=sc.next();
        System.out.print("Enter Patient Age: ");
        int age=sc.nextInt();
        System.out.print("Enter Patient Gender: ");
        String gender=sc.next();

        try{

            String query="INSERT INTO patients(name,age,gender) VALUES(?,?,?)";
            PreparedStatement preparedStatement=conn.prepareStatement(query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);
            int affectedRows=preparedStatement.executeUpdate();

            if(affectedRows>0){
                System.out.println("Patient Added SuccessFully");
            }else{
                System.out.println("Failed to add patient !!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void viewPatient(){
        try{
            String query="select * from patients";
            PreparedStatement preparedStatement=conn.prepareStatement(query);

            ResultSet resultSet=preparedStatement.executeQuery();
            System.out.println("Patients");
            while(resultSet.next()){
                int id=resultSet.getInt("id");
                String name=resultSet.getString("name");
                int age=resultSet.getInt("age");
                String gender=resultSet.getString("gender");
                System.out.printf("%-5d %-20s %-5d %-10s\n", id, name, age, gender);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int id){
      String query="Select * from patients Where id = ?";

      try{
          PreparedStatement preparedStatement=conn.prepareStatement(query);
          preparedStatement.setInt(1,id);
          ResultSet resultSet = preparedStatement.executeQuery();
          if(resultSet.next()){
              return  true;
          }else{
              return  false;
          }
      } catch (Exception e) {
          e.printStackTrace();
      }
      return  false;
    }

}
