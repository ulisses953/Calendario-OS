package com.calendario.controller

import com.calendario.entity.AgendaServico
import com.calendario.service.AgendaServicoService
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
@RequestMapping("/agendas-servicos")
class AgendaServicoController(
    private val agendaServicoService: AgendaServicoService,
) {
    @GetMapping
    fun listarTodas(): List<AgendaServico> = agendaServicoService.listarTodas()

    @GetMapping("/{id}")
    fun buscarPorId(@PathVariable id: Long): AgendaServico = agendaServicoService.buscarPorId(id)

    @PostMapping
    fun criar(@RequestBody agendaServico: AgendaServico): AgendaServico =
        agendaServicoService.criar(agendaServico)

    @PutMapping("/{id}")
    fun atualizar(
        @PathVariable id: Long,
        @RequestBody agendaServico: AgendaServico,
    ): AgendaServico = agendaServicoService.atualizar(id, agendaServico)

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        agendaServicoService.deletar(id)
        return ResponseEntity.noContent().build()
    }
}

