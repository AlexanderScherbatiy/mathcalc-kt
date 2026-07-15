import mathcalc.complex.CartesianComplex
import mathcalc.complex.Complex
import mathcalc.complex.PolarComplex
import mathcalc.linear.ComplexVector
import mathcalc.vector.ArrayDouble
import org.junit.jupiter.api.Assertions

private val DELTA = 0.001

fun polarToReal(radius: Double, angle: Double): Double = radius * Math.cos(angle)
fun polarToImage(radius: Double, angle: Double): Double = radius * Math.sin(angle)

fun asserArrayDoubleEquals(expected: ArrayDouble, actual: ArrayDouble) {
    if (expected.size != actual.size)
        throw Exception("Expected vector size ${expected.size} != ${actual.size}")
    for (i in 0 until expected.size) {
        Assertions.assertEquals(expected[i], actual[i], DELTA)
    }
}

fun assertComplexVectorEquals(expected: ComplexVector, actual: ComplexVector) {
    if (expected.size != actual.size)
        throw Exception("Expected complex vector size${expected.size} != ${actual.size}")
    for (i in 0 until expected.size) {
        assertComplexEquals(expected[i], actual[i])
    }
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
