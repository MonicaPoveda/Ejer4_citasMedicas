package org.example.Modelo;

public class Cita {

    //ATRIBUTOS DE LA CITA
    private Long idGenerado;
    private String nombrePaciente;
    private String FechaAgendamiento;
    private EstadoCita estado;
    //CONSTRUCTOR VACIO
    public Cita() {
    }
    //CONSTRUCTORES
    public Cita(Long id, String nombrePaciente, String FechaAgendamiento) {
        this.idGenerado = id;
        this.nombrePaciente = nombrePaciente;
        this.FechaAgendamiento = FechaAgendamiento;
        this.estado = EstadoCita.PROGRAMADA; // Cuando se crea una nueva cita, automaticamente su estado inicial es PROGRAMADA
    }
    //GETTERS Y SETTERS


    public Long getId() {
        return idGenerado;
    }

    public void setId(Long id) {
        this.idGenerado = id;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getFechaAgendamiento() {
        return FechaAgendamiento;
    }

    public void setFechaAgendamiento(String fechaAgendamiento) {
        this.FechaAgendamiento = fechaAgendamiento;
    }

    public EstadoCita getEstado() {
        return estado;
    }// devuelve el estado actual de la cita

    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }// se puede cambiar el estado de la cita  CANCELADA o ATENDIDA

    //TO STRING

    @Override
    public String toString() {
        return "Cita{" +
                "id=" + idGenerado +
                ", nombrePaciente='" + nombrePaciente + '\'' +
                ", FechaAgendamiento=" + FechaAgendamiento +
                ", estado=" + estado +
                '}';
    }



}