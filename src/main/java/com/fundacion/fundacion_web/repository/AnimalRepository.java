package com.fundacion.fundacion_web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fundacion.fundacion_web.model.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
}
