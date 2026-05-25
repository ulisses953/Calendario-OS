package com.calendario.repository

import com.calendario.entity.Atividade
import org.springframework.data.jpa.repository.JpaRepository

interface AtividadeRepository : JpaRepository<Atividade, Long>

