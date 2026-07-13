package mathcalc.spinor

interface SpinorCalculator {
    fun calculate(expression: SpinorExpression): Spinor
}