package com.cerqueiracodes.legacyerpbridge.repository;

import com.cerqueiracodes.legacyerpbridge.model.ClienteBoituva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteBoituvaRepository extends JpaRepository<ClienteBoituva, Integer> {

    List<ClienteBoituva> findByRegiaoId(Integer regiaoId);

    List<ClienteBoituva> findByNomeCompletoContainingIgnoreCase(String nome);
}