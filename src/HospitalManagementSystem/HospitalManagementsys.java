package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementsys {
    private static final String url="jdbc:mysql://localhost:3306/hosppital_management";
    private static final String username="raviranjan";
    private static final String password="raviranjan";

    public static  void main(String [] args){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            Scanner scanner=new Scanner(System.in);
            Patient patient=new Patient(conn,scanner);
            Doctor doctor=new Doctor(conn,scanner);
            while (true){
                System.out.println("Hospital Management System");
                System.out.println("1.Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Docotrs");
                System.out.println("4 Book Appointment");
                System.out.println("5. Exit");
                System.out.println("Enter Your Choice");

                int choice=scanner.nextInt();
                switch (choice){
                    case 1:
                        //
                        patient.addPatient();
                        System.out.println();
                        break;
                    case 2:
                        //
                        patient.viewPatient();
                        System.out.println();
                        break;
                    case 3:
                        doctor.viewdoctors();
                        System.out.println();
                        break;
                    case 4:
                        //
                        bookAppointment(patient,doctor,conn,scanner);
                        System.out.println();
                        break;

                    case 5:
                        return;

                    default:
                     System.out.println("Enter valid choice !!!");
                     break;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void bookAppointment(Patient patient,Doctor doctor, Connection connection,Scanner scanner){
        System.out.print("Enter Patient id : ");
        int patientid=scanner.nextInt();
        System.out.print("Enter Doctor Id: ");
        int doctorid=scanner.nextInt();
        System.out.print("Enter Appointment date (yyy-mm-dd) ");
        String appointmentDate = scanner.next();
     if(patient.getPatientById(patientid) && doctor.getdoctorById(doctorid)){
         if(checkdoctorAvailability(doctorid,appointmentDate,connection)){
             String appointmentQuery="INSERT INTO appointments(patient_id,doctor_id,appointment_date) VALUES(?,?,?)";
             try{
                 PreparedStatement preparedStatement=connection.prepareStatement(appointmentQuery);
                preparedStatement.setInt(1,patientid);
                preparedStatement.setInt(2,doctorid);
                preparedStatement.setString(3,appointmentDate);
                int rowsAffected=preparedStatement.executeUpdate();
                if(rowsAffected>0){
                    System.out.println("Appointment Booked");
                }else{
                    System.out.println("Failed to Book Appointment ");
                }
             }catch (SQLException e){
                 e.printStackTrace();
             }
         }else{
             System.out.println("Doctor not available on this date !!!");
         }
     }else{
         System.out.println("Either doctor or patient doesn't exist!!!!!!!!");
     }
    }

    public static boolean checkdoctorAvailability(int doctorId,String appointmentDate,Connection connection){
        String query="Select count(*) from appointments where doctor_id=? AND appointment_date=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,doctorId);
            preparedStatement.setString(2,appointmentDate);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                int count=resultSet.getInt(1);
                if(count==0){
                    return  true;
                }else{
                    return  false;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  false;
    }
}
