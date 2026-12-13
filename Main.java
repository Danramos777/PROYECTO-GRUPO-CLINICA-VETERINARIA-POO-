package clinicaveterinaria;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorClinicaVeterinaria gestor;
        
        try{
            gestor = PersistenciaClinica.cargarDatos();
            System.out.println("Datos de la clinica cargados correctamente.");
        } catch(IOException | ClassNotFoundException e){
            javax.swing.JOptionPane.showMessageDialog(null, "No se pueden cargar los datos: " + e.getMessage(), "Error de carga", javax.swing.JOptionPane.ERROR_MESSAGE);
            sc.close();
            return;
        }
        
        int opcion;

        do {
            System.out.println("\n==================================");
            System.out.println("      CLINICA VETERINARIA");
            System.out.println("==================================");
            System.out.println("1. Modulo de clientes");
            System.out.println("2. Modulo de veterinarios");
            System.out.println("3. Modulo de mascotas");
            System.out.println("4. Modulo de citas");
            System.out.println("5. Modulo de consultas");
            System.out.println("6. Modulo de proveedores");
            System.out.println("0. Salir");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione un modulo: ");

            switch (opcion) {
                case 1:
                    menuClientes(sc, gestor);
                    break;
                case 2:
                    menuVeterinarios(sc, gestor);
                    break;
                case 3:
                    menuMascotas(sc, gestor);
                    break;
                case 4:
                    menuCitas(sc, gestor);
                    break;
                case 5:
                    menuConsultas(sc, gestor);
                    break;
                case 6:
                    menuProveedores(sc, gestor);
                    break;
                case 0:
                    guardarDatos(gestor);
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void menuClientes(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("          MODULO DE CLIENTES");
            System.out.println("==================================");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar cliente");
            System.out.println("3. Listar clientes");
            System.out.println("4. Modificar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarCliente(sc, gestor);
                    break;
                case 2:
                    consultarCliente(sc, gestor);
                    break;
                case 3:
                    listarClientes(gestor);
                    break;
                case 4:
                    System.out.println("La modificacion de clientes no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 5:
                    System.out.println("La eliminacion de clientes no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void menuVeterinarios(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("        MODULO DE VETERINARIOS");
            System.out.println("==================================");
            System.out.println("1. Registrar veterinario");
            System.out.println("2. Consultar veterinario");
            System.out.println("3. Listar veterinarios");
            System.out.println("4. Modificar veterinario");
            System.out.println("5. Eliminar veterinario");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarVeterinario(sc, gestor);
                    break;
                case 2:
                    consultarVeterinario(sc, gestor);
                    break;
                case 3:
                    listarVeterinarios(gestor);
                    break;
                case 4:
                    System.out.println("La modificacion de veterinarios no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 5:
                    System.out.println("La eliminacion de veterinarios no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void menuMascotas(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("           MODULO DE MASCOTAS");
            System.out.println("==================================");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Consultar mascota");
            System.out.println("3. Listar mascotas");
            System.out.println("4. Modificar mascota");
            System.out.println("5. Eliminar mascota");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarMascota(sc, gestor);
                    break;
                case 2:
                    consultarMascota(sc, gestor);
                    break;
                case 3:
                    listarMascotas(gestor);
                    break;
                case 4:
                    System.out.println("La modificacion de mascotas no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 5:
                    eliminarMascota(sc, gestor);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void menuCitas(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("            MODULO DE CITAS");
            System.out.println("==================================");
            System.out.println("1. Agendar cita");
            System.out.println("2. Consultar cita");
            System.out.println("3. Listar citas");
            System.out.println("4. Modificar estado de cita");
            System.out.println("5. Eliminar cita cancelada");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    agendarCita(sc, gestor);
                    break;
                case 2:
                    consultarCita(sc, gestor);
                    break;
                case 3:
                    listarCitas(gestor);
                    break;
                case 4:
                    gestionarCita(sc, gestor);
                    break;
                case 5:
                    eliminarCita(sc, gestor);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void menuConsultas(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("          MODULO DE CONSULTAS");
            System.out.println("==================================");
            System.out.println("1. Registrar consulta");
            System.out.println("2. Consultar historial medico");
            System.out.println("3. Modificar diagnostico o tratamiento");
            System.out.println("4. Eliminar consulta");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarConsulta(sc, gestor);
                    break;
                case 2:
                    consultarHistorial(sc, gestor);
                    break;
                case 3:
                    modificarConsulta(sc, gestor);
                    break;
                case 4:
                    System.out.println("La eliminacion de consultas no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void menuProveedores(Scanner sc, GestorClinicaVeterinaria gestor) {
        int opcion;
        do {
            System.out.println("\n==================================");
            System.out.println("         MODULO DE PROVEEDORES");
            System.out.println("==================================");
            System.out.println("1. Registrar proveedor");
            System.out.println("2. Consultar proveedor");
            System.out.println("3. Listar proveedores");
            System.out.println("4. Modificar proveedor");
            System.out.println("5. Eliminar proveedor");
            System.out.println("0. Volver al menu principal");
            System.out.println("==================================");

            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarProveedor(sc, gestor);
                    break;
                case 2:
                    consultarProveedor(sc, gestor);
                    break;
                case 3:
                    listarProveedores(gestor);
                    break;
                case 4:
                    System.out.println("La modificacion de proveedores no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 5:
                    System.out.println("La eliminacion de proveedores no esta disponible con los metodos actuales del proyecto.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void registrarCliente(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- REGISTRAR CLIENTE ---");
        String cedula = leerTexto(sc, "Cedula: ");
        String nombre = leerTexto(sc, "Nombre completo: ");
        String telefono = leerTexto(sc, "Telefono: ");
        String correo = leerTexto(sc, "Correo electronico: ");
        Cliente cliente = new Cliente(cedula, nombre, telefono, correo);
        if (gestor.registrarCliente(cliente)) {
            System.out.println("Cliente registrado correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo registrar el cliente.");
        }
    }

    private static void consultarCliente(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CONSULTAR CLIENTE ---");
        String cedula = leerTexto(sc, "Ingrese la cedula del cliente: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
        } else {
            mostrarInformacion(cliente);
        }
    }

    private static void listarClientes(GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CLIENTES REGISTRADOS ---");
        if (gestor.getClientes().isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente cliente : gestor.getClientes()) {
            mostrarInformacion(cliente);
            System.out.println("----------------------------");
        }
    }

    private static void registrarVeterinario(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- REGISTRAR VETERINARIO ---");
        String cedula = leerTexto(sc, "Cedula: ");
        String nombre = leerTexto(sc, "Nombre completo: ");
        String telefono = leerTexto(sc, "Telefono: ");
        String correo = leerTexto(sc, "Correo electronico: ");
        String especialidad = leerTexto(sc, "Especialidad: ");
        String licencia = leerTexto(sc, "Codigo de licencia: ");
        Veterinario veterinario = new Veterinario(especialidad, licencia, cedula, nombre, telefono, correo);
        if (gestor.registrarVeterinario(veterinario)) {
            System.out.println("Veterinario registrado correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo registrar el veterinario.");
        }
    }

    private static void consultarVeterinario(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CONSULTAR VETERINARIO ---");
        String licencia = leerTexto(sc, "Ingrese el codigo de licencia: ");
        Veterinario veterinario = gestor.buscarVeterinario(licencia);
        if (veterinario == null) {
            System.out.println("Veterinario no encontrado.");
        } else {
            mostrarInformacion(veterinario);
        }
    }

    private static void listarVeterinarios(GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- VETERINARIOS REGISTRADOS ---");
        if (gestor.getVeterinarios().isEmpty()) {
            System.out.println("No hay veterinarios registrados.");
            return;
        }
        for (Veterinario veterinario : gestor.getVeterinarios()) {
            mostrarInformacion(veterinario);
            System.out.println("----------------------------");
        }
    }

    private static void registrarMascota(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- REGISTRAR MASCOTA ---");
        String cedula = leerTexto(sc, "Cedula del propietario: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("No existe ese cliente.");
            return;
        }
        int id = leerEntero(sc, "ID de la mascota: ");
        String nombre = leerTexto(sc, "Nombre: ");
        String especie = leerTexto(sc, "Especie: ");
        String raza = leerTexto(sc, "Raza: ");
        int anio = leerEntero(sc, "Anio de nacimiento: ");
        String sexo = leerTexto(sc, "Sexo: ");
        double peso = leerDouble(sc, "Peso en kg: ");
        if (id <= 0 || anio <= 0 || peso <= 0) {
            System.out.println("El ID, el anio de nacimiento y el peso deben ser mayores que cero.");
            return;
        }
        Mascota mascota = new Mascota(nombre, especie, raza, anio, sexo, peso, id);
        if (cliente.agregarMascota(mascota)) {
            System.out.println("Mascota registrada correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo registrar la mascota.");
        }
    }

    private static void consultarMascota(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CONSULTAR MASCOTA ---");
        String cedula = leerTexto(sc, "Cedula del propietario: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        int idMascota = leerEntero(sc, "ID de la mascota: ");
        Mascota mascota = cliente.buscarMascota(idMascota);
        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
        } else {
            mostrarInformacion(mascota);
        }
    }

    private static void listarMascotas(GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- MASCOTAS REGISTRADAS ---");
        boolean existenMascotas = false;
        for (Cliente cliente : gestor.getClientes()) {
            for (Mascota mascota : cliente.getMascotas()) {
                existenMascotas = true;
                System.out.println("Propietario: " + cliente.getNombreApellido());
                mostrarInformacion(mascota);
                System.out.println("----------------------------");
            }
        }
        if (!existenMascotas) {
            System.out.println("No hay mascotas registradas.");
        }
    }

    private static void eliminarMascota(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- ELIMINAR MASCOTA ---");
        String cedula = leerTexto(sc, "Cedula del propietario: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        int idMascota = leerEntero(sc, "ID de la mascota: ");
        if (cliente.eliminarMascota(idMascota)) {
            System.out.println("Mascota eliminada correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("Mascota no encontrada.");
        }
    }

    private static void agendarCita(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- AGENDAR CITA ---");
        String cedula = leerTexto(sc, "Cedula del propietario: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        int idMascota = leerEntero(sc, "ID de la mascota: ");
        Mascota mascota = cliente.buscarMascota(idMascota);
        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
            return;
        }
        String licencia = leerTexto(sc, "Codigo de licencia del veterinario: ");
        Veterinario veterinario = gestor.buscarVeterinario(licencia);
        if (veterinario == null) {
            System.out.println("Veterinario no encontrado.");
            return;
        }
        int idCita = leerEntero(sc, "ID de la cita: ");
        String fechaHora = leerTexto(sc, "Fecha y hora (AAAA-MM-DD HH:MM): ");
        String motivo = leerTexto(sc, "Motivo de la cita: ");
        Cita cita = new Cita(idCita, mascota, veterinario, fechaHora, motivo);
        try {
            if (gestor.agendarCita(cita)) {
                System.out.println("Cita agendada correctamente.");
                guardarDatos(gestor);
            }
        } catch (CitaInvalidaException e){
            javax.swing.JOptionPane.showMessageDialog(null, e.getMessage(), "Error al agendar una cita", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void consultarCita(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CONSULTAR CITA ---");
        int idCita = leerEntero(sc, "Ingrese el ID de la cita: ");
        Cita cita = gestor.buscarCita(idCita);
        if (cita == null) {
            System.out.println("Cita no encontrada.");
        } else {
            mostrarInformacion(cita);
            if (cita.getConsulta() != null) {
                System.out.println("Consulta asociada:");
                mostrarInformacion(cita.getConsulta());
            }
        }
    }

    private static void listarCitas(GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CITAS REGISTRADAS ---");
        if (gestor.getCitas().isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }
        for (Cita cita : gestor.getCitas()) {
            mostrarInformacion(cita);
            if (cita.getConsulta() != null) {
                System.out.println("Consulta asociada:");
                mostrarInformacion(cita.getConsulta());
            }
            System.out.println("----------------------------");
        }
    }

    private static void gestionarCita(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- MODIFICAR ESTADO DE CITA ---");
        int id = leerEntero(sc, "ID de la cita: ");
        Cita cita = gestor.buscarCita(id);
        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }
        System.out.println("1. Confirmar cita");
        System.out.println("2. Cancelar cita");
        int opcion = leerEntero(sc, "Seleccione una opcion: ");
        if (opcion == 1) {
            cita.confirmarCita();
            guardarDatos(gestor);
        } else if (opcion == 2) {
            cita.cancelarCita();
            guardarDatos(gestor);
        } else {
            System.out.println("Opcion no valida.");
            return;
        }
        System.out.println("Estado actual: " + cita.getEstado());
    }

    private static void eliminarCita(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- ELIMINAR CITA ---");
        int id = leerEntero(sc, "ID de la cita: ");
        Cita cita = gestor.buscarCita(id);
        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }
        if (!"Cancelada".equals(cita.getEstado())) {
            System.out.println("Solo se pueden eliminar citas que tengan el estado Cancelada.");
            System.out.println("Primero cancele la cita desde la opcion de modificar estado.");
            return;
        }
        if (gestor.eliminarCita(id)) {
            System.out.println("Cita eliminada correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo eliminar la cita.");
        }
    }

    private static void registrarConsulta(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- REGISTRAR CONSULTA ---");
        int idCita = leerEntero(sc, "ID de la cita: ");
        Cita cita = gestor.buscarCita(idCita);
        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }
        int idConsulta = leerEntero(sc, "ID de la consulta: ");
        String diagnostico = leerTexto(sc, "Diagnostico: ");
        String tratamiento = leerTexto(sc, "Tratamiento: ");
        double costo = leerDouble(sc, "Costo: ");
        String observaciones = leerTexto(sc, "Observaciones: ");
        if (idConsulta <= 0 || costo < 0) {
            System.out.println("El ID de la consulta debe ser mayor que cero y el costo no puede ser negativo.");
            return;
        }
        Consulta consulta = new Consulta(idConsulta, cita, diagnostico, tratamiento, costo, observaciones);
        if (gestor.registrarConsulta(idCita, consulta)) {
            System.out.println("Consulta registrada correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo registrar la consulta.");
        }
    }

    private static void modificarConsulta(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- MODIFICAR CONSULTA ---");
        int idCita = leerEntero(sc, "Ingrese el ID de la cita asociada: ");
        Cita cita = gestor.buscarCita(idCita);
        if (cita == null || cita.getConsulta() == null) {
            System.out.println("No se encontro una consulta para esa cita.");
            return;
        }
        Consulta consulta = cita.getConsulta();
        System.out.println("1. Modificar diagnostico");
        System.out.println("2. Modificar tratamiento");
        int opcion = leerEntero(sc, "Seleccione una opcion: ");
        if (opcion == 1) {
            String diagnostico = leerTexto(sc, "Nuevo diagnostico: ");
            consulta.actualizarDiagnostico(diagnostico);
            guardarDatos(gestor);
            System.out.println("Diagnostico actualizado correctamente.");
        } else if (opcion == 2) {
            String tratamiento = leerTexto(sc, "Nuevo tratamiento: ");
            consulta.actualizarTratamiento(tratamiento);
            guardarDatos(gestor);
            System.out.println("Tratamiento actualizado correctamente.");
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    private static void consultarHistorial(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- HISTORIAL MEDICO ---");
        String cedula = leerTexto(sc, "Cedula del propietario: ");
        Cliente cliente = gestor.buscarCliente(cedula);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        int idMascota = leerEntero(sc, "ID de la mascota: ");
        Mascota mascota = cliente.buscarMascota(idMascota);
        if (mascota == null) {
            System.out.println("Mascota no encontrada.");
            return;
        }
        mascota.mostrarHistorialMascota();
    }

    private static void registrarProveedor(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- REGISTRAR PROVEEDOR ---");
        String empresa = leerTexto(sc, "Ingrese el nombre de la empresa proveedora de medicina: ");
        String nombreMedicina = leerTexto(sc, "Ingrese el nombre de la medicina: ");
        int cantidad = leerEntero(sc, "Cantidad a solicitar mensualmente: ");
        String identificador = leerTexto(sc, "Identificador de la empresa: ");
        Medicina medicina = new Medicina(nombreMedicina);
        Proveedor proveedor = new Proveedor(empresa, medicina, cantidad, identificador);
        if (gestor.registrarProveedor(proveedor)) {
            System.out.println("Proveedor registrado correctamente.");
            guardarDatos(gestor);
        } else {
            System.out.println("No se pudo registrar el proveedor. Verifique los datos o el identificador.");
        }
    }

    private static void consultarProveedor(Scanner sc, GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- CONSULTAR PROVEEDOR ---");
        String identificador = leerTexto(sc, "Ingrese el identificador del proveedor: ");
        Proveedor proveedor = gestor.buscarProveedor(identificador);
        if (proveedor == null) {
            System.out.println("Proveedor no encontrado.");
        } else {
            mostrarProveedor(proveedor);
        }
    }

    private static void listarProveedores(GestorClinicaVeterinaria gestor) {
        System.out.println("\n--- PROVEEDORES REGISTRADOS ---");
        if (gestor.getProveedores().isEmpty()) {
            System.out.println("No hay proveedores registrados.");
            return;
        }
        for (Proveedor proveedor : gestor.getProveedores()) {
            mostrarProveedor(proveedor);
            System.out.println("----------------------------");
        }
    }

    private static void mostrarProveedor(Proveedor proveedor) {
        System.out.println("Empresa: " + proveedor.getEmpresa());
        System.out.println("Identificador: " + proveedor.getIdentificador());
        System.out.println("Medicina: " + proveedor.getMedicina().getNombreMedicina());
        System.out.println("Cantidad mensual: " + proveedor.getCantidadMensual());
    }

    private static void mostrarInformacion(IGestionable objeto) {
        System.out.println(objeto.mostrarInformacion());
    }

    private static void guardarDatos(GestorClinicaVeterinaria gestor){
        try{
            PersistenciaClinica.guardarDatos(gestor);
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(null, "No se pudieron guardar los datos: " + e.getMessage(), "Error de guardado", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static String leerTexto(Scanner sc, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El campo no puede quedar vacio.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un numero entero.");
            sc.nextLine();
            System.out.print(mensaje);
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.println("Debe ingresar un numero valido.");
            sc.nextLine();
            System.out.print(mensaje);
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }
}
