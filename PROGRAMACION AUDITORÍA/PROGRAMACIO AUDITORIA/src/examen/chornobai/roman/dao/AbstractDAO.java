package examen.chornobai.roman.dao;

import examen.chornobai.roman.motores.MotorSQL;
import examen.chornobai.roman.motores.MotorFactory;
import java.sql.PreparedStatement;
import java.util.Map;

public abstract class AbstractDAO {
    protected MotorSQL motor;

    public AbstractDAO() {
        this.motor = MotorFactory.getMotor("POSTGRESQL");
    }

    
}