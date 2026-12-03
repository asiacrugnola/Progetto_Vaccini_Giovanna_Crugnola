package com.example.myvaccines

data class Paziente(
    val eta: Int,
    val terapiaBiologica: List<Terapie>,
    val condizioniCliniche: List<Condizioni>
)
{
    fun getEtaP(): Int{
        return this.eta;
    }
    fun getCondizioni(): List<Condizioni>{
        return this.condizioniCliniche;
    }

    fun getTerapie(): List<Terapie>{
        return this.terapiaBiologica;
    }
}