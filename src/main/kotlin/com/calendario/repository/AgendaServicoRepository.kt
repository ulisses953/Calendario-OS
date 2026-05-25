package com.calendario.repository

import com.calendario.entity.AgendaServico
import org.springframework.data.jpa.repository.JpaRepository

interface AgendaServicoRepository : JpaRepository<AgendaServico, Long>

