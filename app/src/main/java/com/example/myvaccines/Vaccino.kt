package com.example.myvaccines

enum class Vaccino( val nameStr: String, val desc : String){
    ANTINFLUENZALE ("Antinfluenzale", desc ="Protegge dall'influenza stagionale " +
            "e riduce il rischio di complicanze respiratorie" +
            "Si somministra una volta l'anno ed è un vaccino non vivo"),


    PNEUMOCOCCO ("Anti-Pneumococco","E' un vaccino inattivo che previene polmoniti, otiti e infezioni " +
            "batteriche gravi causate dallo pneumococco, " +
            "a cui si può essere più esposti in corso di terapia."),

    MENINGOCOCCO ("Anti-Meningococco", "Protegge da meningiti e infezioni gravi causate dai diversi ceppi di meningococco. " +
            "È un vaccino inattivato, raccomandato per rafforzare le difese contro infezioni batteriche invasive."),

    HPV("PapillomaVirus","Previene le infezioni da Papilloma Virus umano e le relative lesioni a livello cutaneo e mucoso." +
            " È un vaccino ricombinante, indicato soprattutto in età giovanile o secondo valutazione medica."),

    DTP ("Tetano-Difterite","Mantiene attiva la protezione contro tetano, difterite e pertosse." +
            " È un vaccino non vivo sicuro e richiede un richiamo ogni 10 anni per garantire una copertura efficace o in ogni gravidanza."),

    RSV ("Anti-RSV","Protegge dal Virus Respiratorio Sinciziale, responsabile di infezioni acute delle vie respiratorie e bronchiti." +
            " È un vaccino non vivo consigliato soprattutto agli over 60-65 o ai pazienti più fragili."),

    ZOSTER ("Anti-Herpes-Zoster","Previene il Fuoco di Sant'Antonio e la nevralgia post-erpetica, " +
            "il cui rischio aumenta durante alcune terapie biologiche o JAK inibitori."),

    EPATITEB ("Epatite B","Protegge il fegato dall'infezione da virus dell'epatite B, che potrebbe riattivarsi durante terapie immunosoppressive." +
            " È un vaccino ricombinante sicuro consigliato a chi non è ancora immunizzato.");

    fun getNameString(): String{
        return this.nameStr;
    }

    fun getDescription(): String{
        return this.desc;
    }

}