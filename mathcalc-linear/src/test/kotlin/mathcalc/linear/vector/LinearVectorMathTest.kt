package mathcalc.linear.vector

import asserArrayDoubleEquals
import mathcalc.linear.add

import org.junit.jupiter.api.Test

class LinearVectorMathTest {

    @Test
    fun testVectorSum() {
        asserArrayDoubleEquals(
            arrayOf(), arrayOf<Double>() add arrayOf<Double>()
        )
        asserArrayDoubleEquals(
            arrayOf(1.0), arrayOf<Double>() add arrayOf<Double>(1.0)
        )
        asserArrayDoubleEquals(
            arrayOf(-1.0), arrayOf(-1.0) add arrayOf()
        )
        asserArrayDoubleEquals(
            arrayOf(4.0, 6.0), arrayOf(1.0, 2.0) add arrayOf(3.0, 4.0)
        )
        asserArrayDoubleEquals(
            arrayOf(3.0, 7.0, 5.0), arrayOf(1.0, 3.0) add arrayOf(2.0, 4.0, 5.0)
        )
        asserArrayDoubleEquals(
            arrayOf(3.0, 7.0, 6.0), arrayOf(2.0, 4.0, 6.0) add arrayOf(1.0, 3.0)
        )
    }
}