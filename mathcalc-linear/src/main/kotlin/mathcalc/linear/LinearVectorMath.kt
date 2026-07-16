package mathcalc.linear

import mathcalc.vector.ArrayDouble

infix fun ArrayDouble.add(other: ArrayDouble): ArrayDouble {
    val size1 = this.size
    val size2 = other.size
    if (size1 == size2) return Array(size2) { this[it] + other[it] }
    return if (size1 < size2)
        Array(size2) { if (it < size1) this[it] + other[it] else other[it] }
    else
        Array(size1) { if (it < size2) this[it] + other[it] else this[it] }
}