# ПЗ «Ворота качества» на GitHub

Репозиторий: https://github.com/ImmortalIdiot/softwarelc

Демо-код: `src/main/kotlin/club/fitness/booking/BookingValidator.kt`

```bash
# origin уже настроен на git@github.com:ImmortalIdiot/softwarelc.git
git push -u origin main
git push origin demo/mr1-quality-pass demo/mr2-quality-fail
```

| PR | Ветка | Ожидание |
|---|---|---|
| PR №1 | `demo/mr1-quality-pass` → `main` | `unit_tests` + `quality_gate` success |
| PR №2 | `demo/mr2-quality-fail` → `main` | `unit_tests` OK, `quality_gate` failed (~75%) |

**Settings → Branches** для `main`: require PR, require status checks `unit_tests` и `quality_gate`.