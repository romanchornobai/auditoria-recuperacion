package examen.chornobai.roman.motores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PostgreMotorSQL implements MotorSQL {
    private static final String URL = "jdbc:postgresql://chornobai-roman-dam-rec-1.ctjvsxw33kq2.us-east-1.rds.amazonaws.com:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "chro0517";
    private static final String DRIVER = "org.postgresql.Driver";

    private Connection conn;
    private Statement st;

    @Override
    public void connect() {
        try {
            Class.forName(DRIVER);
            this.conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error al conectar en PostgreMotorSQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void disconnect() {
        try {
            if (st != null) st.close();
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ResultSet executeQuery(String sql) {
        try {
            this.st = conn.createStatement();
            return st.executeQuery(sql);
        } catch (Exception e) {
            System.out.println("Error ejecutando Query: " + e.getMessage());
            return null;
        }
    }

    @Override
    public int executeUpdate(String sql) {
        try (Statement tempSt = conn.createStatement()) {
            return tempSt.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error ejecutando Update: " + e.getMessage());
            return -1;
        }
    }

    @Override
    public Connection getConnection() {
        return this.conn;
    }
}