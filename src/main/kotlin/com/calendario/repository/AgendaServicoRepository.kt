package com.calendario.repository

import com.calendario.entity.AgendaServico
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

interface AgendaServicoRepository : JpaRepository<AgendaServico, Long> {
    fun findByDia(dia: LocalDate): List<AgendaServico>

    @Query(
        value = """
            SELECT CASE WHEN COUNT(1) > 0 THEN TRUE ELSE FALSE END
            FROM agenda_servico a
            WHERE a.equipe_tecnica_id = :equipeTecnicaId
              AND a.hora_inicial < :horaFinal
              AND a.hora_final > :horaInicial
        """,
        nativeQuery = true,
    )
    fun existeAgendamentoNoPeriodo(
        @Param("equipeTecnicaId") equipeTecnicaId: Long,
        @Param("horaInicial") horaInicial: LocalDateTime,
        @Param("horaFinal") horaFinal: LocalDateTime,
    ): Boolean

    /**
     * Retorna a quantidade de equipes técnicas que têm o slot disponível:
     *  - O slot cabe dentro da jornada da equipe
     *  - O slot não cai no intervalo da equipe
     *  - A equipe não possui nenhum agendamento conflitante no período
     */
    @Query(
        value = """
            SELECT COUNT(e.id)
            FROM equipe_tecnica e
            WHERE e.horario_inicio <= :horaInicio
              AND e.horario_final   >= :horaFim
              AND NOT (e.intervalo_inicio < :horaFim AND e.intervalo_final > :horaInicio)
              AND NOT EXISTS (
                  SELECT 1 FROM agenda_servico a
                  WHERE a.equipe_tecnica_id = e.id
                    AND a.hora_inicial < :horaFinalDt
                    AND a.hora_final   > :horaInicialDt
              )
        """,
        nativeQuery = true,
    )
    fun countEquipesDisponiveisParaSlot(
        @Param("horaInicio")   horaInicio:   LocalTime,
        @Param("horaFim")      horaFim:      LocalTime,
        @Param("horaInicialDt") horaInicialDt: LocalDateTime,
        @Param("horaFinalDt")  horaFinalDt:  LocalDateTime,
    ): Long

    @Query(
        value = """
            SELECT DISTINCT CAST(slot.inicio_dt AS TIME) AS horario_disponivel
            FROM (
                SELECT
                    TIMESTAMPADD(HOUR, s.x, CAST(:dia AS TIMESTAMP)) AS inicio_dt,
                    TIMESTAMPADD(HOUR, s.x + :duracaoHoras, CAST(:dia AS TIMESTAMP)) AS fim_dt,
                    CAST(TIMESTAMPADD(HOUR, s.x, CAST(:dia AS TIMESTAMP)) AS TIME) AS inicio_time,
                    CAST(TIMESTAMPADD(HOUR, s.x + :duracaoHoras, CAST(:dia AS TIMESTAMP)) AS TIME) AS fim_time
                FROM SYSTEM_RANGE(6, 21) s(x)
            ) slot
            JOIN equipe_tecnica e
              ON e.horario_inicio <= slot.inicio_time
             AND e.horario_final >= slot.fim_time
             AND NOT (e.intervalo_inicio < slot.fim_time AND e.intervalo_final > slot.inicio_time)
            WHERE CAST(slot.fim_dt AS DATE) = :dia
              AND NOT EXISTS (
                  SELECT 1
                  FROM agenda_servico a
                  WHERE a.equipe_tecnica_id = e.id
                    AND a.hora_inicial < slot.fim_dt
                    AND a.hora_final > slot.inicio_dt
              )
            ORDER BY horario_disponivel
        """,
        nativeQuery = true,
    )
    fun buscarHorariosDisponiveisNoDia(
        @Param("dia") dia: LocalDate,
        @Param("duracaoHoras") duracaoHoras: Long,
    ): List<LocalTime>
}

