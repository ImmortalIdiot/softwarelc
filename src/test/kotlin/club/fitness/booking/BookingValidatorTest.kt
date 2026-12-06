package club.fitness.booking

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BookingValidatorTest {
    private val validator = BookingValidator()

    @Test
    fun `allows booking when class is open and has free spots`() {
        assertTrue(validator.canBook(spotsLeft = 2, cancelled = false, started = false))
    }

    @Test
    fun `rejects booking for cancelled class`() {
        assertFalse(validator.canBook(spotsLeft = 5, cancelled = true, started = false))
    }

    @Test
    fun `rejects booking when class already started`() {
        assertFalse(validator.canBook(spotsLeft = 5, cancelled = false, started = true))
    }

    @Test
    fun `rejects booking when no spots left`() {
        assertFalse(validator.canBook(spotsLeft = 0, cancelled = false, started = false))
    }
}