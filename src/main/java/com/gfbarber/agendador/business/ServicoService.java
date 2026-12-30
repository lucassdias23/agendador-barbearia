package com.gfbarber.agendador.business;

import com.gfbarber.agendador.business.dto.ServicoRequestDTO;
import com.gfbarber.agendador.business.dto.ServicoResponseDTO;
import com.gfbarber.agendador.infrastructure.entity.Servico;
import com.gfbarber.agendador.infrastructure.exceptions.ResourceNotFoundException;
import com.gfbarber.agendador.infrastructure.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoResponseDTO criarServico(ServicoRequestDTO servicoRequestDTO) {
        Servico servico = Servico.builder()
                .nome(servicoRequestDTO.getNome())
                .duracaoMinutos(servicoRequestDTO.getDuracaoMinutos())
                .precoBase(servicoRequestDTO.getPrecoBase())
                .ativo(true)
                .build();

        Servico servicoSalvo = servicoRepository.save(servico);
        return toResponseDTO(servicoSalvo);

    }

    public List<ServicoResponseDTO> listarServicos() {
        return servicoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();

    }
    private ServicoResponseDTO toResponseDTO(Servico servico) {
        return ServicoResponseDTO.builder()
                .id(servico.getId())
                .nome(servico.getNome())
                .duracaoMinutos(servico.getDuracaoMinutos())
                .precoBase(servico.getPrecoBase())
                .build();
    }

    public ServicoResponseDTO buscarServicoPorId(Long id) {
        Servico servico = servicoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado com id: " + id));
        return toResponseDTO(servico);
    }

}
