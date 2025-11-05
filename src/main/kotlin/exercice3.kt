/**
 * Classe contenant des opérations mathématiques.
 */
class Calculatrice {

    /**
     * Divise deux entiers.
     *

     *
     * @param a le dividende
     * @param b le diviseur
     * @return le résultat de la division a / b
     * @throws IllegalArgumentException si [b] est égal à zéro
     * @see additionner pour voir un exemple d'une autre fonction mathématique dans cette classe
     */
    fun diviser(a: Int, b: Int): Double {
        if (b == 0) throw IllegalArgumentException("Division par zéro impossible")
        return a.toDouble() / b
    }

    /**

     *
     * @param a premier entier
     * @param b deuxième entier
     * @return la somme de a et b
     */
    fun additionner(a: Int, b: Int): Int = a + b
}
fun main() {
    val calc = Calculatrice()

    println("Division 10 / 2 = ${calc.diviser(10, 2)}")
    println("Addition 5 + 3 = ${calc.additionner(5, 3)}")

}
