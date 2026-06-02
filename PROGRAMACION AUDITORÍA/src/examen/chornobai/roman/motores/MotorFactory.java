package examen.chornobai.roman.motores;

public class MotorFactory {
    public static MotorSQL getMotor(String tipo) {
        if (tipo.equalsIgnoreCase("POSTGRESQL")) {
            return new PostgreMotorSQL();
        }

        return null;
    }
}