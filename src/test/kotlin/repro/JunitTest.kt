package repro

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class JunitTest {
    @Test
    fun alwaysPasses() {
        1 + 1 shouldBe 2
    }
}