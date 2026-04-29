package com.example.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
Optional<Cliente>findByNome(String nome);
}
