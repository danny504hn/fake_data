package org.example.objects

import org.example.enumerators.Entrenaments
import org.example.enumerators.Objectius

class Atleta(
    val id : Int,
 //   val entrenador : int,
    val nom : String,
    val cognom : String,
    val genere : String,
    val edat : Int,
    val actiu : Boolean,
    val fotoPerfil : String,
    val altura : Int,
    val pes : Double,
    val imc : Double,
    val correu: String,
    val objectiu: Objectius,
    val tipusEntrenament: Entrenaments
){
    override fun toString(): String {
        return "NOM: $nom " +
                "COGNOM: $cognom " +
                "GENERE: $genere " +
                "EDAT: $edat " +
                "ACTIU: $actiu " +
                "OBJECTIU: $objectiu " +
                "TIPUS ENTRENAMENT: $tipusEntrenament "
    }
}
