package com.calendario.controller

import com.calendario.entity.Atividade
import com.calendario.service.AtividadeService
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
@RequestMapping("/atividades")
class AtividadeController(
    private val atividadeService: AtividadeService,
) {
    @GetMapping
    fun listarTodas(): List<Atividade> = atividadeService.listarTodas()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): Atividade = atividadeService.buscarPorId(id)

    @PostMapping
    fun criar(@RequestBody atividade: Atividade): Atividade = atividadeService.criar(atividade)

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody atividade: Atividade,
    ): Atividade = atividadeService.atualizar(id, atividade)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        atividadeService.deletar(id)
        return ResponseEntity.noContent().build()
    }
}

