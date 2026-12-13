# Clínica Veterinaria

Sistema de gestión para una clínica veterinaria, desarrollado en Java como proyecto de Programación Orientada a Objetos. Funciona por consola mediante un menú principal y módulos independientes.

## Descripción

El programa permite administrar las operaciones básicas de una clínica veterinaria:

- Registrar y consultar clientes (dueños de mascotas) y veterinarios.
- Registrar mascotas asociadas a un cliente.
- Agendar citas entre una mascota y un veterinario, comprobando que el veterinario no tenga otra cita activa en la misma fecha y hora.
- Confirmar o cancelar citas.
- Registrar consultas asociadas a una cita, incluyendo diagnóstico, tratamiento, costo y observaciones.
- Registrar y consultar proveedores y las medicinas que suministran.
- Consultar listados e historiales médicos.

El menú principal organiza las operaciones en módulos de clientes, veterinarios, mascotas, citas, consultas y proveedores. Las operaciones disponibles en cada módulo dependen de los métodos implementados en el gestor de la clínica.

## Conceptos de POO aplicados

- **Clase abstracta:** `Persona`.
- **Herencia:** `Cliente` y `Veterinario` extienden de `Persona`.
- **Interfaz:** `IGestionable`, utilizada por las clases del modelo que presentan información.
- **Polimorfismo:** el método `mostrarInformacion()` permite presentar información de distintos objetos mediante la interfaz `IGestionable`.
- **Encapsulamiento:** atributos privados y métodos de acceso.
- **Colecciones:** uso de `ArrayList` para administrar los registros.

## Manejo de excepciones — Taller 3

El sistema incorpora manejo de excepciones para controlar situaciones que pueden ocurrir durante su ejecución.

- **Excepción personalizada:** `CitaInvalidaException`, que extiende de `Exception` y representa incumplimientos de las reglas de agendamiento de citas.
- **Lanzamiento y declaración:** se utilizan `throw` y `throws` en el proceso de agendamiento para comunicar las condiciones que impiden registrar una cita.
- **Captura de excepciones:** `try` y `catch` permiten atender la excepción desde el flujo de interacción del programa.
- **Mensajes al usuario:** `JOptionPane.showMessageDialog()` muestra el motivo del error mediante una ventana emergente.
- **Validación de entradas:** los métodos de lectura comprueban que los datos ingresados correspondan al tipo esperado y solicitan nuevamente la información cuando es inválida.

## Persistencia de datos — Taller 4

El proyecto incorpora serialización de objetos para conservar la información de la clínica mediante el archivo `clinica.dat`.

- **Clases serializables:** `GestorClinicaVeterinaria`, `Persona`, `Mascota`, `Cita`, `Consulta`, `Proveedor` y `Medicina` implementan `Serializable`. `Cliente` y `Veterinario` heredan esta capacidad de `Persona`.
- **Clase de persistencia:** `PersistenciaClinica` centraliza las operaciones de almacenamiento y recuperación.
- **Guardado:** `guardarDatos()` escribe el objeto `GestorClinicaVeterinaria` en `clinica.dat` mediante `ObjectOutputStream`.
- **Carga:** `cargarDatos()` recupera el gestor mediante `ObjectInputStream`.
- **Primera ejecución:** si el archivo todavía no existe, se inicializa un gestor vacío para permitir el inicio del sistema.
- **Manejo de archivos:** se contemplan excepciones como `IOException`, `FileNotFoundException` y `ClassNotFoundException`, y se cierran los flujos utilizados.

El archivo `clinica.dat` se genera en el directorio de trabajo desde el que se ejecuta el programa. Para que los cambios permanezcan, `Main` debe cargar el gestor al iniciar y llamar a `guardarDatos()` después de cada operación que registre, modifique o elimine información.

## Estructura del proyecto

```text
ClinicaVeterinaria/
└── src/clinicaveterinaria/
    ├── Main.java                      # Menú, interacción y flujo principal
    ├── GestorClinicaVeterinaria.java  # Lógica de gestión y reglas del sistema
    ├── PersistenciaClinica.java       # Guardado y recuperación de objetos
    ├── CitaInvalidaException.java     # Excepción personalizada para citas
    ├── Persona.java                   # Clase abstracta
    ├── Cliente.java                   # Datos del cliente y sus mascotas
    ├── Veterinario.java               # Datos del veterinario
    ├── Mascota.java                   # Datos e historial de la mascota
    ├── Cita.java                      # Información y estado de las citas
    ├── Consulta.java                  # Diagnóstico y tratamiento
    ├── Proveedor.java                 # Datos del proveedor
    ├── Medicina.java                  # Información de la medicina
    └── IGestionable.java              # Interfaz del modelo

clinica.dat                            # Archivo generado para persistencia
```

## Tecnologías utilizadas

- Java (JDK).
- NetBeans IDE (proyecto Ant).
- Git y GitHub para el control de versiones.
- Java Swing (`JOptionPane`) para mostrar mensajes emergentes de error.
- Serialización de objetos de Java para la persistencia en archivos `.dat`.

## Instrucciones de ejecución

### Con NetBeans

1. Clona o descarga el repositorio.
2. En NetBeans, selecciona **File → Open Project** y abre la carpeta `ClinicaVeterinaria`.
3. Ejecuta **Clean and Build** para compilar el proyecto.
4. Ejecuta el proyecto con **Run** o presiona `F6`.
5. Utiliza los módulos del menú que aparece en la consola de salida.

El proyecto está configurado con nivel de Java 26 en NetBeans. Si se utiliza un JDK de otra versión, revisa **Properties → Sources** y ajusta **Source/Binary Format** a una versión compatible instalada en el equipo.

### Desde la terminal

Desde la carpeta `ClinicaVeterinaria`, con el JDK instalado, ejecuta los comandos por separado:

```bash
mkdir out
javac -encoding UTF-8 -d out src/clinicaveterinaria/*.java
java -cp out clinicaveterinaria.Main
```

## Uso básico

Para agendar una cita, registra primero la información necesaria:

1. Ingresa al módulo de clientes y registra al propietario.
2. Ingresa al módulo de veterinarios y registra al profesional (se identifica por su código de licencia).
3. Ingresa al módulo de mascotas y registra una mascota asociada a la cédula del cliente.
4. Ingresa al módulo de citas y agenda la cita utilizando la cédula del cliente, el ID de la mascota y el código de licencia del veterinario.

## Archivos de persistencia

El archivo `clinica.dat` almacena el objeto gestor y sus registros relacionados. No es necesario crear manualmente el archivo: se genera cuando el sistema realiza el primer guardado. En ejecuciones posteriores, el programa puede recuperar la información almacenada, siempre que `Main` invoque la carga al inicio y guarde los cambios realizados.

## Autor

**Nombre del estudiante:** Daniel Ramos Vergara

**Materia:** Programación Orientada a Objetos
