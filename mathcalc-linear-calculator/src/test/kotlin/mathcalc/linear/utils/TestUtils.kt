package mathcalc.linear.utils

import mathcalc.complex.CartesianComplex
import mathcalc.complex.Complex
import mathcalc.complex.PolarComplex
import mathcalc.spinor.Spinor
import mathcalc.spinor.SpinorArray
import mathcalc.vector.ArrayDouble
import mathcalc.vector.Vector
import mathcalc.vector.VectorArray
import org.junit.jupiter.api.Assertions

private val DELTA = 0.001

fun polarToReal(radius: Double, angle: Double): Double = radius * Math.cos(angle)
fun polarToImage(radius: Double, angle: Double): Double = radius * Math.sin(angle)

fun vectorToArray(vector: Vector): ArrayDouble = when (vector) {
    is VectorArray -> vector.values
    else -> throw Error("Unknown vector: ${vector}")
}

fun assertVectorEquals(expected: ArrayDouble, vector: Vector) {
    Assertions.assertArrayEquals(expected, vectorToArray(vector))
}

fun assertComplexEquals(expected: Complex, actual: Complex) {
    val c1 = toCartesian(expected)
    val c2 = toCartesian(actual)
    Assertions.assertEquals(c1.real, c2.real, DELTA)
    Assertions.assertEquals(c1.image, c2.image, DELTA)
}

fun toCartesian(complex: Complex): CartesianComplex = when (complex) {
    is CartesianComplex -> complex
    is PolarComplex -> CartesianComplex(
        polarToReal(complex.radius, complex.angle),
        polarToImage(complex.radius, complex.angle)
    )
    else -> throw Error("Unknown complex: $complex")
}

fun assertSpinorElement(expected: Double, index: Int, actual: Spinor) {
    val spinor = spinorToArray(actual)
    Assertions.assertEquals(expected, spinor[index])
}

private fun spinorToArray(spinor: Spinor): Array<Double> = when (spinor) {
    is SpinorArray -> spinor.values
    else -> throw Error("Unknown spinor: $spinor")
}