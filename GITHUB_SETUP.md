# ПЗ «Ворота качества» на GitHub

Репозиторий: https://github.com/ImmortalIdiot/fitness-club-booking (укажите свой URL, если другой)

Демо-код: `src/main/kotlin/club/fitness/booking/BookingValidator.kt`

```bash
git remote add origin https://github.com/ImmortalIdiot/fitness-club-booking.git
git push -u origin main
git push origin demo/mr1-quality-pass demo/mr2-quality-fail
```

| PR | Ветка | Ожидание |
|---|---|---|
| PR №1 | `demo/mr1-quality-pass` → `main` | `unit_tests` + `quality_gate` success |
| PR №2 | `demo/mr2-quality-fail` → `main` | `unit_tests` OK, `quality_gate` failed (~75%) |

**Settings → Branches** для `main`: require PR, require status checks `unit_tests` и `quality_gate`.