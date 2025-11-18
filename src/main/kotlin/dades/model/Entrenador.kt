package org.example.dades.model

class Entrenador(
    val idEntrenadors : Int,
    val nom : String,
    val cognom: String,
    val descripcio: String,
    val descripcioLlarga: String,
    val historial : String,
    val atletas : Set<Int>,
    val edat : Int,
    val fotoPerfil : String,
    val actiu : Boolean,
    val anysDeExperiencia : Int,
    val sou : Double,
    val certificacions: Set<Certificacio>,
    val tipusEntrenador: TipusEntrenador
) {

    enum class Certificacio { //Enum multiple
        NASM, ISSA, ACE, NSCA
    }

    enum class TipusEntrenador{ //enum Unic
        ATLETAS, EQUIP
    }

    override fun toString(): String {
        return "Entrenador(id=$idEntrenadors, nom='$nom $cognom', edat=$edat, actiu=$actiu, experiencia=${anysDeExperiencia}a, sou=$sou, tipus=$tipusEntrenador, atletas=$atletas)\n" +
                "Detalls(descripcio='$descripcio', descripcioLlarga='${descripcioLlarga.take(80)}...', historial='${historial.take(80)}...', fotoPerfil='$fotoPerfil', certificacions=$certificacions)"
    }

}