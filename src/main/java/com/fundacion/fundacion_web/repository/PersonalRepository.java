package com.fundacion.fundacion_web.repository;

import com.fundacion.fundacion_web.model.Personal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonalRepository extends JpaRepository<Personal, Long> {
}
