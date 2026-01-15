package com.androidlab.schedulo.application

import com.androidlab.schedulo.domain.Day

interface ScheduleService {
    fun getWeek() : List<Day>
    fun getDay() : Day
}