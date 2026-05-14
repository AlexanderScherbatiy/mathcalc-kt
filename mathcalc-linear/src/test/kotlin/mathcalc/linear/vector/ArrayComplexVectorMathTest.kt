package mathcalc.linear.vector

import assertComplexVectorEquals
import mathcalc.complex.ComplexCalculator
import mathcalc.complex.cartesian
import mathcalc.linear.ComplexExpressionVector
import mathcalc.linear.calculator.LinearComplexCalculator
import mathcalc.linear.sum
import org.junit.jupiter.api.Test

class ArrayComplexVectorMathTest {

    fun getCalculator(): ComplexCalculator {
        return LinearComplexCalculator()
    }

    @Test
    fun testSum() {

        val calc = getCalculator()
        val v1: ComplexExpressionVector = arrayOf(cartesian(1.0, 2.0), cartesian(3.0, 4.0))
        val v2: ComplexExpressionVector = arrayOf(cartesian(5.0, 6.0), cartesian(7.0, 8.0))

        assertComplexVectorEquals(
            arrayOf(cartesian(6.0, 8.0), cartesian(10.0, 12.0)),
            v1.sum(v2, calc)
        )
    }
}