package mathcalc.vector

typealias ArrayDouble = Array<Double>

interface VectorExpression

interface Vector : VectorExpression

data class VectorArray(val values: ArrayDouble) : Vector {
    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return super.hashCode()
    }
}

data class VectorSum(val vector1: VectorExpression, val vector2: VectorExpression) : VectorExpression

operator fun VectorExpression.plus(other: VectorExpression): VectorExpression =
    VectorSum(this, other)
