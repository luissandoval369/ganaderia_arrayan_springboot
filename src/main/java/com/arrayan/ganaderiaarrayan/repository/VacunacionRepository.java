
package com.arrayan.ganaderiaarrayan.repository;

import com.arrayan.ganaderiaarrayan.entity.Vacunacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VacunacionRepository extends JpaRepository<Vacunacion, Integer> {

}
