package com.calendario.service

import com.calendario.entity.EquipeTecnica
import com.calendario.repository.EquipeTecnicaRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class EquipeTecnicaService(
    private val equipeTecnicaRepository: EquipeTecnicaRepository,
) {
    fun listarTodas(): List<EquipeTecnica> = equipeTecnicaRepository.findAll()

    fun buscarPorId(id: Long): EquipeTecnica =
        equipeTecnicaRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Equipe tecnica nao encontrada para id=$id")
        }

    fun criar(equipeTecnica: EquipeTecnica): EquipeTecnica =
        equipeTecnicaRepository.save(equipeTecnica)

    fun atualizar(id: Long, equipeTecnicaAtualizada: EquipeTecnica): EquipeTecnica {
        val equipeExistente = buscarPorId(id)

        equipeExistente.nome = equipeTecnicaAtualizada.nome
        equipeExistente.horarioInicio = equipeTecnicaAtualizada.horarioInicio
        equipeExistente.horarioFinal = equipeTecnicaAtualizada.horarioFinal
        equipeExistente.intervaloInicio = equipeTecnicaAtualizada.intervaloInicio
        equipeExistente.intervaloFinal = equipeTecnicaAtualizada.intervaloFinal

        return equipeTecnicaRepository.save(equipeExistente)
    }

    fun deletar(id: Long) {
        val equipeExistente = buscarPorId(id)
        equipeTecnicaRepository.delete(equipeExistente)
    }
}

