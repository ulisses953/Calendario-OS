package com.calendario.service

import com.calendario.entity.AgendaServico
import com.calendario.repository.AgendaServicoRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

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
        var horas = agendaServico.atividade.horasDeServico

        agendaServico.horaFinal = agendaServico.horaInicial.plusHours(horas)

        return agendaServicoRepository.save(agendaServico)
    }

//    private fun verificarDisponibilidade(): Boolean{
//
//
//    }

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

//    fun findByDia(dia: ){
//
//    }

    fun deletar(id: Long) {
        val agendaExistente = buscarPorId(id)
        agendaServicoRepository.delete(agendaExistente)
    }
}

