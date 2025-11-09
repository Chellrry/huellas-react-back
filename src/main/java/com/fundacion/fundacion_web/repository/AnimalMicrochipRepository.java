package com.fundacion.fundacion_web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fundacion.fundacion_web.model.AnimalMicrochip;

public interface AnimalMicrochipRepository extends JpaRepository<AnimalMicrochip, Long> {
}
