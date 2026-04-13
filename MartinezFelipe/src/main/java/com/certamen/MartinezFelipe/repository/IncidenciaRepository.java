package com.certamen.MartinezFelipe.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.certamen.MartinezFelipe.model.Incidencia;

@Repository
public class IncidenciaRepository {
    private List<Incidencia> incidencias= new ArrayList<>();

    public List<Incidencia> listaIncidencias(){
        return incidencias;
    }

    public Incidencia crearIncidencia(Incidencia incidencia){
        incidencias.add(incidencia);
        return incidencia;
    }

    public Incidencia buscarporId(int id){
        for (Incidencia incidencia : incidencias) {
            if(incidencia.getId()==id){
                return incidencia;
            }
        }
        return null;
    }

    public Incidencia buscarporFecha(String fecha){
        for (Incidencia incidencia : incidencias) {
            if(incidencia.getFechaRegistro().equalsIgnoreCase(fecha)){
                return incidencia;
            }
        }
        return null;
    }

    public Incidencia editarIncidencia(int id, Incidencia incidencia){
        Incidencia buscada=buscarporId(id);
        if(buscada!=null){
            buscada.setDescipcion(incidencia.getDescipcion());
            buscada.setEstado(incidencia.getEstado());
            buscada.setNivelPrioridad(incidencia.getNivelPrioridad());
            buscada.setUsuario(incidencia.getUsuario());
            buscada.setFechaRegistro(incidencia.getFechaRegistro());;
            return buscada;
        }
        return null;
    }

    public boolean eliminarIncidencia(int id){
        return incidencias.removeIf(b->b.getId()==id);
    }
}
