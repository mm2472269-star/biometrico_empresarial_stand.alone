package com.empresa.biometrico.repository;

import com.empresa.biometrico.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

}