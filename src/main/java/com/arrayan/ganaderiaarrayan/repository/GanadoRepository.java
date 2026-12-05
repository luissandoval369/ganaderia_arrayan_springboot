
package com.arrayan.ganaderiaarrayan.repository;

import com.arrayan.ganaderiaarrayan.entity.Ganado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GanadoRepository extends JpaRepository<Ganado, Integer> {

}
