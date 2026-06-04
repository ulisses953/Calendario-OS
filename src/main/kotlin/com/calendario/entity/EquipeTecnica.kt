package com.calendario.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalTime

@Entity
@Table(name = "equipe_tecnica")
data class EquipeTecnica(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, length = 120)
    var nome: String,

    @Column(name = "horario_inicio", nullable = false)
    var horarioInicio: LocalTime,

    @Column(name = "horario_final", nullable = false)
    var horarioFinal: LocalTime,

    @Column(name = "intervalo_inicio", nullable = false)
    var intervaloInicio: LocalTime,

    @Column(name = "intervalo_final", nullable = false)
    var intervaloFinal: LocalTime,
)
