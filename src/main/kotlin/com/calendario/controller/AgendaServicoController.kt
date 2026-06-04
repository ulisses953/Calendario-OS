package com.calendario.controller

import com.calendario.DTO.DTOAgendaServicoRequest
import com.calendario.DTO.DTOAgendaServicoResponse
import com.calendario.mapper.AgendaServiceMapper
import com.calendario.repository.AtividadeRepository
import com.calendario.repository.EquipeTecnicaRepository
import com.calendario.service.AgendaServicoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/agendas-servicos")
class AgendaServicoController(
    private val agendaServicoService: AgendaServicoService,
    private val mapper: AgendaServiceMapper,
    private val atividadeRepository: AtividadeRepository,
    private val equipeTecnicaRepository: EquipeTecnicaRepository,
) {
    @GetMapping
    fun listarTodas(): List<DTOAgendaServicoResponse> =
        mapper.toResponseList(agendaServicoService.listarTodas())

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): DTOAgendaServicoResponse =
        mapper.toResponse(agendaServicoService.buscarPorId(id))

    @PostMapping
    fun criar(@RequestBody dtoRequest: DTOAgendaServicoRequest): ResponseEntity<DTOAgendaServicoResponse> {
        val atividade = atividadeRepository.findById(dtoRequest.atividadeId).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Atividade não encontrada para id=${dtoRequest.atividadeId}")
        }
        val equipeTecnica = equipeTecnicaRepository.findById(dtoRequest.equipeTecnicaId).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Equipe técnica não encontrada para id=${dtoRequest.equipeTecnicaId}")
        }

        val entity = mapper.toEntity(dtoRequest, atividade, equipeTecnica)
        val agendaCriada = agendaServicoService.criar(entity)
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(agendaCriada))
    }

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody dtoRequest: DTOAgendaServicoRequest,
    ): DTOAgendaServicoResponse {
        val atividade = atividadeRepository.findById(dtoRequest.atividadeId).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Atividade não encontrada para id=${dtoRequest.atividadeId}")
        }
        val equipeTecnica = equipeTecnicaRepository.findById(dtoRequest.equipeTecnicaId).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Equipe técnica não encontrada para id=${dtoRequest.equipeTecnicaId}")
        }

        val agendaExistente = agendaServicoService.buscarPorId(id)
        mapper.updateFromDto(dtoRequest, agendaExistente, atividade, equipeTecnica)
        val agendaAtualizada = agendaServicoService.atualizar(id, agendaExistente)
        return mapper.toResponse(agendaAtualizada)
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        agendaServicoService.deletar(id)
        return ResponseEntity.noContent().build()
    }
}

