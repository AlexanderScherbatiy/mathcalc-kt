package mathcalc.linear.vector

import mathcalc.vector.*
import mathcalc.linear.add

class LinearVectorCalculator : VectorCalculator {
    override fun calculate(expression: VectorExpression): Vector {
        val result = calc(expression)
        return VectorArray(result.values)
    }
}

private data class VectorResult(val values: DoubleArray) {
    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return super.hashCode()
    }
}

private fun calc(expr: VectorExpression): VectorResult = when (expr) {
    is Vector -> calcVector(expr)
    is VectorSum -> VectorResult(calc(expr.vector1).values add calc(expr.vector2).values)
    else -> {
        throw Error("Unknown vector expression: ${expr}")
    }
}

private fun calcVector(expr: Vector): VectorResult = when (expr) {
    is VectorArray -> VectorResult(expr.values)
    else -> throw Error("Unknown vector: ${expr}")
}
