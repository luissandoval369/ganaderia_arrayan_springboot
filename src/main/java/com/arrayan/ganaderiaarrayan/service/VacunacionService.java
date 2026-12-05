
package com.arrayan.ganaderiaarrayan.service;

import com.arrayan.ganaderiaarrayan.entity.Vacunacion;
import com.arrayan.ganaderiaarrayan.repository.VacunacionRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VacunacionService {

    private final VacunacionRepository vacunacionRepository;

    public VacunacionService(VacunacionRepository vacunacionRepository) {
        this.vacunacionRepository = vacunacionRepository;
    }

    // Consultar todas las vacunaciones
    public List<Vacunacion> listarTodas() {
        return vacunacionRepository.findAll();
    }

    // Buscar vacunación por ID
    public Vacunacion buscarPorId(Integer id) {
        return vacunacionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la vacunación con ID: " + id
                ));
    }

    // Registrar vacunación
    public Vacunacion guardar(Vacunacion vacunacion) {
        return vacunacionRepository.save(vacunacion);
    }

    // Actualizar vacunación
    public Vacunacion actualizar(Integer id, Vacunacion datos) {
        Vacunacion vacunacion = buscarPorId(id);

        vacunacion.setIdAnimal(datos.getIdAnimal());
        vacunacion.setIdVeterinario(datos.getIdVeterinario());
        vacunacion.setTipoVacuna(datos.getTipoVacuna());
        vacunacion.setFechaVacunacion(datos.getFechaVacunacion());
        vacunacion.setObservacion(datos.getObservacion());

        return vacunacionRepository.save(vacunacion);
    }

    // Eliminar vacunación
    public void eliminar(Integer id) {
        Vacunacion vacunacion = buscarPorId(id);
        vacunacionRepository.delete(vacunacion);
    }
}
