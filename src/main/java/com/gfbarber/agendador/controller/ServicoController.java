package com.gfbarber.agendador.controller;

import com.gfbarber.agendador.business.ServicoService;
import com.gfbarber.agendador.business.dto.ServicoRequestDTO;
import com.gfbarber.agendador.business.dto.ServicoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@RequiredArgsConstructor
public class ServicoController {

    private final ServicoService servicoService;

    @PostMapping
    public ResponseEntity<ServicoResponseDTO> criarServico(@RequestBody ServicoRequestDTO servicoRequestDTO) {
        return ResponseEntity.ok(servicoService.criarServico(servicoRequestDTO));
    }

    @GetMapping
    public ResponseEntity <List<ServicoResponseDTO>> listarServicos() {
        return ResponseEntity.ok(servicoService.listarServicos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicoResponseDTO> buscarServicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(servicoService.buscarServicoPorId(id));
    }
}
