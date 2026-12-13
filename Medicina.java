package clinicaveterinaria;

import java.io.Serializable;

public class Medicina implements Serializable{
    private String nombreMedicina;

    public Medicina(String nombreMedicina) {
        this.nombreMedicina = nombreMedicina;
    }

    public String getNombreMedicina() {
        return nombreMedicina;
    }
}
