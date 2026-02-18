//meter logica a lo que queremos hacer
//reglas de negocio
//no imprime nada, solo la logica
package org.example.Service;

import org.example.Modelo.Cita;
import org.example.Modelo.EstadoCita;

import java.util.ArrayList;

import java.util.List;

public class CitaServiceImpl implements CitaService {
    // aqui es como funcionan realmente los metodos declarados en la interfaz
    private List<Cita> listaCitas=new ArrayList<>();
    //se crea un lista donde se almacenan las citas registradas en memoria
    private Long contadorID=7463L;
    //contador para generar IDs automaticos e incrementales apartir en este caso del 7464

    @Override
    public Cita RegistrarCita( String nombrePaciente, String fechaAgendamiento) {
        contadorID++;
        Cita cita = new Cita(contadorID,nombrePaciente,fechaAgendamiento);
        //se crea una cita ya con el IDgenerado
        listaCitas.add(cita);
        //ya estando creada se agrega a la lista
        return cita;
        //retorna la cita que se registra
    }
//aqui van REGLAS DE NEGOCIO
    //EN este caso es que una cita CANCELADA no podia cambiarse a ATENDIDA

    @Override
    public boolean cambiarEstado(Cita cita, EstadoCita nuevoEstado){

        if(cita.getEstado() == EstadoCita.CANCELADA && nuevoEstado == EstadoCita.ATENDIDA){
            return false; // no puede hacer el cambio por que ya estaba cancelada
        }

        cita.setEstado(nuevoEstado); //si es valida la regla, se actualiza el estado
        return true; // cambio exitoso
    }
    @Override
    public void eliminarCita(Cita cita){
        listaCitas.remove(cita); //elimina la cita de la lista de citas
    }

    @Override
    public List<Cita> listaCitas() {
        return listaCitas;//devuelve todas las citas que estan registradas
    }

    @Override
    public Cita buscarPorId(Long id) {
        //se recorre la lista para buscar una cita identificandolo por el ID que es unico por cada paciente
        for (Cita cita : listaCitas) {
            if (cita.getId().equals(id)) {
                return cita; //aqui retorna la cita que fue encontrada con el ID
            }
        }
        return null; //retorna un null si no se encuentra la cita
    }

}
