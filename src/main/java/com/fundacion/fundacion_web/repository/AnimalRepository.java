package com.fundacion.fundacion_web.repository;

import com.fundacion.fundacion_web.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
}
