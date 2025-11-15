package org.example

import org.example.enumerators.Entrenaments
import org.example.enumerators.Objectius
import org.example.model.DAOFactory
import org.example.objects.Atleta

fun main(){
    val atletas = DAOFactory.CrearDao(DAOFactory.Origen.MEMORIA)

    println("---- LLISTA INICIAL ----")
    val atletes = atletas.obtenirTots()
    atletes.take(5).forEach { println(it) } // Solo mostramos los primeros 5 para no llenar la consola


    val nouAtleta = Atleta(
        id = 999,
        nom = "Danny",
        cognom = "Canales",
        genere = "Masculí",
        edat = 25,
        actiu = true,
        fotoPerfil = "https://example.com/fotos/999.jpg",
        altura = 176,
        pes = 85.0,
        imc = 85.0 / ((1.76) * (1.76)),
        correu = "danny.canales@gmail.com",
        objectiu = Objectius.DEFINICIO,
        tipusEntrenament = Entrenaments.POWERLIFTING
    )

    val insertat = atletas.insereix(nouAtleta)
    println("\nAtleta insertat? $insertat")


    println("\n---- OBTENIR PER ID ----")
    val atleta = atletas.obtenirPerID(999)
    println(atleta ?: "No s'ha trobat l'atleta amb ID 999")

    val atletaActualitzat = Atleta(
        id = nouAtleta.id,
        nom = nouAtleta.nom,
        cognom = nouAtleta.cognom,
        genere = nouAtleta.genere,
        edat = 30,
        actiu = nouAtleta.actiu,
        fotoPerfil = nouAtleta.fotoPerfil,
        altura = nouAtleta.altura,
        pes = 90.0,
        imc = 80.0 / ((1.76) * (1.76)),
        correu = nouAtleta.correu,
        objectiu = nouAtleta.objectiu,
        tipusEntrenament = nouAtleta.tipusEntrenament
    )
    atletas.actualitza(atletaActualitzat)

    val actualitzat = atletas.actualitza(atletaActualitzat)
    println("\nAtleta actualitzat? $actualitzat")

    println("Nou estat: ${atletas.obtenirPerID(999)}")

    val eliminat = atletas.elimina(999)
    println("\nAtleta eliminat? $eliminat")
    println("Existeix encara? ${atletas.obtenirPerID(999)}")

    println("\nTotal d'atletes restants: ${atletas.obtenirTots().size}")
}