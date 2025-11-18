package org.example.dades.model



class Atleta(
    val id : Int,
    val idEntrenador : Int,
    val nom : String,
    val cognom : String,
    val genere : String,
    val edat : Int,
    val descripcioCurta : String,
    val descripcioLlarga: String,
    val actiu : Boolean,
    val fotoPerfil : String,
    val equip : Int,
    val altura : Int,
    val pes : Double,
    val correu: String,
    val objectiuFisic: ObjectiuFisic,
    val premisIndividuals : List<PremisIndividuals>
){
    enum class  ObjectiuFisic{
        DEFINICIO, VOLUM , CARDIO, MOBILITAT
    }
    enum class PremisIndividuals{
        MVP, MILLORENDIMENT, MILLORDEFENSA, ATLETAREVELACIO, SPIRITAWARD
    }

    override fun toString(): String {
        return "Atleta(id=$id, nom='$nom $cognom', edat=$edat, genere='$genere', actiu=$actiu, entrenador=$idEntrenador, equip=$equip, altura=${altura}cm, pes=${pes}kg, objectiu=$objectiuFisic)\n" +
                "Detalls(descripcio='$descripcioCurta', descripcioLlarga='${descripcioLlarga.take(80)}...', fotoPerfil='$fotoPerfil', correu='$correu', premis=$premisIndividuals)"
    }

}
