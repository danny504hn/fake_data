package org.example.objects

import org.example.enumerators.Entrenaments

class Entrenador(
    val idEntrenadors : Int,
    val nom : String,
    val cognom: String,
    val descripcio: String,
    val historial : String,
    val edat : Int,
    val actiu : Boolean,
    val anysDeExperiencia : Int,
    val atletas : List<Atleta>,
    val sou : Long,
    val categoria : Entrenaments,
    val certificacions: List<Certificacio>
)

enum class Certificacio{
    NASM, ISSA, ACE, NSCA
}
