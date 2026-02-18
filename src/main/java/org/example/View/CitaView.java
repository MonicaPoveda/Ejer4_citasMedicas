package org.example.View;//Esta capa se encarga unicamente de mostrar informacion al usuario

import org.example.Modelo.Cita;

public class CitaView {
    //MUESTRA la informacion en consola y no contiene
// logica de negocio
    public void mostrarCita(Cita cita){

        System.out.println("*-*-*-*-*-*-*-*-*CITA-*-*-*-*-*-*-*-*-*-*-*-");

        System.out.println("ID Generado : " + cita.getId());//MUESRA ID DE CITA
        System.out.println("Paciente : " + cita.getNombrePaciente());//MUESTRA ELNOMBRE DEL PACIENTE
        System.out.println("Fecha : " + cita.getFechaAgendamiento());//MUESTRA LA FECHA QUE AGENDA
        System.out.println("Estado: " + cita.getEstado());//MUESTRA EL ESTADO ACTUAL DE LA CITA


    }


    public void mostrarMensaje(String mensaje){
        //metodo generico para mostrar cualquier mensaje en pantalla
        System.out.println(mensaje);
    }





}