package mathcalc.linear

import mathcalc.complex.Complex
import mathcalc.complex.ComplexCalculator
import mathcalc.complex.ComplexExpression
import mathcalc.complex.ComplexZero
import mathcalc.complex.plus
import mathcalc.complex.times

typealias ComplexMatrix = Array<Array<Complex>>
typealias ComplexExpressionMatrix = Array<Array<ComplexExpression>>

fun ComplexExpressionMatrix.mul(vector: ComplexExpressionVector, calc: ComplexCalculator): ComplexVector {
    return this.map({ row ->
        var c: Complex = ComplexZero
        for (i in 0 until row.size) {
            val s = vector[i]
            val r = row[i]
            val expr = c + s * r
            c = calc.calculate(expr)
        }
        c
    }).toTypedArray()
}
