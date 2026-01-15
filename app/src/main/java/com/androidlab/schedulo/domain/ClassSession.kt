package com.androidlab.schedulo.domain

import java.time.LocalTime

class ClassSession(
    val position: Int,
    val name: String,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val instructor: String,
    val location: String) : ScheduleItem