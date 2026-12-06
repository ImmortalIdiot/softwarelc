# Фитнес-клуб: проверка записи на занятие

Учебный фрагмент кода для практики «Ворота качества» (GitHub Actions; тема из ПЗ-1/ПЗ-2 — расписание и запись на тренировки).

- `BookingValidator` — можно ли записаться на занятие.
- Unit-тесты на Kotlin.
- CI: GitHub Actions (`unit_tests` + `quality_gate`, 100% покрытие строк `BookingValidator.kt`).
- Quality Gate проверяет только класс `club.fitness.booking.BookingValidator`.
