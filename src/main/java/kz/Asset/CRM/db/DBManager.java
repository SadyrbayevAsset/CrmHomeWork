package kz.Asset.CRM.db;

import kz.Asset.CRM.modal.ApplicationRequest;
import kz.Asset.CRM.modal.Course;

import java.sql.*;
import java.util.ArrayList;

public class DBManager {
    public static Connection connection;

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/G140", "postgres", "asset123");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void addApplication(String username,
                                      int courseId,
                                      String commrntary,
                                      String phone,
                                      boolean handled) {
        try {
            PreparedStatement stmt = connection.prepareStatement("insert into Applications(username,course_id,commentary,phone,handled) values(?,?,?,?,?)");
            stmt.setString(1, username);
            stmt.setLong(2, courseId);
            stmt.setString(3, commrntary);
            stmt.setString(4, phone);
            stmt.setBoolean(5, handled);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Course getCourse(int id){
        Course course = new Course();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Courses where ID=?");
            stmt.setLong(1, id);
            ResultSet resultSet = stmt.executeQuery();
            while(resultSet.next()){
                course.setId(resultSet.getLong("id"));
                course.setName(resultSet.getString("name"));
                course.setDescription(resultSet.getString("description"));
                course.setPrice(resultSet.getInt("price"));
            }
            resultSet.close();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return course;
    }
    public static ArrayList<Course> getAllCourses(){
        ArrayList<Course> courses = new ArrayList<>();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Courses");
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()) {
                Course course = new Course();
                course.setId(resultSet.getLong("ID"));
                course.setName(resultSet.getString("NAME"));
                course.setDescription(resultSet.getString("DESCRIPTION"));
                course.setPrice(resultSet.getInt("PRICE"));
                courses.add(course);
            }
            stmt.close();
            resultSet.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return courses;
    }

    public static ArrayList<ApplicationRequest> getApplicationRequests() {
        ArrayList<ApplicationRequest> applicationRequests = new ArrayList<>();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Applications");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ApplicationRequest applicationRequest = new ApplicationRequest();
                applicationRequest.setId(rs.getLong("ID"));
                applicationRequest.setUserName(rs.getString("USERNAME"));
                int courseId = rs.getInt("COURSE_ID");
                Course course = getCourse(courseId);
                applicationRequest.setCourse(course);
                applicationRequest.setCommentary(rs.getString("COMMENTARY"));
                applicationRequest.setPhone(rs.getString("PHONE"));
                applicationRequest.setHandled(rs.getBoolean("HANDLED"));
                applicationRequests.add(applicationRequest);
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return applicationRequests;
    }
    public static ArrayList<ApplicationRequest> getNewApplicationRequests() {
        ArrayList<ApplicationRequest> applicationRequests = new ArrayList<>();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Applications where HANDLED = false");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ApplicationRequest applicationRequest = new ApplicationRequest();
                applicationRequest.setId(rs.getLong("ID"));
                applicationRequest.setUserName(rs.getString("USERNAME"));
                int courseId = rs.getInt("COURSE_ID");
                Course course = getCourse(courseId);
                applicationRequest.setCourse(course);
                applicationRequest.setCommentary(rs.getString("COMMENTARY"));
                applicationRequest.setPhone(rs.getString("PHONE"));
                applicationRequest.setHandled(rs.getBoolean("HANDLED"));
                applicationRequests.add(applicationRequest);
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return applicationRequests;
    }
    public static ArrayList<ApplicationRequest> getProcessedApplicationRequests() {
        ArrayList<ApplicationRequest> applicationRequests = new ArrayList<>();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Applications where HANDLED = true");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ApplicationRequest applicationRequest = new ApplicationRequest();
                applicationRequest.setId(rs.getLong("ID"));
                System.out.println("ID: " + applicationRequest.getId());
                applicationRequest.setUserName(rs.getString("USERNAME"));
                int courseId = rs.getInt("COURSE_ID");
                Course course = getCourse(courseId);
                applicationRequest.setCourse(course);
                applicationRequest.setCommentary(rs.getString("COMMENTARY"));
                applicationRequest.setPhone(rs.getString("PHONE"));
                applicationRequest.setHandled(rs.getBoolean("HANDLED"));
                System.out.println("HANDLED: " + applicationRequest.isHandled());
                applicationRequests.add(applicationRequest);
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return applicationRequests;
    }
    public static ApplicationRequest getApplicationRequest( Long id) {
        ApplicationRequest applicationRequest = new ApplicationRequest();
        try {
            PreparedStatement stmt = connection.prepareStatement("select * from Applications where ID=?");
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                applicationRequest.setId(rs.getLong("ID"));
                applicationRequest.setUserName(rs.getString("USERNAME"));
                int courseId = rs.getInt("COURSE_ID");
                applicationRequest.setCourse(DBManager.getCourse(courseId));
                applicationRequest.setCommentary(rs.getString("COMMENTARY"));
                applicationRequest.setPhone(rs.getString("PHONE"));
                applicationRequest.setHandled(rs.getBoolean("HANDLED"));
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return applicationRequest;
    }
    public static void updateApplicationRequest(ApplicationRequest applicationRequest) {
        try {
            PreparedStatement stmt = connection.prepareStatement("update Applications set  username =?,COURSE_ID = ?,commentary = ?,phone=?,handled=? where ID=?");
            stmt.setString(1, applicationRequest.getUserName());
            stmt.setLong(2, applicationRequest.getCourse().getId());
            stmt.setString(3, applicationRequest.getCommentary());
            stmt.setString(4, applicationRequest.getPhone());
            stmt.setBoolean(5, applicationRequest.isHandled());
            stmt.setLong(6, applicationRequest.getId());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public  static void deleteApplicationRequest(Long id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("delete from Applications where ID=?");
            stmt.setLong(1, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
