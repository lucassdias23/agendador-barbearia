package com.gfbarber.agendador.infrastructure.repository;

import com.gfbarber.agendador.infrastructure.entity.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Integer> {
}
