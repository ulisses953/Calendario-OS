package com.calendario.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "agenda_servico")
class AgendaServico(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "atividade_id", nullable = false)
    var atividade: Atividade,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "equipe_tecnica_id", nullable = false)
    var equipeTecnica: EquipeTecnica,

    @Column(nullable = false)
    var dia: LocalDate = LocalDate.now(),

    @Column(name = "hora_inicial", nullable = false)
    var horaInicial: LocalDateTime,

    @Column(name = "hora_final", nullable = false)
    var horaFinal: LocalDateTime,

    @Column(name = "coordenada_x", precision = 10, scale = 7)
    var coordenadaX: BigDecimal? = null,

    @Column(name = "coordenada_y", precision = 10, scale = 7)
    var coordenadaY: BigDecimal? = null,

    @Column(name = "os_codigo", nullable = false, length = 60)
    var osCodigo: String,

    @Column(nullable = false, length = 120)
    var criador: String,
)
