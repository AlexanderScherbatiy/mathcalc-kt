package mathcalc.linear.spinor

import mathcalc.linear.utils.assertSpinorElement
import mathcalc.spinor.SpinorCalculator
import mathcalc.spinor.SpinorVector
import mathcalc.spinor.times
import org.junit.jupiter.api.Test

class LinearSpinorCalculatorTest {

    fun getCalculator(): SpinorCalculator {
        return LinearSpinorCalculator()
    }

    @Test
    fun test() {
        val calculator = getCalculator()
        val s = SpinorVector(arrayOf(0.0, 10.0, 0.0))
        val mul = s.times(s)
        val res = calculator.calculate(mul)
        assertSpinorElement(100.0, 0, res)
        assertSpinorElement(0.0, 1, res)
        assertSpinorElement(0.0, 2, res)
    }
}