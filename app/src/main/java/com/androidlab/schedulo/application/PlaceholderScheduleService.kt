package com.androidlab.schedulo.application

import com.androidlab.schedulo.domain.ClassSession
import com.androidlab.schedulo.domain.Day
import java.time.LocalDate
import java.time.LocalTime
import kotlin.random.Random

class PlaceholderScheduleService : ScheduleService {

    override fun getDay(): Day {
        return getWeek().get(Random.nextInt(0, 6))
    }

    override fun getWeek(): List<Day> {
        val startOfWeek = LocalDate.of(2025, 9, 1);

        val schedule = mutableListOf<Day>()

        schedule.add(Day(startOfWeek, 1, listOf(
            createSession(
                pos = 6,
                name = "Оздоровительная физическая культура (лек.)",
                instr = "Гизатулина А.А., Доцент",
                loc = "3 корпус"
            ),
            createSession(
                pos = 7,
                name = "Базы и хранилища данных (лек.)",
                instr = "Барабанщиков И.В., Ст. Преп.",
                loc = "А-21"
            ),
            createSession(
                pos = 8,
                name = "Базы и хранилища данных (лек.)",
                instr = "Барабанщиков И.В., Ст. Преп.",
                loc = "А-21"
            ),
        )))

        schedule.add(Day(startOfWeek.plusDays(1), 1, listOf(
            createSession(
                pos = 7,
                name = "Управление ИТ-проектами и жизненным циклом ПО (лек.)",
                instr = "Воробьев В.И., Пущев А.А.",
                loc = "А-21"
            ),
            createSession(
                pos = 8,
                name = "Управление ИТ-проектами и жизненным циклом ПО (пр.)",
                instr = "Воробьев В.И., Пущев А.А.",
                loc = "А-21"
            )
        )))

        schedule.add(Day(startOfWeek.plusDays(2), 1, listOf(
            createSession(
                pos = 7,
                name = "Базы и хранилища данных (Пр.)",
                instr = "Барабанщиков И.В., Ст. Преп.",
                loc = "326"
            ),
            createSession(
                pos = 8,
                name = "Базы и хранилища данных (Пр.)",
                instr = "Барабанщиков И.В., Ст. Преп.",
                loc = "326"
            ),
        )))

        schedule.add(Day(startOfWeek.plusDays(3), 1, listOf(
            createSession(
                pos = 6,
                name = "Разработка Интернет-приложений (Лек.)",
                instr = "Павличенков Е.А.",
                loc = "Дистанционно",
                customStartTime = LocalTime.of(19, 0)
            ),
            createSession(
                pos = 7,
                name = "Разработка Интернет-приложений (Лек.)",
                instr = "Павличенков Е.А.",
                loc = "Дистанционно"
            )
        )))

        schedule.add(Day(startOfWeek.plusDays(4), 1, emptyList()))

        schedule.add(Day(startOfWeek.plusDays(5), 1, listOf(
            createSession(
                pos = 1,
                name = "Анализ данных (Лек.)",
                instr = "Мирасов В.Ф.",
                loc = "Дистанционно"
            ),
            createSession(
                pos = 3,
                name = "Тестирование программного обеспечения (Пр.)",
                instr = "Булавин Р.С.",
                loc = "132"
            ),
            createSession(
                pos = 4,
                name = "Тестирование программного обеспечения (Пр.)",
                instr = "Булавин Р.С.",
                loc = "132"
            ),
            createSession(
                pos = 5,
                name = "Технологии прикладного программирования (Лек.)",
                instr = "Веригин Н.В.",
                loc = "132"
            ),
            createSession(
                pos = 6,
                name = "Технологии прикладного программирования (Пр.)",
                instr = "Веригин Н.В.",
                loc = "132"
            )
        )))

        return schedule
    }

    private fun createSession(
        pos: Int,
        name: String,
        instr: String,
        loc: String,
        customStartTime: LocalTime? = null
    ): ClassSession {
        val (timetableStart, timetableEnd) = getTimetable(pos)

        val finalStart = customStartTime ?: timetableStart
        val finalEnd =
            if (customStartTime != null)
                customStartTime.plusMinutes(90)
            else
                timetableEnd

        return ClassSession(
            position = pos,
            name = name,
            startTime = finalStart,
            endTime = finalEnd,
            instructor = instr,
            location = loc
        )
    }

    private fun getTimetable(position: Int): Pair<LocalTime, LocalTime> {
        return when (position) {
            1 -> LocalTime.of(8, 0) to LocalTime.of(9, 30)
            2 -> LocalTime.of(9, 40) to LocalTime.of(11, 10)
            3 -> LocalTime.of(11, 20) to LocalTime.of(12, 50)
            4 -> LocalTime.of(13, 15) to LocalTime.of(14, 45)
            5 -> LocalTime.of(15, 0) to LocalTime.of(16, 30)
            6 -> LocalTime.of(16, 40) to LocalTime.of(18, 10)
            7 -> LocalTime.of(18, 20) to LocalTime.of(19, 50)
            8 -> LocalTime.of(19, 55) to LocalTime.of(21, 25)
            else -> LocalTime.of(21, 25) to LocalTime.MAX
        }
    }
}