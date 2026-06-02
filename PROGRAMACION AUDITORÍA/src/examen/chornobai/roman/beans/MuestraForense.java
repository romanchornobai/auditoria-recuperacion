package examen.chornobai.roman.beans;

import java.sql.Date;

public class MuestraForense {
    private int id;
    private String codigoCaso;
    private String tipoMuestra;
    private Date fechaRecogida;
    private String estadoCustodia;
    private CentroForense centro;
    private InformeForense informe;

    public MuestraForense() {}

    public MuestraForense(int id, String codigoCaso, String tipoMuestra, Date fechaRecogida, String estadoCustodia, CentroForense centro, InformeForense informe) {
        this.id = id;
        this.codigoCaso = codigoCaso;
        this.tipoMuestra = tipoMuestra;
        this.fechaRecogida = fechaRecogida;
        this.estadoCustodia = estadoCustodia;
        this.centro = centro;
        this.informe = informe;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodigoCaso() { return codigoCaso; }
    public void setCodigoCaso(String codigoCaso) { this.codigoCaso = codigoCaso; }
    public String getTipoMuestra() { return tipoMuestra; }
    public void setTipoMuestra(String tipoMuestra) { this.tipoMuestra = tipoMuestra; }
    public Date getFechaRecogida() { return fechaRecogida; }
    public void setFechaRecogida(Date fechaRecogida) { this.fechaRecogida = fechaRecogida; }
    public String getEstadoCustodia() { return estadoCustodia; }
    public void setEstadoCustodia(String estadoCustodia) { this.estadoCustodia = estadoCustodia; }
    public CentroForense getCentro() { return centro; }
    public void setCentro(CentroForense centro) { this.centro = centro; }
    public InformeForense getInforme() { return informe; }
    public void setInforme(InformeForense informe) { this.informe = informe; }
}