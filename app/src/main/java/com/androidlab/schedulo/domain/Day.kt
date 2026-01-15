package com.androidlab.schedulo.domain

import java.time.LocalDate

class Day(
    val date: LocalDate,
    val weekMultiplicity: Int,
    val sessions: List<ClassSession>) : ScheduleItem