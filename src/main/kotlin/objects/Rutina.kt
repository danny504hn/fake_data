package org.example.objects

import org.example.enumerators.Objectius

class Rutina(
    val id : Int,
    val entrenador: Entrenador,
    val atleta: Atleta,
    var nom: String,
    var descripcio: String,
    val duracioBlocEnSetmanes: Int,
    val diesPerSetmana: Int,
    val tipusBloc: Bloc,
    val objectius: List<Objectius>,
    var totalSeriesSetmanals: Int,
    var mitjanaIntensitat : Double
)

enum class Bloc{
    FORSA, VOLUM, DEFINICIO, FATIGA, OFFSEASON, PREP, SHOWDAY
}

