package com.academia.persistenciab;

import com.academia.entidades.Academia;
import com.academia.entidades.Instructor;
import com.academia.enums.EspecialidadInstructor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AcademiaDAO {

    public void guardarAcademia(Academia academia) {
        String sql = "INSERT INTO Academia (id, nombre, direccion) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, academia.getId());
            pstmt.setString(2, academia.getNombre());
            pstmt.setString(3, academia.getDireccion());
            pstmt.executeUpdate();
            System.out.println("Academia guardada con éxito.");
        } catch (SQLException e) {
            System.err.println("Error al guardar la academia: " + e.getMessage());
        }
    }

    public void guardarInstructor(Instructor instructor) {
        String sql = "INSERT INTO Instructor (id, nombre, email, especialidad, academia_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, instructor.getId());
            pstmt.setString(2, instructor.getNombre());
            pstmt.setString(3, instructor.getEmail());
            pstmt.setString(4, instructor.getEspecialidad().name());
            pstmt.setInt(5, instructor.getAcademia().getId());
            pstmt.executeUpdate();
            System.out.println("Instructor guardado con éxito.");
        } catch (SQLException e) {
            System.err.println("Error al guardar el instructor: " + e.getMessage());
        }
    }

    public List<Instructor> obtenerInstructoresPorAcademia(int academiaId) {
        List<Instructor> instructores = new ArrayList<>();
        String sql = "SELECT * FROM Instructor WHERE academia_id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, academiaId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()){
                Academia academia = new Academia();
                academia.setId(rs.getInt("academia_id"));


                Instructor instructor = Instructor.builder()
                        .id(rs.getInt("id"))
                        .nombre(rs.getString("nombre"))
                        .email(rs.getString("email"))
                        .especialidad(EspecialidadInstructor.valueOf(rs.getString("especialidad")))
                        .academia(academia)
                        .build();
                instructores.add(instructor);
            }
        }catch (SQLException e){
            System.err.println("Error al obtener instructores: " +e.getMessage());
        }
        return instructores;
    }
}




