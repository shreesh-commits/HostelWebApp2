package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;

import com.model.Student;
import java.sql.ResultSet;

public class HostelDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/hosteldb";
    private String jdbcUsername = "root";
    private String jdbcPassword = "1234";

    private static final String INSERT_SQL =
        "INSERT INTO HostelStudents(StudentID, StudentName, RoomNumber, AdmissionDate, FeesPaid, PendingFees) VALUES (?, ?, ?, ?, ?, ?)";

    public Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hosteldb?useSSL=false&serverTimezone=UTC",
                "root",
                "1234"
                
            );

            System.out.println("Connected OK");

        } catch (Exception e) {
            System.out.println("DB ERROR:");
            e.printStackTrace();
        }

        return con;
    }

    public void addStudent(Student s) {
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(INSERT_SQL);

            ps.setInt(1, s.getStudentID());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getRoomNumber());
            ps.setString(4, s.getAdmissionDate());
            ps.setDouble(5, s.getFeesPaid());
            ps.setDouble(6, s.getPendingFees());

            int rows = ps.executeUpdate();
            System.out.println(rows + " row inserted");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public java.util.List<Student> getAllStudents() {

        java.util.List<Student> list =
        new java.util.ArrayList<Student>();

        try {

            Connection con = getConnection();

            PreparedStatement ps =
            con.prepareStatement("SELECT * FROM HostelStudents");

            java.sql.ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Student s = new Student(
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getString("RoomNumber"),
                    rs.getString("AdmissionDate"),
                    rs.getDouble("FeesPaid"),
                    rs.getDouble("PendingFees")
                );

                list.add(s);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public void deleteStudent(int id) {
        try {
            Connection con = getConnection();

            String sql = "DELETE FROM HostelStudents WHERE StudentID=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(Student s) {
        try {
            Connection con = getConnection();

            String sql = "UPDATE HostelStudents SET StudentName=?, RoomNumber=?, AdmissionDate=?, FeesPaid=?, PendingFees=? WHERE StudentID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getRoomNumber());
            ps.setString(3, s.getAdmissionDate());
            ps.setDouble(4, s.getFeesPaid());
            ps.setDouble(5, s.getPendingFees());
            ps.setInt(6, s.getStudentID());

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Student getStudentById(int id) {
        Student s = new Student();

        try {
            Connection con = getConnection();

            String sql = "SELECT * FROM HostelStudents WHERE StudentID=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s.setStudentID(rs.getInt("StudentID"));
                s.setStudentName(rs.getString("StudentName"));
                s.setRoomNumber(rs.getString("RoomNumber"));
                s.setAdmissionDate(rs.getString("AdmissionDate"));
                s.setFeesPaid(rs.getDouble("FeesPaid"));
                s.setPendingFees(rs.getDouble("PendingFees"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }
    public List<Student> getStudentsWithPendingFees() {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM HostelStudents WHERE PendingFees > 0");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getString("RoomNumber"),
                    rs.getString("AdmissionDate"),
                    rs.getDouble("FeesPaid"),
                    rs.getDouble("PendingFees")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<Student> getStudentsByRoom(String room) {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM HostelStudents WHERE RoomNumber = ?");

            ps.setString(1, room);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getString("RoomNumber"),
                    rs.getString("AdmissionDate"),
                    rs.getDouble("FeesPaid"),
                    rs.getDouble("PendingFees")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<Student> getStudentsByDateRange(String from, String to) {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM HostelStudents WHERE AdmissionDate BETWEEN ? AND ?");

            ps.setString(1, from);
            ps.setString(2, to);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getString("RoomNumber"),
                    rs.getString("AdmissionDate"),
                    rs.getDouble("FeesPaid"),
                    rs.getDouble("PendingFees")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}