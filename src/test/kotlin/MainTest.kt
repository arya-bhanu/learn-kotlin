import kotlin.test.assertEquals
import kotlin.test.Test


class MaxRotateTest {

    @Test
    fun `Sample Tests maxRot`() {
        assertEquals(85821534, maxRot(38458215), "For n = 38458215")
        assertEquals(988103115, maxRot(195881031), "For n = 195881031")
        assertEquals(962193428, maxRot(896219342), "For n = 896219342")

    }
}