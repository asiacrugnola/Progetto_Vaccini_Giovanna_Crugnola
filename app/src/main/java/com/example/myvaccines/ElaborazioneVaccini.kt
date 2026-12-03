package com.example.myvaccines

data class ElaborazioneVaccini(
    val paziente: Paziente
)
{
    public fun calcolaRaccomandazioni(): MutableList<String>{
        val raccomandazioni: MutableList<String> = mutableListOf();

        when(this.paziente.getEtaP()){
            in 0..18 -> {
                raccomandazioni.add(Vaccino.ANTINFLUENZALE.getNameString());
                raccomandazioni.add(Vaccino.PNEUMOCOCCO.getNameString());
                raccomandazioni.add(Vaccino.MENINGOCOCCO.getNameString());
                raccomandazioni.add(Vaccino.DTP.getNameString());

                if(this.paziente.getEtaP() in 11..17)
                    raccomandazioni.add(Vaccino.HPV.getNameString());

                raccomandazioni.add("Per eventuali richiami e ulteriori informazioni consultare il medico specialista.");
            }

            in 19..64 -> {
                raccomandazioni.add(Vaccino.ANTINFLUENZALE.getNameString());
                raccomandazioni.add(Vaccino.DTP.getNameString());

                if((this.paziente.getEtaP() <= 49 && Condizioni.GRAVIDANZA in this.paziente.getCondizioni()) ||
                    (this.paziente.getEtaP() in 60..64 &&
                            (Condizioni.PATOLOGIE_CARDIACHE in this.paziente.getCondizioni() ||
                                    Condizioni.PATOLOGIE_RESPIRATORIE in this.paziente.getCondizioni()))){
                    raccomandazioni.add(Vaccino.RSV.getNameString());
                }


                if(this.paziente.getEtaP() >= 50 ||
                    Condizioni.IMMUNOSOPPRESSIONE in this.paziente.getCondizioni()) {
                    raccomandazioni.add(Vaccino.PNEUMOCOCCO.getNameString());
                }

                if(Condizioni.IMMUNODEPRESSIONE in this.paziente.getCondizioni()){
                    raccomandazioni.add(Vaccino.MENINGOCOCCO.getNameString());
                }

                if(this.paziente.getEtaP() >= 50 ||
                    Terapie.JAKINIBITORI in this.paziente.getTerapie() ||
                    Terapie.ANTITNF in this.paziente.getTerapie()){
                    raccomandazioni.add(Vaccino.ZOSTER.getNameString());
                }

                if(this.paziente.getEtaP() <= 27)
                    raccomandazioni.add(Vaccino.HPV.getNameString());

                if(this.paziente.getEtaP() <= 59)
                    raccomandazioni.add(Vaccino.EPATITEB.getNameString());

                raccomandazioni.add("Per eventuali richiami e ulteriori informazioni consultare il medico specialista.");
            }

            in 65..99 -> {
                raccomandazioni.add(Vaccino.ANTINFLUENZALE.getNameString());
                raccomandazioni.add(Vaccino.DTP.getNameString());
                raccomandazioni.add(Vaccino.ZOSTER.getNameString());
                raccomandazioni.add(Vaccino.PNEUMOCOCCO.getNameString());

                if(this.paziente.getEtaP() >= 75)
                    raccomandazioni.add(Vaccino.RSV.getNameString());

                if(Terapie.JAKINIBITORI in this.paziente.getTerapie() ||
                    Terapie.ANTITNF in this.paziente.getTerapie()){
                    raccomandazioni.add(Vaccino.EPATITEB.getNameString());
                }

                raccomandazioni.add("Per eventuali richiami e ulteriori informazioni consultare il medico specialista.");
            }
        }

        return raccomandazioni;
    }

    public fun calcolaControindicazioni(): MutableList<Vaccino>{
        val controindicazioni: MutableList<Vaccino> = mutableListOf();

        //elaborazione

        return controindicazioni;
    }
}