package mathcalc.linear

import mathcalc.complex.CartesianComplex
import org.junit.jupiter.api.Test

import mathcalc.complex.ComplexCalculator
import mathcalc.complex.PolarComplex
import mathcalc.complex.cartesian
import mathcalc.complex.polar
import mathcalc.linear.calculator.LinearComplexCalculator
import mathcalc.linear.utils.assertComplexEquals
import org.junit.jupiter.api.Assertions

class LinearComplexCalculatorTest {

    fun getCalculator(): ComplexCalculator {
        return LinearComplexCalculator()
    }

    @Test
    fun testComplex() {
        val calc = getCalculator()
        assertComplexEquals(
            cartesian(2.0, 3.0),
            calc.calculate(cartesian(2.0, 3.0))
        )
        assertComplexEquals(
            cartesian(0.0, 4.0),
            calc.calculate(polar(4.0, Math.PI / 2))
        )
    }
}