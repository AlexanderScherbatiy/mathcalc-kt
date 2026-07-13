package mathcalc.linear.spinor

import mathcalc.linear.utils.assertSpinorElement
import mathcalc.spinor.SpinorCalculator
import mathcalc.spinor.SpinorVector
import mathcalc.spinor.times
import org.junit.jupiter.api.Test

class LinearSpinorCalculatorTest {

    private val DIMENSION = 3

    fun getCalculator(): SpinorCalculator {
        return LinearSpinorCalculator(DIMENSION)
    }

    @Test
    fun testBaseSqr() {
        val calculator = getCalculator()
        for (i in 0 until DIMENSION) {
            testBaseSqr(i, calculator)
        }
    }

    fun testBaseSqr(index: Int, calculator: SpinorCalculator) {
        val baseVector = Array(DIMENSION) { if (it == index) 10.0 else 0.0 }
        val baseSpinor = SpinorVector(baseVector)
        val length = calculator.calculate(baseSpinor.times(baseSpinor))
        assertSpinorElement(100.0, 0, length)
        for (i in 1..DIMENSION) {
            assertSpinorElement(0.0, i, length)
        }
    }

    @Test
    fun testE1E2() {
        val calculator = getCalculator()
        val e1 = SpinorVector(arrayOf(1.0, 0.0, 0.0))
        val e2 = SpinorVector(arrayOf(0.0, 1.0, 0.0))
        val e1e2 = calculator.calculate(e1.times(e2))

        assertSpinorElement(0.0, 0, e1e2)
        assertSpinorElement(0.0, 1, e1e2)
        assertSpinorElement(0.0, 2, e1e2)
        assertSpinorElement(1.0, 3, e1e2)

        val e2e1 = calculator.calculate(e2.times(e1))
        assertSpinorElement(0.0, 0, e2e1)
        assertSpinorElement(0.0, 1, e2e1)
        assertSpinorElement(0.0, 2, e2e1)
        assertSpinorElement(-1.0, 3, e2e1)
    }

    @Test
    fun testE1E3() {
        val calculator = getCalculator()
        val e1 = SpinorVector(arrayOf(1.0, 0.0, 0.0))
        val e3 = SpinorVector(arrayOf(0.0, 0.0, 1.0))
        val e1e3 = calculator.calculate(e1.times(e3))

        assertSpinorElement(0.0, 0, e1e3)
        assertSpinorElement(0.0, 1, e1e3)
        assertSpinorElement(0.0, 2, e1e3)
        assertSpinorElement(1.0, 5, e1e3)

        val e3e1 = calculator.calculate(e3.times(e1))
        assertSpinorElement(0.0, 0, e3e1)
        assertSpinorElement(0.0, 1, e3e1)
        assertSpinorElement(0.0, 2, e3e1)
        assertSpinorElement(-1.0, 5, e3e1)
    }

    @Test
    fun testE2E3() {
        val calculator = getCalculator()
        val e2 = SpinorVector(arrayOf(0.0, 1.0, 0.0))
        val e3 = SpinorVector(arrayOf(0.0, 0.0, 1.0))
        val e2e3 = calculator.calculate(e2.times(e3))

        assertSpinorElement(0.0, 0, e2e3)
        assertSpinorElement(0.0, 1, e2e3)
        assertSpinorElement(0.0, 2, e2e3)
        assertSpinorElement(1.0, 6, e2e3)

        val e3e2 = calculator.calculate(e3.times(e2))
        assertSpinorElement(0.0, 0, e3e2)
        assertSpinorElement(0.0, 1, e3e2)
        assertSpinorElement(0.0, 2, e3e2)
        assertSpinorElement(-1.0, 6, e3e2)
    }
}