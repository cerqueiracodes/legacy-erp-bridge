package com.cerqueiracodes.legacyerpbridge.repository;

import com.cerqueiracodes.legacyerpbridge.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    List<Cliente> findByRegiaoId(Integer regiaoId);

    List<Cliente> findByNomeCompletoContainingIgnoreCase(String nome);

}
