package com.calendario.mapper

import com.calendario.DTO.DTOAgendaServicoRequest
import com.calendario.DTO.DTOAgendaServicoResponse
import com.calendario.entity.AgendaServico
import com.calendario.entity.Atividade
import com.calendario.entity.EquipeTecnica
import org.springframework.stereotype.Component
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Component
class AgendaServiceMapper {

    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    /**
     * Converte uma entidade AgendaServico para DTOAgendaServicoResponse
     */
    fun toResponse(agendaServico: AgendaServico): DTOAgendaServicoResponse {
        return DTOAgendaServicoResponse(
            id = agendaServico.id ?: 0L,
            atividadeId = agendaServico.atividade.id ?: 0L,
            equipeTecnicaId = agendaServico.equipeTecnica.id ?: 0L,
            dia = agendaServico.dia.format(dateFormatter),
            horaInicial = agendaServico.horaInicial.toLocalTime().toString(),
            horaFinal = agendaServico.horaFinal.toLocalTime().toString(),
            coordenadaX = agendaServico.coordenadaX?.toString(),
            coordenadaY = agendaServico.coordenadaY?.toString(),
            osCodigo = agendaServico.osCodigo,
            criador = agendaServico.criador
        )
    }

    /**
     * Converte um DTOAgendaServicoRequest para uma entidade AgendaServico
     */
    fun toEntity(
        dto: DTOAgendaServicoRequest,
        atividade: Atividade,
        equipeTecnica: EquipeTecnica
    ): AgendaServico {
        val dia = LocalDateTime.parse("${dto.dia}T00:00:00")
        val horaInicial = LocalDateTime.of(dia.toLocalDate(), LocalTime.parse(dto.horaInicial))
        return AgendaServico(
            id = null,
            atividade = atividade,
            equipeTecnica = equipeTecnica,
            dia = dia,
            horaInicial = horaInicial,
            horaFinal = horaInicial.plusHours(1),
            coordenadaX = dto.coordenadaX?.toBigDecimalOrNull(),
            coordenadaY = dto.coordenadaY?.toBigDecimalOrNull(),
            osCodigo = dto.osCodigo,
            criador = dto.criador
        )
    }

    /**
     * Converte uma lista de AgendaServico para DTOAgendaServicoResponse
     */
    fun toResponseList(agendaServicoList: List<AgendaServico>): List<DTOAgendaServicoResponse> {
        return agendaServicoList.map { toResponse(it) }
    }

    /**
     * Atualiza uma entidade AgendaServico com os dados do DTO
     */
    fun updateFromDto(
        dto: DTOAgendaServicoRequest,
        agendaServico: AgendaServico,
        atividade: Atividade,
        equipeTecnica: EquipeTecnica
    ): AgendaServico {
        val dia = LocalDateTime.parse("${dto.dia}T00:00:00")
        val horaInicial = LocalDateTime.of(dia.toLocalDate(), LocalTime.parse(dto.horaInicial))
        agendaServico.apply {
            this.atividade = atividade
            this.equipeTecnica = equipeTecnica
            this.dia = dia
            this.horaInicial = horaInicial
            this.horaFinal = horaInicial
            this.coordenadaX = dto.coordenadaX?.toBigDecimalOrNull()
            this.coordenadaY = dto.coordenadaY?.toBigDecimalOrNull()
            this.osCodigo = dto.osCodigo
            this.criador = dto.criador
        }
        return agendaServico
    }
}