package mathcalc.linear.vector

import asserArrayDoubleEquals
import mathcalc.linear.sum

import org.junit.jupiter.api.Test

class LinearVectorMathTest {

    @Test
    fun testVectorSum() {
        asserArrayDoubleEquals(
            arrayOf(4.0, 6.0), arrayOf(1.0, 2.0) sum arrayOf(3.0, 4.0)
        )
        asserArrayDoubleEquals(
            arrayOf(3.0, 7.0, 5.0), arrayOf(1.0, 3.0) sum arrayOf(2.0, 4.0, 5.0)
        )
        asserArrayDoubleEquals(
            arrayOf(3.0, 7.0, 6.0), arrayOf(2.0, 4.0, 6.0) sum arrayOf(1.0, 3.0)
        )
    }
}