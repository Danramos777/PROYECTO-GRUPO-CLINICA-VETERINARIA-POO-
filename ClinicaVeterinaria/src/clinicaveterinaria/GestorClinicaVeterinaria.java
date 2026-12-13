package clinicaveterinaria;

import java.io.Serializable;
import java.util.ArrayList;

public class GestorClinicaVeterinaria implements Serializable{

    private ArrayList<Cliente> clientes;
    private ArrayList<Veterinario> veterinarios;
    private ArrayList<Cita> citas;
    private ArrayList<Proveedor> proveedores;

    public GestorClinicaVeterinaria() {
        this.clientes = new ArrayList<>();
        this.veterinarios = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.proveedores = new ArrayList<>();
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public ArrayList<Veterinario> getVeterinarios() {
        return new ArrayList<>(veterinarios);
    }

    public ArrayList<Cita> getCitas() {
        return new ArrayList<>(citas);
    }

    public ArrayList<Proveedor> getProveedores() {
        return new ArrayList<>(proveedores);
    }

    public boolean registrarProveedor(Proveedor proveedor) {
        if (proveedor == null || proveedor.getEmpresa() == null || proveedor.getEmpresa().trim().isEmpty()
                || proveedor.getMedicina() == null || proveedor.getMedicina().getNombreMedicina() == null
                || proveedor.getMedicina().getNombreMedicina().trim().isEmpty()
                || proveedor.getIdentificador() == null || proveedor.getIdentificador().trim().isEmpty()
                || proveedor.getCantidadMensual() <= 0
                || buscarProveedor(proveedor.getIdentificador()) != null) {
            return false;
        }
        proveedores.add(proveedor);
        return true;
    }

    public Proveedor buscarProveedor(String identificador) {
        if (identificador == null) {
            return null;
        }
        for (Proveedor proveedor : proveedores) {
            if (identificador.equals(proveedor.getIdentificador())) {
                return proveedor;
            }
        }
        return null;
    }

    public boolean registrarCliente(Cliente cliente) {
        if (cliente == null || cliente.getNumeroCedula() == null
                || cliente.getNumeroCedula().trim().isEmpty()
                || buscarCliente(cliente.getNumeroCedula()) != null) {
            return false;
        }
        clientes.add(cliente);
        return true;
    }

    public Cliente buscarCliente(String numeroCedula) {
        if (numeroCedula == null) {
            return null;
        }
        for (Cliente cliente : clientes) {
            if (numeroCedula.equals(cliente.getNumeroCedula())) {
                return cliente;
            }
        }
        return null;
    }

    public Veterinario buscarVeterinario(String codigoLicencia) {
        if (codigoLicencia == null) {
            return null;
        }
        for (Veterinario veterinario : veterinarios) {
            if (codigoLicencia.equals(veterinario.getCodigoLicencia())) {
                return veterinario;
            }
        }
        return null;
    }

    public boolean registrarVeterinario(Veterinario veterinario) {
        if (veterinario == null || veterinario.getCodigoLicencia() == null
                || veterinario.getCodigoLicencia().trim().isEmpty()
                || buscarVeterinario(veterinario.getCodigoLicencia()) != null) {
            return false;
        }
        veterinarios.add(veterinario);
        return true;
    }

    private boolean veterinarioDisponible(Cita nuevaCita) {
        for (Cita cita : citas) {
            boolean mismoVeterinario = cita.getVeterinario().getCodigoLicencia()
                    .equals(nuevaCita.getVeterinario().getCodigoLicencia());
            boolean mismaFechaHora = cita.getFechaHora().equals(nuevaCita.getFechaHora());
            boolean citaActiva = "Pendiente".equals(cita.getEstado()) || "Confirmada".equals(cita.getEstado());

            if (mismoVeterinario && mismaFechaHora && citaActiva) {
                return false;
            }
        }
        return true;
    }

    public boolean agendarCita(Cita cita) throws CitaInvalidaException{
        if (cita == null){
            throw new CitaInvalidaException("Debe ingresar una cita.");
        }
        if(cita.getIdCita() <= 0){
            throw new CitaInvalidaException("ID Debe ser mayor que cero.");
        }
        if(cita.getMascota() == null){
            throw new CitaInvalidaException("Debe ingresar una mascota.");
        }
        if(cita.getVeterinario() == null){
            throw new CitaInvalidaException("Debe ingresar un veterinario.");
        }
        if(cita.getFechaHora() == null || cita.getFechaHora().trim().isEmpty()){
            throw new CitaInvalidaException("Debe ingresar una fecha y hora.");
        }
        if(buscarCita(cita.getIdCita()) != null) {
            throw new CitaInvalidaException("Ya existe una cita con ese ID.");
        }
        
        Cliente propietario = cita.getMascota().getPropietario();
        
        if (propietario == null) {
            throw new CitaInvalidaException("La mascota no tiene propietario.");
        }
        
        Cliente clienteRegistrado = buscarCliente(propietario.getNumeroCedula());
        
        if (clienteRegistrado == null|| clienteRegistrado.buscarMascota(cita.getMascota().getIdMascota()) != cita.getMascota()) {
            throw new CitaInvalidaException("La mascota no tiene propietario registrado.");
        }
        if (buscarVeterinario(cita.getVeterinario().getCodigoLicencia()) != cita.getVeterinario()) {
            throw new CitaInvalidaException("El veterinario no está registrado.");
        }
        if (!veterinarioDisponible(cita)) {
            throw new CitaInvalidaException("El veterinario no tiene disponible una cita.");
        }
        citas.add(cita);
        return true;
    }

    public Cita buscarCita(int idCita) {
        for (Cita cita : citas) {
            if (cita.getIdCita() == idCita) {
                return cita;
            }
        }
        return null;
    }

    public boolean registrarConsulta(int idCita, Consulta consulta) {
        Cita cita = buscarCita(idCita);
        if (cita == null || consulta == null || consulta.getCita() != cita
                || consulta.getIdConsulta() <= 0 || consulta.getCosto() < 0) {
            return false;
        }
        if (!cita.registrarConsulta(consulta)) {
            return false;
        }
        cita.getMascota().agregarConsulta(consulta);
        return true;
    }

    public boolean eliminarCita(int idCita) {
        for (int i = 0; i < citas.size(); i++) {
            Cita cita = citas.get(i);
            if (cita.getIdCita() == idCita && "Cancelada".equals(cita.getEstado())) {
                citas.remove(i);
                return true;
            }
        }
        return false;
    }
}
