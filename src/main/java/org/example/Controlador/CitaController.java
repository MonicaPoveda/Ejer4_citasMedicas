package org.example.Controlador;
//Esta capa conecta la Vista (View) con el Servicio (Service).
import org.example.Modelo.Cita;
import org.example.Modelo.EstadoCita;
import org.example.Service.CitaService;
import org.example.View.CitaView;


import java.util.List;

public class CitaController { //es la clase encargada de coordinar la
// comunicacion entre la Vista y el Servicio dentro de la arquitectura por capas


    private final CitaService service;// Referencia a la capa Service (donde está la logica del negocio)
    private final CitaView view;// Referencia a la capa View (donde se muestra la informacion)


    public CitaController(CitaService service, CitaView view) {
        this.service = service;
        this.view = view;
    }//Constructor que recibe las dependencias-inyeccion de dependencias


    // ================= REGISTRAR CITA =================
    public Cita RegistrarCita(String nombrePaciente, String fechaAgendaiento) {
        Cita cita = service.RegistrarCita(nombrePaciente, fechaAgendaiento);// Llama al Service para crear la cita
        view.mostrarMensaje("CITA REGISTRADA     ESTADO: | " + cita.getEstado() + "|");//Muestra mensaje en la vista
        return cita;//retorna la cita q se ha creado
    }

    // ================= LISTAR CITAS =================
    public void listarCitas() {

        List<Cita> citas = service.listaCitas();//Obtiene todas las citas desde el Service
        if (citas.isEmpty()) { // Si la lista esta vacia, muestra mensaje
            view.mostrarMensaje("No hay citas registradas.");
        } else {
            for (Cita c : citas) {
                view.mostrarCita(c);
            } // sino, Si hay citas, las muestra una por una
        }
    }

    // ================= CAMBIAR ESTADO =================
    public void cambiarEstado(Cita cita, EstadoCita nuevoEstado) {

        boolean cambiado = service.cambiarEstado(cita, nuevoEstado);//llama al Service para aplicar la regla de negocio
        if (cambiado) {
            view.mostrarMensaje("Estado cambiado a: " + nuevoEstado);
        } else {
            view.mostrarMensaje("No se puede cambiar de CANCELADA a ATENDIDA");
        }// mensaje cuando la regla de negocio impide el cambio
    }
    // ================= ELIMINAR CITA =================
    public void eliminarCita(Cita cita) {
        service.eliminarCita(cita);//Solicita al Service eliminar la cita
        view.mostrarMensaje("La cita fue eliminada correctamente");//confirma la accion en la vista
    }

    // ================= BUSCAR POR ID =================
    public Cita buscarPorId(Long id) {
        return service.buscarPorId(id);
        // devuelve la cita encontrada
        //aqui no imprime nada, solo retorna el resultado
    }



}
