package club.fitness.booking

/**
 * Проверка возможности записи клиента на групповое занятие (требования R3, R5 из ПЗ-1).
 */
class BookingValidator {
    fun canBook(spotsLeft: Int, cancelled: Boolean, started: Boolean): Boolean {
        if (cancelled || started) return false
        return spotsLeft > 0
    }

    fun hasWaitlist(spotsLeft: Int): Boolean = spotsLeft == 0
}