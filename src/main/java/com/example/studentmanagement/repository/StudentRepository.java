package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.util.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all database operations for the Student entity.
 * Uses prepared statements to prevent SQL injection.
 */
public class StudentRepository {

    // ── COUNT ─────────────────────────────────────────────────────────────────

    public int countAll() throws SQLException {
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM students");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int countByYearLevel(String yearLevel) throws SQLException {
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT COUNT(*) FROM students WHERE year_level = ?")) {
            ps.setString(1, yearLevel);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    public void insert(String name, String course, String yearLevel) throws SQLException {
        String sql = "INSERT INTO students (name, course, year_level) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setString(3, yearLevel);
            ps.executeUpdate();
        }
    }

    // ── READ ──────────────────────────────────────────────────────────────────

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Student> search(String keyword) throws SQLException {
        String like = "%" + keyword.toLowerCase() + "%";
        String sql = """
                SELECT * FROM students
                WHERE LOWER(name) LIKE ?
                   OR LOWER(course) LIKE ?
                   OR LOWER(year_level) LIKE ?
                ORDER BY id
                """;
        List<Student> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    public void update(int id, String name, String course, String yearLevel) throws SQLException {
        String sql = "UPDATE students SET name = ?, course = ?, year_level = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setString(3, yearLevel);
            ps.setInt(4, id);
            ps.executeUpdate();
        }
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ── HELPER ────────────────────────────────────────────────────────────────

    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("course"),
                rs.getString("year_level")
        );
    }
}
