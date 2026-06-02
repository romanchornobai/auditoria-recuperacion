package examen.chornobai.roman.dao;

import examen.chornobai.roman.beans.MuestraForense;
import examen.chornobai.roman.beans.CentroForense;
import examen.chornobai.roman.beans.InformeForense;
import examen.chornobai.roman.motores.MotorSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class MuestraForenseDAOImpl extends AbstractDAO<MuestraForense> {

    public MuestraForenseDAOImpl(MotorSQL motor) {
        super(motor);
    }

    public boolean updateDinamico(Map<String, Object> campos, int id) {
        return super.updateDinamico("MUESTRAS_FORENSES", campos, id);
    }

    @Override
    public boolean insertar(MuestraForense muestra) {
        String sql = "INSERT INTO MUESTRAS_FORENSES (ID, CODIGO_CASO, TIPO_MUESTRA, FECHA_RECOGIDA, ESTADO_CUSTODIA, FK_CENTRO_ID, AUTOR_EXAMEN) VALUES (?, ?, ?, ?, ?, ?, 'ROMAN_CHORNOBAI_DAM2')";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, muestra.getId());
            ps.setString(2, muestra.getCodigoCaso());
            ps.setString(3, muestra.getTipoMuestra());
            ps.setDate(4, muestra.getFechaRecogida());
            ps.setString(5, muestra.getEstadoCustodia());
            if (muestra.getCentro() != null) {
                ps.setInt(6, muestra.getCentro().getId());
            } else {
                ps.setNull(6, java.sql.Types.INTEGER);
            }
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
    public List<MuestraForense> listarTodos() {
        List<MuestraForense> lista = new ArrayList<>();
        String sql = "SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CentroForense centro = null;
                if (rs.getObject("cid") != null) {
                    centro = new CentroForense(
                            rs.getInt("cid"),
                            rs.getString("cnombre"),
                            rs.getString("cpais"),
                            rs.getString("cnivel")
                    );
                }
                InformeForense informe = null;
                if (rs.getObject("iid") != null) {
                    informe = new InformeForense(
                            rs.getInt("iid"),
                            rs.getBoolean("adn_positivo"),
                            rs.getInt("nivel_riesgo"),
                            rs.getString("conclusion")
                    );
                }
                lista.add(new MuestraForense(
                        rs.getInt("id"),
                        rs.getString("codigo_caso"),
                        rs.getString("tipo_muestra"),
                        rs.getDate("fecha_recogida"),
                        rs.getString("estado_custodia"),
                        centro,
                        informe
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
    public MuestraForense buscarPorId(int id) {
        MuestraForense muestra = null;
        String sql = "SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id " +
                "WHERE m.id = ?";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CentroForense centro = null;
                if (rs.getObject("cid") != null) {
                    centro = new CentroForense(
                            rs.getInt("cid"),
                            rs.getString("cnombre"),
                            rs.getString("cpais"),
                            rs.getString("cnivel")
                    );
                }
                InformeForense informe = null;
                if (rs.getObject("iid") != null) {
                    informe = new InformeForense(
                            rs.getInt("iid"),
                            rs.getBoolean("adn_positivo"),
                            rs.getInt("nivel_riesgo"),
                            rs.getString("conclusion")
                    );
                }
                muestra = new MuestraForense(
                        rs.getInt("id"),
                        rs.getString("codigo_caso"),
                        rs.getString("tipo_muestra"),
                        rs.getDate("fecha_recogida"),
                        rs.getString("estado_custodia"),
                        centro,
                        informe
                );
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            motor.disconnect();
        }
        return muestra;
    }

    public List<MuestraForense> buscarPorCentro(int centroId) {
        List<MuestraForense> lista = new ArrayList<>();
        String sql = "SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, " +
                "c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, " +
                "i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion " +
                "FROM MUESTRAS_FORENSES m " +
                "LEFT JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id " +
                "LEFT JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id " +
                "WHERE m.fk_centro_id = ?";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, centroId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CentroForense centro = null;
                if (rs.getObject("cid") != null) {
                    centro = new CentroForense(
                            rs.getInt("cid"),
                            rs.getString("cnombre"),
                            rs.getString("cpais"),
                            rs.getString("cnivel")
                    );
                }
                InformeForense informe = null;
                if (rs.getObject("iid") != null) {
                    informe = new InformeForense(
                            rs.getInt("iid"),
                            rs.getBoolean("adn_positivo"),
                            rs.getInt("nivel_riesgo"),
                            rs.getString("conclusion")
                    );
                }
                lista.add(new MuestraForense(
                        rs.getInt("id"),
                        rs.getString("codigo_caso"),
                        rs.getString("tipo_muestra"),
                        rs.getDate("fecha_recogida"),
                        rs.getString("estado_custodia"),
                        centro,
                        informe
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

    public List<MuestraForense> obtenerMuestrasPeligrosas() {
        List<MuestraForense> lista = new ArrayList<>();
        String sql = "SELECT m.id, m.codigo_caso, m.tipo_muestra, m.fecha_recogida, m.estado_custodia, c.id AS cid, c.nombre AS cnombre, c.pais AS cpais, c.nivel_seguridad AS cnivel, i.id AS iid, i.adn_positivo, i.nivel_riesgo, i.conclusion FROM MUESTRAS_FORENSES m INNER JOIN CENTROS_FORENSES c ON m.fk_centro_id = c.id INNER JOIN INFORMES_FORENSES i ON m.id = i.fk_muestra_id WHERE i.adn_positivo = ? AND i.nivel_riesgo > ? AND c.pais = ?";
        try {
            motor.connect();
            Connection conn = motor.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setBoolean(1, true);
            ps.setInt(2, 90);
            ps.setString(3, "ESPAÑA");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CentroForense centro = new CentroForense(
                        rs.getInt("cid"),
                        rs.getString("cnombre"),
                        rs.getString("cpais"),
                        rs.getString("cnivel")
                );
                InformeForense informe = new InformeForense(
                        rs.getInt("iid"),
                        rs.getBoolean("adn_positivo"),
                        rs.getInt("nivel_riesgo"),
                        rs.getString("conclusion")
                );
                lista.add(new MuestraForense(
                        rs.getInt("id"),
                        rs.getString("codigo_caso"),
                        rs.getString("tipo_muestra"),
                        rs.getDate("fecha_recogida"),
                        rs.getString("estado_custodia"),
                        centro,
                        informe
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


}