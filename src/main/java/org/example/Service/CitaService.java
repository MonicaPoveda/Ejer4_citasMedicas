package org.example.Service;
// Esta capa contiene la logica de negocio del sistema
import org.example.Modelo.EstadoCita;
import org.example.Modelo.Cita;


import java.util.List;

public interface CitaService {
    // se declara los metodos que una clase debe implementar
    // donde se definen las operaciones del sistema relacionadas con las citas


    Cita RegistrarCita(String nombrePaciente, String fechaAgendamiento);
    // metodo para registrar una nueva cita quien recibe el nombre del paciente y la fecha de agendar

    boolean cambiarEstado(Cita pedido, EstadoCita nuevoEstado);
    // metodo q permite modificar el estado de una cita recibe la cita y el nuevo estado
    // retorna true si el cambio fue exitoso, false en caso contrario

    void eliminarCita(Cita cita);
    // metodo q permite eliminar una cita del sistema

    List<Cita> listaCitas();
    //devuelve una lista con todas las citas registradas

    Cita buscarPorId(Long id);
    // Permite buscar una cita por su id unico

}