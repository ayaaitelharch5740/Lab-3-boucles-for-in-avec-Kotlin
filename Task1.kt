fun main() {

    val height = 5

    // Boucle des lignes (1..height)
    for (row in 1..height) {

        // Calculer le nombre d'espaces
        val spacesCount = row - 1

        // Boucle pour afficher les espaces
        for (space in 1..spacesCount) {
            print(" ")
        }

        // Calculer le nombre d'étoiles
        val starsCount = height - row + 1

        // Boucle pour afficher les étoiles
        for (star in 1..starsCount) {
            print("*")
        }

        // Passer à la ligne suivante
        println()
    }
}
