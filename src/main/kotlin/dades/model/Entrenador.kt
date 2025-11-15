package org.example.dades.model

import org.example.enumerators.Entrenaments

class Entrenador(
    val idEntrenadors : Int,
    val nom : String,
    val cognom: String,
    val descripcio: String,
    val descripcioLlarga: String,
    val historial : String,
    val edat : Int,
    val foto : String,
    val actiu : Boolean,
    val anysDeExperiencia : Int,
    val sou : Double,
    val categoria : Entrenaments,
    val certificacions: List<Certificacio>,
    val tipusEntrenador: TipusEntrenador
) {

    enum class Certificacio {
        NASM, ISSA, ACE, NSCA
    }
    enum class TipusEntrenador{
        ATLETAS, EQUIP
    }
}