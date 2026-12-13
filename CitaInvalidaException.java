package clinicaveterinaria;

public class CitaInvalidaException extends Exception{
    public CitaInvalidaException(String mensaje){
        super(mensaje);
    }
}