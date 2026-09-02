package ni.edu.uam.reto2kyr.modelos;

public class LoteCafe {
    private String idLote;
    private String productor;
    private double quintales;
    private String variedad;
    private String fechaRecepcion;

    public LoteCafe(String idLote, String productor, double quintales, String variedad, String fechaRecepcion) {
        this.idLote = idLote;
        this.productor = productor;
        this.quintales = quintales;
        this.variedad = variedad;
        this.fechaRecepcion = fechaRecepcion;
    }
    public void setQuintales(double quintales) {
        this.quintales = quintales;
    }

    public String getIdLote() { return idLote; }
    public String getProductor() { return productor; }
    public double getQuintales() { return quintales; }
    public String getVariedad() { return variedad; }
    public String getFechaRecepcion() { return fechaRecepcion; }
}

