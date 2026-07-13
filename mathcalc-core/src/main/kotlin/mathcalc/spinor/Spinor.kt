package mathcalc.spinor

interface SpinorExpression

interface Spinor : SpinorExpression

data class SpinorScalar(val scalar: Double) : Spinor

data class SpinorVector(val values: Array<Double>) : Spinor {
    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return super.hashCode()
    }
}

data class SpinorArray(val values: Array<Double>) : Spinor {
    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return super.hashCode()
    }
}

data class SpinorMul(val spinor1: SpinorExpression, val spinor2: SpinorExpression) : SpinorExpression

operator fun SpinorExpression.times(other: Spinor): SpinorExpression = SpinorMul(this, other)
