package com.gfbarber.agendador.infrastructure.repository;

import com.gfbarber.agendador.infrastructure.entity.AgendamentoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamentoItemRepository extends JpaRepository<AgendamentoItem, Integer> {
}
