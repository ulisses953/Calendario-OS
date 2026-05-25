package com.calendario.service

import com.calendario.entity.Atividade
import com.calendario.repository.AtividadeRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class AtividadeService(
    private val atividadeRepository: AtividadeRepository,
) {
    fun listarTodas(): List<Atividade> = atividadeRepository.findAll()

    fun buscarPorId(id: Long): Atividade =
        atividadeRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Atividade nao encontrada para id=$id")
        }

    fun criar(atividade: Atividade): Atividade = atividadeRepository.save(atividade)

    fun atualizar(id: Long, atividadeAtualizada: Atividade): Atividade {
        val atividadeExistente = buscarPorId(id)

        atividadeExistente.nome = atividadeAtualizada.nome
        atividadeExistente.descricao = atividadeAtualizada.descricao
        atividadeExistente.horasDeServico = atividadeAtualizada.horasDeServico

        return atividadeRepository.save(atividadeExistente)
    }

    fun deletar(id: Long) {
        val atividadeExistente = buscarPorId(id)
        atividadeRepository.delete(atividadeExistente)
    }
}

