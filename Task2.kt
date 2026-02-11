fun main() {

    val lines = 5

    // Boucle des lignes
    for (row in 1..lines) {

        // Calculer le nombre d'espaces à afficher
        val spacesCount = row - 1
        for (space in 1..spacesCount) {
            print(" ")
        }

        // Calculer le nombre d'étoiles (impaires)
        val starsCount = 11 - row * 2
        for (star in 1..starsCount) {
            print("*")
        }

        // Passer à la ligne suivante
        println()
    }
}
