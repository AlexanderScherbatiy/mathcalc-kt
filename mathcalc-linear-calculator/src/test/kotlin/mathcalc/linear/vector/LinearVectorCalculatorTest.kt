package mathcalc.linear.vector

import mathcalc.linear.utils.assertVectorEquals
import mathcalc.vector.VectorArray
import mathcalc.vector.VectorCalculator
import mathcalc.vector.plus
import org.junit.jupiter.api.Test

class LinearVectorCalculatorTest {

    fun getCalculator(): VectorCalculator {
        return LinearVectorCalculator()
    }

    @Test
    fun testVectorSum() {
        val calc = getCalculator()
        assertVectorEquals(
            arrayOf(-3.0, 1.0, 3.0),
            calc.calculate(
                VectorArray(arrayOf(-5.0, 7.0, -9.0)) + VectorArray(arrayOf(2.0, -6.0, 12.0))
            )
        )

        assertVectorEquals(
            arrayOf(-4.0, -2.0),
            calc.calculate(
                VectorArray(arrayOf(-1.0, -2.0)) + VectorArray(arrayOf(-3.0))
            )
        )
        assertVectorEquals(
            arrayOf(-5.0, -4.0),
            calc.calculate(
                VectorArray(arrayOf(-2.0)) + VectorArray(arrayOf(-3.0, -4.0))
            )
        )
    }
}