package mathcalc.linear.spinor

import mathcalc.spinor.Spinor
import mathcalc.spinor.SpinorArray
import mathcalc.spinor.SpinorCalculator
import mathcalc.spinor.SpinorExpression
import mathcalc.spinor.SpinorMul
import mathcalc.spinor.SpinorScalar
import mathcalc.spinor.SpinorVector

class LinearSpinorCalculator(val dimension: Int) : SpinorCalculator {
    override fun calculate(expression: SpinorExpression): Spinor {
        val result = calc(expression, this.dimension)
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

private fun calc(expr: SpinorExpression, dimension: Int): SpinorResult = when (expr) {
    is Spinor -> calcSpinor(expr)
    is SpinorMul -> calcSpinorMul(expr, dimension)
    else -> throw Error("Unknown spinor expression: ${expr}")
}

private fun calcSpinorMul(mul: SpinorMul, dimension: Int): SpinorResult {
    val s1 = calc(mul.spinor1, dimension).values
    val s2 = calc(mul.spinor2, dimension).values
    val size = Math.max(s1.size, s2.size)

    val s = Array(size) { 0.0 }
    for (i in 0 until s1.size) {
        if (s1[i] == 0.0) continue
        for (j in 0 until s2.size) {
            if (s2[j] == 0.0) continue
            val (isPositive, index) = mulBaseSpinors(i, j, dimension)
            s[index] = s1[i] * s2[j]
            if (!isPositive) {
                s[index] = -s[index]
            }
        }
    }
    return SpinorResult(s)
}

private fun mulBaseSpinors(i: Int, j: Int, dimension: Int): Pair<Boolean, Int> {
    var isPositive = mulBaseSpinorsSign(i, j, dimension)
    return Pair(isPositive, i xor j)
}

private fun mulBaseSpinorsSign(i: Int, j: Int, dimension: Int): Boolean {
    val arr1 = baseSpinorToArray(i, dimension)
    val arr2 = baseSpinorToArray(j, dimension)
    if (arr1.isEmpty() || arr2.isEmpty()) return true

    var isPositive = true
    main@
    for (j in 0 until arr2.size) {
        for (i in arr1.size - 1 downTo 0) {
            if (arr2[j] >= arr1[i]) {
                continue@main
            }
            isPositive = !isPositive
        }
    }
    return isPositive
}

private fun baseSpinorToArray(base: Int, dimension: Int): List<Int> {
    val array = mutableListOf<Int>()
    var mask = 1
    for (i in 0 until dimension) {
        if ((base and mask) != 0) {
            array.add(i)
        }
        mask = mask shl 1
    }
    return array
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