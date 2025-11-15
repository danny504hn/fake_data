package org.example.model

import org.example.dades.interficies.IDAO
import org.example.enumerators.Entrenaments
import org.example.enumerators.Objectius
import org.example.objects.Atleta
import org.example.objects.Entrenador
import kotlin.random.Random

class IDAOImpl : IDAO{

        val MASCULI = "Masculi"
        val FEMENI = "Femeni"


        private val Noms = listOf(
            "Aran", "Nil", "Jan", "Pau", "Marc", "Laia", "Clara", "Ivet", "Júlia", "Nora",
            "Oriol", "Pol", "Roger", "Eric", "Dídac", "Marta", "Aina", "Emma", "Abril", "Lluc"
        )

        private val Cognoms = listOf(
        "Garcia", "Martí", "López", "Sánchez", "Fernández", "González",
        "Rodríguez", "Pérez", "Ruiz", "Torres",
        "Ramírez", "Flores", "Castro", "Vidal", "Soler",
        "Serra", "Ribas", "Ferrer", "Costa", "Domínguez",
        "Morales", "Ortega", "Navarro", "Gil", "Romero",
        "Blanco", "Molina", "Reyes", "Cruz", "Méndez"
        )


        private val dades = (1..200).map { id ->
            val genere = if (Random.Default.nextBoolean()) MASCULI else FEMENI
            val nom = Noms.random()
            val cognom = Cognoms.random()
            val actiu = Random.Default.nextBoolean()
            val fotoPerfil = "https://example.com/fotos/$id.jpg"
            val altura = Random.Default.nextInt(140, 210)
            val edat = Random.Default.nextInt(18, 61)
            val pes = Random.Default.nextDouble(30.0, 100.0)
            val imc = pes / ((altura / 100.0) * (altura / 100.0))
            val correu = "${nom.lowercase()}.${cognom.lowercase()}@gmail.com"
            val objectiu = Objectius.DEFINICIO
            val tipusEntrenament = Entrenaments.POWERLIFTING
            Atleta(id, nom, cognom, genere, edat, actiu, fotoPerfil, altura, pes,imc,correu, objectiu ,tipusEntrenament)
        }.toMutableList()


        override fun insereix(atleta: Atleta): Boolean {
            if (dades.any{it.id == atleta.id})
                return false
            else{
                dades.add(atleta)
                return true
            }
        }

        override fun actualitza(atleta: Atleta): Boolean {
            val posicio = dades.indexOfFirst{it.id == atleta.id}
            if(posicio < 0)
                return false
            else{
                dades[posicio] = atleta
                return true
            }
        }

        override fun elimina(id: Int): Boolean {
            val posicio = dades.indexOfFirst{it.id == id}
            if(posicio < 0)
                return false
            else{
                dades.removeAt(posicio)
                return true
            }
        }

        override fun obtenirPerID(id: Int): Atleta? {
            return dades.firstOrNull{id == it.id}
        }

        override fun obtenirTots(): List<Atleta> {
            return dades
        }
}