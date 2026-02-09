package model.repository;

import model.entities.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
//dao
public class StudentRepository {
    private final String dbUrl="jdbc:postgresql://localhost:5432/school_db";
    private final String userName="postgres";
    private final String password="010505";
    public List<Student> findAll(){
        String sql = """
                SELECT * FROM students;
                """;
        try(Connection connection = DriverManager.getConnection(
                dbUrl,userName,password
        )){
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            List<Student> students = new ArrayList<>();
            while (resultSet.next()){
                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setUuid(resultSet.getString("uuid"));
                student.setUserName(resultSet.getString("user_name"));
                student.setEmail(resultSet.getString("email"));
                student.setPassword(resultSet.getString("password"));
                student.setProfile(resultSet.getString("profile"));
                student.setCardId(resultSet.getString("card_id"));
                student.setBirthOfDate(resultSet.getDate("birth_of_date").toLocalDate());
                students.add(student);
            }
            return students;
        }catch (Exception exception){
            System.out.println("Error in fetching all students from database: " + exception.getMessage());
        }
        return null;
    }
    public Student save(Student student){
        String sql = """
                INSERT INTO students (uuid, user_name, email, password, profile, birth_of_date)
                VALUES(?,?,?,?,?,?)
                """ ;
        try(Connection connection = DriverManager.getConnection(
                dbUrl,userName,password
        )){
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1,student.getUuid());
            statement.setString(2,student.getUserName());
            statement.setString(3,student.getEmail());
            statement.setString(4,student.getPassword());
            statement.setString(5,student.getProfile());
            statement.setDate(6, Date.valueOf(student.getBirthOfDate()));
            int rowAffected = statement.executeUpdate();
            if(rowAffected>0){
                System.out.println("New student has been added");
                return student;
            }else {
                System.out.println("Insert new student failed.");
            }
        }catch (Exception exception){
            System.out.println("Error during insert student data: " + exception.getMessage());
        }
        return null;
    }

    public Student findByUuid(String uuid){
        String sql = """
            SELECT * FROM students WHERE uuid = ?;
            """;
        try(Connection connection = DriverManager.getConnection(dbUrl,userName,password)){
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, uuid);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setUuid(resultSet.getString("uuid"));
                student.setUserName(resultSet.getString("user_name"));
                student.setEmail(resultSet.getString("email"));
                student.setPassword(resultSet.getString("password"));
                student.setProfile(resultSet.getString("profile"));
                student.setCardId(resultSet.getString("card_id"));
                student.setBirthOfDate(resultSet.getDate("birth_of_date").toLocalDate());
                return student;
            }

        }catch (Exception exception){
            System.out.println("Error finding student by UUID: " + exception.getMessage());
        }
        return null;
    }

    public Student updateByUuid(Student student){
        String sql = """
        UPDATE students
        SET user_name = ?, email = ?,  password = ?, card_id = ?,profile = ?,  birth_of_date = ? WHERE uuid = ?;
        """;
//        System.out.println(student);
        try(Connection connection = DriverManager.getConnection(dbUrl,userName,password)){
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, student.getUserName());
            statement.setString(1, student.getUserName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getPassword());
            statement.setInt(4, Integer.parseInt(student.getCardId()));
            statement.setString(5, student.getProfile());
            statement.setDate(6, Date.valueOf(student.getBirthOfDate()));
            statement.setString(7, student.getUuid());
            int rowAffected = statement.executeUpdate();
            if(rowAffected > 0){
                System.out.println("Student updated successfully ✅");
                return student;
            }else{
                System.out.println("Student not found ❌");
            }

        }catch (Exception exception){
            System.out.println("Error updating student: " + exception.getMessage());
        }
        return null;
    }


    public boolean deleteByUuid(String uuid){
        String sql = """
            DELETE FROM students WHERE uuid = ?;
            """;
        try(Connection connection = DriverManager.getConnection(dbUrl,userName,password)){
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, uuid);
            int rowAffected = statement.executeUpdate();
            if(rowAffected > 0){
                System.out.println("Student deleted successfully 🗑️");
                return true;
            }else{
                System.out.println("Student not found ❌");
            }
        }catch (Exception exception){
            System.out.println("Error deleting student: " + exception.getMessage());
        }

        return false;
    }





}
