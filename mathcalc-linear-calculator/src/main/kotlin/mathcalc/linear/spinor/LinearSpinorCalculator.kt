package mathcalc.linear.spinor

import mathcalc.spinor.Spinor
import mathcalc.spinor.SpinorArray
import mathcalc.spinor.SpinorCalculator
import mathcalc.spinor.SpinorExpression
import mathcalc.spinor.SpinorMul
import mathcalc.spinor.SpinorScalar
import mathcalc.spinor.SpinorVector

class LinearSpinorCalculator : SpinorCalculator {
    override fun calculate(expression: SpinorExpression): Spinor {
        val result = calc(expression)
        return SpinorArray(result.values)
    }
}

private data class SpinorResult(val values: Array<Double>) {
    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return super.hashCode()
    }
}

private fun calc(expr: SpinorExpression): SpinorResult = when (expr) {
    is Spinor -> calcSpinor(expr)
    is SpinorMul -> calcSpinorMul(expr)
    else -> throw Error("Unknown spinor expression: ${expr}")
}

private fun calcSpinorMul(mul: SpinorMul): SpinorResult {
    val s1 = calc(mul.spinor1).values
    val s2 = calc(mul.spinor2).values
    val size = Math.max(s1.size, s2.size)

    val s = Array(size) { 0.0 }
    for (i in 0 until s1.size) {
        if (s1[i] == 0.0) continue
        for (j in 0 until s2.size) {
            if (s2[j] == 0.0) continue
            val (isPositive, index) = mulBasisSpinors(i, j)
            s[index] = s1[i] * s2[j]
            if (!isPositive) {
                s[index] = -s[index]
            }
        }
    }
    return SpinorResult(s)
}

private fun mulBasisSpinors(i: Int, j: Int): Pair<Boolean, Int> {
    // TBD: Calculate spinor sign!!!
    return Pair(true, i xor j)
}

private fun calcSpinor(expr: SpinorExpression): SpinorResult = when (expr) {
    is SpinorScalar -> SpinorResult(arrayOf(expr.scalar))
    is SpinorVector -> vectorToResult(expr)
    is SpinorArray -> SpinorResult(expr.values)
    else -> throw Error("Unknown spinor: ${expr}")
}

private fun vectorToResult(vector: SpinorVector): SpinorResult {
    val values = vector.values
    val size = 1 shl values.size
    val spinor = Array(size) { 0.0 }
    for (i in 0 until values.size) {
        val value = values[i]
        if (value == 0.0) continue
        val index = 1 shl i
        spinor[index] = value
    }
    return SpinorResult(spinor)
}