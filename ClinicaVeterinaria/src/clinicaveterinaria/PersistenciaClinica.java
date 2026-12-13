package clinicaveterinaria;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class PersistenciaClinica{
    private static final String ARCHIVO = "clinica.dat";
    
    public static void guardarDatos(GestorClinicaVeterinaria gestor) throws IOException{
        ObjectOutputStream salida = null;
        
        try{
            salida = new ObjectOutputStream(new FileOutputStream(ARCHIVO));
            salida.writeObject(gestor);
        }finally {
            if (salida != null){
                salida.close();
            }
        }
    }
    
    public static GestorClinicaVeterinaria cargarDatos() throws IOException, ClassNotFoundException{
        ObjectInputStream entrada = null;
        
        try{
            entrada = new ObjectInputStream(new FileInputStream(ARCHIVO));
            return (GestorClinicaVeterinaria) entrada.readObject();
        }catch(FileNotFoundException e) {
            return new GestorClinicaVeterinaria();
        }finally{
            if (entrada != null){
                entrada.close();
            }
        }
    }
}