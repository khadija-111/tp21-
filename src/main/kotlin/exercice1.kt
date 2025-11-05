/**

 *
 * @property marque la marque de la voiture
 * @property modele le modèle de la voiture
 */
class Voiture(val marque: String, val modele: String)
fun main() {
    // Création d'une instance de Voiture
    val maVoiture = Voiture("Toyota", "Corolla")

    // Affichage des propriétés
    println("Marque : ${maVoiture.marque}")
    println("Modèle : ${maVoiture.modele}")
}
