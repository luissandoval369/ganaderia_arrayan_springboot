
package com.arrayan.ganaderiaarrayan.service;

import com.arrayan.ganaderiaarrayan.entity.Ganado;
import com.arrayan.ganaderiaarrayan.repository.GanadoRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GanadoService {

    private final GanadoRepository ganadoRepository;

    public GanadoService(GanadoRepository ganadoRepository) {
        this.ganadoRepository = ganadoRepository;
    }

    // Consultar todos los animales
    public List<Ganado> listarTodos() {
        return ganadoRepository.findAll();
    }

    // Consultar un animal por su ID
    public Ganado buscarPorId(Integer id) {
        return ganadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el animal con ID: " + id
                ));
    }

    // Registrar un animal
    public Ganado guardar(Ganado ganado) {
        return ganadoRepository.save(ganado);
    }

    // Actualizar un animal
    public Ganado actualizar(Integer id, Ganado datos) {
        Ganado ganado = buscarPorId(id);

        ganado.setNombreAnimal(datos.getNombreAnimal());
        ganado.setRazaAnimal(datos.getRazaAnimal());
        ganado.setSexoAnimal(datos.getSexoAnimal());
        ganado.setFechaNacimiento(datos.getFechaNacimiento());
        ganado.setPesoAnimal(datos.getPesoAnimal());
        ganado.setEstadoAnimal(datos.getEstadoAnimal());

        return ganadoRepository.save(ganado);
    }

    // Eliminar un animal
    public void eliminar(Integer id) {
        Ganado ganado = buscarPorId(id);
        ganadoRepository.delete(ganado);
    }
}
