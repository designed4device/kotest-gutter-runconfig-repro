package repro

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class GutterRunConfigReproTest : FunSpec({
    test("always passes") {
        1 + 1 shouldBe 2
    }
})
