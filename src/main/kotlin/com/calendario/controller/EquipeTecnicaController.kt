package com.calendario.controller

import com.calendario.entity.EquipeTecnica
import com.calendario.service.EquipeTecnicaService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/equipes-tecnicas")
class EquipeTecnicaController(
    private val equipeTecnicaService: EquipeTecnicaService,
) {
    @GetMapping
    fun listarTodas(): List<EquipeTecnica> = equipeTecnicaService.listarTodas()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): EquipeTecnica = equipeTecnicaService.buscarPorId(id)

    @PostMapping
    fun criar(@RequestBody equipeTecnica: EquipeTecnica): EquipeTecnica =
        equipeTecnicaService.criar(equipeTecnica)

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody equipeTecnica: EquipeTecnica,
    ): EquipeTecnica = equipeTecnicaService.atualizar(id, equipeTecnica)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        equipeTecnicaService.deletar(id)
        return ResponseEntity.noContent().build()
    }
}

