package mathcalc.linear

import mathcalc.complex.C0
import mathcalc.complex.Complex
import mathcalc.complex.ComplexCalculator
import mathcalc.complex.ComplexExpression
import mathcalc.complex.plus
import mathcalc.complex.times

typealias ComplexExpressionVector = Array<ComplexExpression>
typealias ComplexVector = Array<Complex>

fun ComplexExpressionVector.add(other: ComplexExpressionVector, calc: ComplexCalculator): ComplexVector {
    return Array(this.size) { i -> calc.calculate(this[i].plus(other[i])) }
}
fun ComplexExpressionVector.tensor(other:ComplexExpressionVector, calc: ComplexCalculator): ComplexVector {
    val v1 = this
    val v2 = other
    val result = Array<Complex>(v1.size * v2.size) { C0 }
    var index = 0
    for (i in 0 until v1.size) {
        for (j in 0 until v2.size) {
            result[index++] = calc.calculate(v1[i] * v2[j])
        }
    }
    return result
}
