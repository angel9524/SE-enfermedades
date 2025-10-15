package com.astro.enfermedades.repositiorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.astro.enfermedades.entiti.enfermedades;

@Repository
public interface enfermedadRepo extends JpaRepository<enfermedades, Long> {
}
