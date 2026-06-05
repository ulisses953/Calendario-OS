package com.calendario.service

import com.calendario.entity.AgendaServico
import com.calendario.entity.Atividade
import com.calendario.repository.AgendaServicoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Service
class AgendaServicoService(
    private val agendaServicoRepository: AgendaServicoRepository,
) {
    fun listarTodas(): List<AgendaServico> = agendaServicoRepository.findAll()

    fun buscarPorId(id: Long): AgendaServico =
        agendaServicoRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Agenda de servico nao encontrada para id=$id")
        }

    fun criar(agendaServico: AgendaServico): AgendaServico {
        val horas = agendaServico.atividade.horasDeServico

        agendaServico.horaFinal = agendaServico.horaInicial.plusHours(horas)

        val existeConflito = existeAgendamentoNoPeriodo(
            equipeTecnicaId = agendaServico.equipeTecnica?.id
                ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Equipe tecnica sem id"),
            horaInicial = agendaServico.horaInicial,
            horaFinal = agendaServico.horaFinal,
        )

        if (existeConflito) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Equipe tecnica ja possui agendamento nesse periodo")
        }

        return agendaServicoRepository.save(agendaServico)
    }

    fun findByDia(dia: LocalDate): List<AgendaServico> = agendaServicoRepository.findByDia(dia)

    fun existeAgendamentoNoPeriodo(
        equipeTecnicaId: Long,
        horaInicial: LocalDateTime,
        horaFinal: LocalDateTime,
    ): Boolean = agendaServicoRepository.existeAgendamentoNoPeriodo(
        equipeTecnicaId = equipeTecnicaId,
        horaInicial = horaInicial,
        horaFinal = horaFinal,
    )


    fun atualizar(id: Long, agendaServicoAtualizada: AgendaServico): AgendaServico {
        val agendaExistente = buscarPorId(id)

        agendaExistente.atividade = agendaServicoAtualizada.atividade
        agendaExistente.equipeTecnica = agendaServicoAtualizada.equipeTecnica
        agendaExistente.horaInicial = agendaServicoAtualizada.horaInicial
        agendaExistente.horaFinal = agendaServicoAtualizada.horaFinal
        agendaExistente.coordenadaX = agendaServicoAtualizada.coordenadaX
        agendaExistente.coordenadaY = agendaServicoAtualizada.coordenadaY
        agendaExistente.osCodigo = agendaServicoAtualizada.osCodigo
        agendaExistente.criador = agendaServicoAtualizada.criador

        return agendaServicoRepository.save(agendaExistente)
    }

    /**
     * Retorna os horários de início disponíveis no dia informado para a atividade,
     * considerando jornada, intervalo e agendamentos já existentes de todas as equipes.
     */
    fun recomendacaoHorario(dia: LocalDate, atividade: Atividade): List<LocalTime> =
        agendaServicoRepository.buscarHorariosDisponiveisNoDia(
            dia = dia,
            duracaoHoras = atividade.horasDeServico,
        )

    fun deletar(id: Long) {
        val agendaExistente = buscarPorId(id)
        agendaServicoRepository.delete(agendaExistente)
    }
}

