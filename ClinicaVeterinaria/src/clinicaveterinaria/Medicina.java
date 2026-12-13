package clinicaveterinaria;

public class Medicina {
    private String nombreMedicina;

    public Medicina(String nombreMedicina, String dosis) {
        this.nombreMedicina = nombreMedicina;
    }

    public String getNombreMedicina() {
        return nombreMedicina;
    }
}