fun main() {
    val height = 5

    // ===== Phase 1 : montée =====
    for (row in 1..height) {

        // Espaces avant les étoiles
        val spaces = height - row
        repeat(spaces) { print(" ") }

        // Étoiles
        repeat(row) { print("*") }

        println()
    }

    // ===== Phase 2 : descente =====
    for (row in (height - 1) downTo 1) {

        // Espaces avant les étoiles
        val spaces = height - row
        repeat(spaces) { print(" ") }

        // Étoiles
        repeat(row) { print("*") }

        println()
    }
}
