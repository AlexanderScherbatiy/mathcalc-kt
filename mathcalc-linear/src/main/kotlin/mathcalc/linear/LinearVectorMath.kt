package mathcalc.linear


infix fun DoubleArray.add(other: DoubleArray): DoubleArray {
    val size1 = this.size
    val size2 = other.size
    if (size1 == size2) return DoubleArray(size2) { this[it] + other[it] }
    return if (size1 < size2)
        DoubleArray(size2) { if (it < size1) this[it] + other[it] else other[it] }
    else
        DoubleArray(size1) { if (it < size2) this[it] + other[it] else this[it] }
}