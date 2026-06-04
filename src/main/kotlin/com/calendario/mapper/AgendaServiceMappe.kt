package com.calendario.mapper

import com.calendario.DTO.DTOAgendaServicoRequest
import com.calendario.DTO.DTOAgendaServicoResponse
import com.calendario.entity.AgendaServico
import com.calendario.entity.Atividade
import com.calendario.entity.EquipeTecnica
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Component
class AgendaServiceMapper {

    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE
    private val timeFormatter = DateTimeFormatter.ISO_LOCAL_TIME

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
        val dia = LocalDate.parse(dto.dia, dateFormatter)
        val horaInicial = LocalDateTime.of(dia, LocalTime.parse(dto.horaInicial, timeFormatter))
        val horaFinal = horaInicial.plusHours(atividade.horasDeServico)
        return AgendaServico(
            id = null,
            atividade = atividade,
            equipeTecnica = equipeTecnica,
            dia = dia,
            horaInicial = horaInicial,
            horaFinal = horaFinal,
            coordenadaX = parseCoordinate(dto.coordenadaX),
            coordenadaY = parseCoordinate(dto.coordenadaY),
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
        val dia = LocalDate.parse(dto.dia, dateFormatter)
        val horaInicial = LocalDateTime.of(dia, LocalTime.parse(dto.horaInicial, timeFormatter))
        val horaFinal = horaInicial.plusHours(atividade.horasDeServico)
        agendaServico.apply {
            this.atividade = atividade
            this.equipeTecnica = equipeTecnica
            this.dia = dia
            this.horaInicial = horaInicial
            this.horaFinal = horaFinal
            this.coordenadaX = parseCoordinate(dto.coordenadaX)
            this.coordenadaY = parseCoordinate(dto.coordenadaY)
            this.osCodigo = dto.osCodigo
            this.criador = dto.criador
        }
        return agendaServico
    }

    private fun parseCoordinate(value: String?): BigDecimal? {
        return value?.trim()?.takeIf { it.isNotEmpty() }?.toBigDecimalOrNull()
    }
}