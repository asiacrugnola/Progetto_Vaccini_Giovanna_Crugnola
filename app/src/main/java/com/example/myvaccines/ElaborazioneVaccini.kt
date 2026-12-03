package com.example.myvaccines

data class ElaborazioneVaccini(
    val paziente: Paziente
)
{
    public fun calcolaRaccomandazioni(): List<Vaccino>{
        val raccomandazioni: List<Vaccino> = mutableListOf();

        //elaborazione

        return raccomandazioni;
    }

    public fun calcolaControindicazioni(): List<Vaccino>{
        val controindicazioni: List<Vaccino> = mutableListOf();

        //elaborazione

        return controindicazioni;
    }
}