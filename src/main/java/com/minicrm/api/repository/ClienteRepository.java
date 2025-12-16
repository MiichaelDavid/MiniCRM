package com.minicrm.api.repository;

import com.minicrm.api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // JpaRepository já contém save, delete, findAll, findById
}
