package com.calendario.DTO

import com.fasterxml.jackson.annotation.JsonFormat

data class DTOAgendaServicoResponse (
        var id: Long,
        var atividadeId: Long,
        var equipeTecnicaId: Long,
        @JsonFormat(pattern = "dd-MM-yyyy")
        var dia: String,
        var horaInicial: String,
        var horaFinal: String,
        var coordenadaX: String?,
        var coordenadaY: String?,
        var osCodigo: String,
        var criador: String
        )

data class DTOAgendaServicoRequest (
        var atividadeId: Long,
        var equipeTecnicaId: Long,
        var dia: String,
        var horaInicial: String,
        var coordenadaX: String?,
        var coordenadaY: String?,
        var osCodigo: String,
        var criador: String
)

