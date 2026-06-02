package examen.chornobai.roman.dao;

import examen.chornobai.roman.dao.DAO;
import examen.chornobai.roman.beans.InformeForense;
import examen.chornobai.roman.motores.MotorSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InformeForenseDAOImpl implements DAO<InformeForense> {
    private MotorSQL motor;

    public InformeForenseDAOImpl(MotorSQL motor) {
        this.motor = motor;
    }

    @Override
    public boolean insertar(InformeForense informe) {
        String sql = "INSERT INTO INFORMES_FORENSES (ID, ADN_POSITIVO, NIVEL_RIESGO, CONCLUSION, AUTOR_EXAMEN) VALUES (?, ?, ?, ?, 'ROMAN_CHORNOBAI_DAM2')";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, informe.getId());
            ps.setBoolean(2, informe.isAdnPositivo());
            ps.setInt(3, informe.getNivelRiesgo());
            ps.setString(4, informe.getConclusion());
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
    public List<InformeForense> listarTodos() {
        List<InformeForense> lista = new ArrayList<>();
        String sql = "SELECT id, adn_positivo, nivel_riesgo, conclusion FROM INFORMES_FORENSES";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new InformeForense(
                        rs.getInt("id"),
                        rs.getBoolean("adn_positivo"),
                        rs.getInt("nivel_riesgo"),
                        rs.getString("conclusion")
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
    public InformeForense buscarPorId(int id) {
        InformeForense informe = null;
        String sql = "SELECT id, adn_positivo, nivel_riesgo, conclusion FROM INFORMES_FORENSES WHERE ID = ?";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                informe = new InformeForense(
                        rs.getInt("id"),
                        rs.getBoolean("adn_positivo"),
                        rs.getInt("nivel_riesgo"),
                        rs.getString("conclusion")
                );
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            motor.disconnect();
        }
        return informe;
    }
}