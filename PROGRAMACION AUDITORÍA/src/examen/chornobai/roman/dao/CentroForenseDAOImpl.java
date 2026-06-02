package examen.chornobai.roman.dao;

import examen.chornobai.roman.beans.CentroForense;
import examen.chornobai.roman.motores.MotorSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CentroForenseDAOImpl implements DAO<CentroForense> {
    private MotorSQL motor;

    public CentroForenseDAOImpl(MotorSQL motor) {
        this.motor = motor;
    }

    @Override
    public boolean insertar(CentroForense centro) {
        String sql = "INSERT INTO CENTROS_FORENSES (ID, NOMBRE, PAIS, NIVEL_SEGURIDAD, AUTOR_EXAMEN) VALUES (?, ?, ?, ?, 'ROMAN_CHORNOBAI_DAM2')";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, centro.getId());
            ps.setString(2, centro.getNombre());
            ps.setString(3, centro.getPais());
            ps.setString(4, centro.getNivelSeguridad());
            int rows = ps.executeUpdate();
            ps.close();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            motor.disconnect();
        }
    }

    @Override
    public List<CentroForense> listarTodos() {
        List<CentroForense> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, pais, nivel_seguridad FROM CENTROS_FORENSES";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new CentroForense(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getString("nivel_seguridad")
                ));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            motor.disconnect();
        }
        return lista;
    }

    @Override
    public CentroForense buscarPorId(int id) {
        CentroForense centro = null;
        String sql = "SELECT id, nombre, pais, nivel_seguridad FROM CENTROS_FORENSES WHERE ID = ?";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                centro = new CentroForense(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getString("nivel_seguridad")
                );
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            motor.disconnect();
        }
        return centro;
    }
}
