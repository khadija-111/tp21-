/**

 *
 * @property nom le nom de l'animal
 */
open class Animal(val nom: String)

/**
 * Représente un chien, qui hérite de [Animal].
 *
 * @property race la race du chien
 */
class Chien(nom: String, val race: String) : Animal(nom)
fun main() {
    val monAnimal = Animal("Animal générique")
    println("Nom animal : ${monAnimal.nom}")

    val monChien = Chien("Rex", "Berger Allemand")
    println("Nom chien : ${monChien.nom}, Race : ${monChien.race}")
}
