import kotlin.math.min

fun ordenacao(v: IntArray, n: Int) {
    for (i in 0..<n step 10) {
        val f = min(i + 9, n - 1)
        insertionSort(v, i, f)
    }

    var tamanho: Int = 10

    while (tamanho < n) {
        for (i in 0..<n step (2 * tamanho)) {
            val m = min(i + tamanho - 1, n - 1)
            val f = min(i + 2 * tamanho - 1, n - 1)

            if (m < f) {
                merge(v, i, m, f)
            }
        }

        tamanho *= 2
    }
}

fun insertionSort(v: IntArray, i: Int, f: Int) {

    for (j in i + 1..f) {
        val chave = v[j]
        var k = j - 1

        while (k >= i && v[k] > chave) {
            v[k + 1] = v[k]
            k--
        }

        v[k + 1] = chave
    }
}

fun merge(v: IntArray, i: Int, m: Int, f: Int) {

    val left = v.copyOfRange(i, m + 1)
    val right = v.copyOfRange(m + 1, f + 1)

    var x = 0
    var y = 0
    var k = i

    while (x < left.size && y < right.size) {
        if (left[x] <= right[y]) {
            v[k] = left[x]
            x++
        } else {
            v[k] = right[y]
            y++
        }
        k++
    }

    while (x < left.size) {
        v[k] = left[x]
        x++
        k++
    }

    while (y < right.size) {
        v[k] = right[y]
        y++
        k++
    }
}

fun main() {

    val v = intArrayOf(
        23, 15, 8, 19, 4, 12, 7, 1, 16, 10,
        22, 5, 14, 3, 18, 9, 21, 6, 11, 2,
        20, 13, 17, 4, 12, 41, 42, 56, 10,
        29, 53, 11, 10, 9, 77, 9, 63, 5, 33
    )

    println("Vetor original:")
    println(v.contentToString())

    ordenacao(v, v.size)

    println("Vetor ordenado:")
    println(v.contentToString())
}