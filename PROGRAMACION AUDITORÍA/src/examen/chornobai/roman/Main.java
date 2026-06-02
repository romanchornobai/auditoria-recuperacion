package examen.chornobai.roman;

import examen.chornobai.roman.beans.*;
import examen.chornobai.roman.dao.*;
import examen.chornobai.roman.motores.*;
import java.sql.Date;
import java.util.List;
import java.util.HashMap;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        MotorSQL motor = MotorFactory.getMotor("POSTGRESQL");

        CentroForenseDAOImpl centroDAO = new CentroForenseDAOImpl(motor);
        InformeForenseDAOImpl informeDAO = new InformeForenseDAOImpl(motor);
        MuestraForenseDAOImpl muestraDAO = new MuestraForenseDAOImpl(motor);

        System.out.println("EJECUTANDO TESTS");

        // Datos de prueba
        CentroForense centro = new CentroForense(1, "Centro Madrid", "ESPAÑA", "Alto");
        centroDAO.insertar(centro);

        InformeForense informe = new InformeForense(101, true, 95, "Peligro biológico detectado");
        informeDAO.insertar(informe);

        System.out.println("\n1. Test ADD MUESTRA FORENSE:");
        MuestraForense nuevaMuestra = new MuestraForense(504, "CASO-001", "Sangre", new Date(System.currentTimeMillis()), "Custodiado", centro, informe);
        boolean insertado = muestraDAO.insertar(nuevaMuestra);
        System.out.println("Insertado con éxito: " + insertado);

        Map<String, Object> campos = new HashMap<>();
        campos.put("ESTADO_CUSTODIA", "ARCHIVADO1");
        campos.put("TIPO_MUESTRA", "CABELLO1");
        boolean exito = muestraDAO.updateDinamico(campos, 1);
        System.out.println("Resultado de la actualizacion: " + exito);

        System.out.println("\n3. Test FIND MUESTRA FORENSE:");
        MuestraForense encontrada = muestraDAO.buscarPorId(501);
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.getCodigoCaso() + " | Tipo: " + encontrada.getTipoMuestra());
        }

        System.out.println("\n4. Test FIND ALL MUESTRAS FORENSES:");
        List<MuestraForense> todas = muestraDAO.listarTodos();
        for (MuestraForense m : todas) {
            System.out.println("ID: " + m.getId() + " | Caso: " + m.getCodigoCaso());
        }

        System.out.println("\n5. Test FIND MUESTRAS FORENSES BY CENTRO:");
        List<MuestraForense> muestrasPorCentro = muestraDAO.buscarPorCentro(1);
        for (MuestraForense m : muestrasPorCentro) {
            System.out.println("ID: " + m.getId() + " | Caso: " + m.getCodigoCaso() + " | Centro: " + m.getCentro().getNombre());
        }

        System.out.println("\n6. Test FIND MUESTRA WITH INFORME:");
        if (encontrada != null && encontrada.getInforme() != null) {
            System.out.println("Muestra ID: " + encontrada.getId() + " tiene informe ID: " + encontrada.getInforme().getId());
        }

        System.out.println("\n7. BONUS: Test MUESTRAS_PELIGROSAS:");
        List<MuestraForense> peligrosas = muestraDAO.obtenerMuestrasPeligrosas();
        for (MuestraForense m : peligrosas) {
            System.out.println("ID: " + m.getId() + " | Caso: " + m.getCodigoCaso() + " | Pais: " + m.getCentro().getPais() + " | Riesgo: " + m.getInforme().getNivelRiesgo());
        }
    }
}