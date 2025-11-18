package org.example.dades.model

class Equip (

    val id : Int,
    val entrenador : Int,
    val jugadors : List<Int>,
    val nom : String,
    val ciutat : String,
    val pais : String,
    val descripcio : String,
    val descripcioLlarga : String,
    val actiu : Boolean,
    val fotoPerfil : String,
    val premis: Set<Premis>,
    val estatDelEquip : Estat,
)
{
    enum class Premis{
        CAMPIO, SUBCAMPIO, MEDALLADOR, MEDALLABRONZE, MEDALLAPLATA,
    }
    enum  class Estat{
        NOCLASSIFICAT, CLASSIFICAT, PRIMERA, SEGONA, TERCERA, DISSOLT
    }

    override fun toString(): String {
        return "Equip(id=$id, entrenador=$entrenador, jugadors=$jugadors, nom='$nom', ciutat='$ciutat', pais='$pais', actiu=$actiu)\n" +
                "descripcio='$descripcio', descripcioLlarga='$descripcioLlarga', fotoPerfil='$fotoPerfil', premis=$premis, estatDelEquip=$estatDelEquip"
    }
}