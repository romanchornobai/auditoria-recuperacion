package examen.chornobai.roman.dao;

import examen.chornobai.roman.motores.*;
import java.sql.PreparedStatement;
import java.util.Map;

public abstract class AbstractDAO<T> implements DAO<T> {
    protected MotorSQL motor;

    public AbstractDAO(MotorSQL motor) {
        this.motor = motor;
    }

    public boolean updateDinamico(String tabla, Map<String, Object> campos, int id) {
        if (campos == null || campos.isEmpty()) return false;
        StringBuilder sql = new StringBuilder("UPDATE ").append(tabla).append(" SET ");
        int i = 0;
        for (String columna : campos.keySet()) {
            sql.append(columna).append(" = ?");
            if (i < campos.size() - 1) {
                sql.append(", ");
            }
            i++;
        }
        sql.append(" WHERE ID = ?");
        try {
            motor.connect();
            PreparedStatement ps = motor.getConnection().prepareStatement(sql.toString());
            int idx = 1;
            for (Object valor : campos.values()) {
                ps.setObject(idx++, valor);
            }
            ps.setInt(idx, id);
            int filas = ps.executeUpdate();
            ps.close();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            motor.disconnect();
        }
    }
}