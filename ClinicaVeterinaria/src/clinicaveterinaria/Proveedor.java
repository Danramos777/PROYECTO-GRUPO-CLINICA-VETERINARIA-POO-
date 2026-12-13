package clinicaveterinaria;

public class Proveedor {
    private String empresa;
    private Medicina medicina;
    private int cantidadMensual;
    private String identificador;

    public Proveedor(String empresa, Medicina medicina, int cantidadMensual, String identificador) {
        this.medicina = medicina;
        this.cantidadMensual = cantidadMensual;
        this.identificador = identificador;
    }

    public Medicina getMedicina() {
        return medicina;
    }
    public String getEmpresa() {
        return empresa;
    }
    public int getCantidadMensual() {
        return cantidadMensual;
    }
    public String getIdentificador() {
        return identificador;
    }
}