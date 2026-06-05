package com.calendario.controller

import com.calendario.DTO.DTOAgendaServicoRequest
import com.calendario.DTO.DTOAgendaServicoResponse
import com.calendario.mapper.AgendaServiceMapper
import com.calendario.service.AgendaServicoService
import com.calendario.service.AtividadeService
import com.calendario.service.EquipeTecnicaService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate
import java.time.LocalTime

@RestController
@RequestMapping("/agendas-servicos")
class AgendaServicoController(
    private val agendaServicoService: AgendaServicoService,
    private val mapper: AgendaServiceMapper,
    private val atividadeService: AtividadeService,
    private val equipeTecnicaService: EquipeTecnicaService,
) {
    @GetMapping
    fun listarTodas(): List<DTOAgendaServicoResponse> =
        mapper.toResponseList(agendaServicoService.listarTodas())

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): DTOAgendaServicoResponse =
        mapper.toResponse(agendaServicoService.buscarPorId(id))

    @GetMapping("/dia")
    fun buscarPorDia(
        @RequestParam dia: LocalDate,
    ): List<DTOAgendaServicoResponse> =
        mapper.toResponseList(agendaServicoService.findByDia(dia))

    @GetMapping("/recomendacao/{atividadeId}")
    fun recomendacaoHorario(
        @PathVariable atividadeId: Long,
        @RequestParam dia: LocalDate,
    ): List<LocalTime> = agendaServicoService.recomendacaoHorario(
        dia = dia,
        atividade = atividadeService.buscarPorId(atividadeId),
    )

    @PostMapping
    fun criar(@RequestBody dtoRequest: DTOAgendaServicoRequest): ResponseEntity<DTOAgendaServicoResponse> {
        val atividade = atividadeService.buscarPorId(dtoRequest.atividadeId)
        val equipeTecnica = equipeTecnicaService.buscarPorId(dtoRequest.equipeTecnicaId)

        val entity = mapper.toEntity(dtoRequest, atividade, equipeTecnica)
        val agendaCriada = agendaServicoService.criar(entity)
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(agendaCriada))
    }

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody dtoRequest: DTOAgendaServicoRequest,
    ): DTOAgendaServicoResponse {
        val atividade = atividadeService.buscarPorId(dtoRequest.atividadeId)
        val equipeTecnica = equipeTecnicaService.buscarPorId(dtoRequest.equipeTecnicaId)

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

