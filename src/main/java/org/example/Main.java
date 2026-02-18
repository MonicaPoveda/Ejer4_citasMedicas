package org.example;

import org.example.Controlador.CitaController;
import org.example.Modelo.Cita;
import org.example.Modelo.EstadoCita;
import org.example.Service.CitaService;
import org.example.Service.CitaServiceImpl;
import org.example.View.CitaView;



import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in); /// Se crea un objeto Scanner para capturar datos ingresados por el usuario
        CitaService service = new CitaServiceImpl();
        /// Se crea la implementacion del servicio
        /// logica del negocio (reglas y manejo de datos)

        CitaView view = new CitaView(); ///Se crea la vista
        /// y es la encargada de mostrar la informacion en consola

        CitaController controller = new CitaController(service, view);
        /// Se crea el controlador
        /// Recibe el service y la view mediante inyección de dependencias
        /// El controlador conecta la logica del negocio con la vista

        int opmenu;

        do {
            System.out.println("""
                    
                    ++++++++++++++++++ SISTEMA DE GESTION DE CITAS ++++++++++++++++++
                    
                    1. REGISTRAR NUEVA CITA
                    2. LISTAR TODAS LAS CITAS
                    3. CAMBIAR ESTADO DE UNA CITA
                    4. ELIMINAR UNA CITA
                    5. SALIR
                    
                    ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
                    """);

            opmenu = teclado.nextInt();
            teclado.nextLine();

            switch (opmenu) {

                case 1 -> {

                    System.out.println("***** REGISTRAR NUEVA CITA *****");
                    System.out.println("Ingrese nombre del paciente:");
                    String nombre = teclado.nextLine();

                    System.out.println("Ingrese la fecha de la cita (dd/MM/yyyy):");
                    String fecha = teclado.nextLine();
                    controller.RegistrarCita(nombre, fecha); //se registra la cita mediante el controladorCia recibe nombre y fecfa
                }

                case 2 -> {
                    System.out.println("***** LISTADO DE CITAS *****");
                    controller.listarCitas();
                }

                case 3 -> {
                    System.out.println("***** CAMBIAR ESTADO DE CITA *****");
                    System.out.println("Ingrese ID de la cita:");
                    Long id = teclado.nextLong();
                    teclado.nextLine();

                    Cita cita = controller.buscarPorId(id); //Se busca la cita en el sistema usando el Controller por ID

                    if (cita != null) { // valida que la cita exista

                        System.out.println("""
                                SELECCIONE NUEVO ESTADO:
                                1. PROGRAMADA
                                2. CANCELADA
                                3. ATENDIDA
                                """);

                        int opcionEstado = teclado.nextInt();
                        teclado.nextLine(); //captura la opc del usua

                        EstadoCita nuevoEstado = null; //Se declara la variable que almacenara el nuevo estado

                        switch (opcionEstado) { //captura la opcion del usuario anterior y valida los posibles casos
                            case 1 -> { //si es 1, el nuevo estado sera programada etc
                                nuevoEstado = EstadoCita.PROGRAMADA;
                            }
                            case 2 -> {
                                nuevoEstado = EstadoCita.CANCELADA;
                            }
                            case 3 -> {
                                nuevoEstado = EstadoCita.ATENDIDA;
                            }
                            default -> System.out.println("Estado no valido.");
                        }   //se convierte la opcion numerica en un valor del enum EstadoCita

                        if (nuevoEstado != null) { //preg, si la variable si tiene un valor y no esta vacia
                            controller.cambiarEstado(cita, nuevoEstado);
                        } //  llama al Controller para aplicar el cambio
                        // La regla de negocio se valida en la capa Service

                    } else {
                        System.out.println("Cita no encontrada."); //mensaje cuando la cita no se encuentra
                    }
                }

                case 4 -> {
                    System.out.println("***** ELIMINAR CITA *****");
                    System.out.println("Ingrese ID de la cita:");
                    Long id = teclado.nextLong();
                    teclado.nextLine();
                    //se solicta a usu el ID para poder buscar la cita q desea eliminar

                    Cita cita = controller.buscarPorId(id); // busca la cita usando el Controller

                    if (cita != null) {
                        controller.eliminarCita(cita);
                        // Si la cita existe, se llama al Controller para eliminarla
                        // La eliminacion real se realiza en la capa Service
                    } else {
                        System.out.println("Cita no encontrada."); //mensaje si el ID ingresado no corresponde a ninguna cita
                    }
                }

                case 5 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("------ OPCION NO VALIDA ------"); //usuario ingresa una opcion incorrecta
            }

        } while (opmenu != 5); //se repite el MENU  mientras la opcion seleccionada no sea 5
    }
}