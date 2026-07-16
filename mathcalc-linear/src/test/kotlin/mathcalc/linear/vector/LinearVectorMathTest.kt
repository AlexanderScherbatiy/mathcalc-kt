package mathcalc.linear.vector

import asserArrayDoubleEquals
import mathcalc.linear.add

import org.junit.jupiter.api.Test

class LinearVectorMathTest {

    @Test
    fun testVectorSum() {
        asserArrayDoubleEquals(
            doubleArrayOf(), doubleArrayOf() add doubleArrayOf()
        )
        asserArrayDoubleEquals(
            doubleArrayOf(1.0), doubleArrayOf() add doubleArrayOf(1.0)
        )
        asserArrayDoubleEquals(
            doubleArrayOf(-1.0), doubleArrayOf(-1.0) add doubleArrayOf()
        )
        asserArrayDoubleEquals(
            doubleArrayOf(4.0, 6.0), doubleArrayOf(1.0, 2.0) add doubleArrayOf(3.0, 4.0)
        )
        asserArrayDoubleEquals(
            doubleArrayOf(3.0, 7.0, 5.0), doubleArrayOf(1.0, 3.0) add doubleArrayOf(2.0, 4.0, 5.0)
        )
        asserArrayDoubleEquals(
            doubleArrayOf(3.0, 7.0, 6.0), doubleArrayOf(2.0, 4.0, 6.0) add doubleArrayOf(1.0, 3.0)
        )
    }
}