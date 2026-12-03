package com.example.myvaccines

enum class Vaccino( val nameStr: String){
    ANTINFLUENZALE ("Antinfluenzale"),
    PNEUMOCOCCO ("Anti-Pneumococco"),
    MENINGOCOCCO ("Anti-Meningococco"),
    HPV("PapillomaVirus"),
    DTP ("Tetano-Difterite"),
    RSV ("Anti-RSV"),
    ZOSTER ("Anti-Herpes-Zoster"),
    EPATITEB ("Epatite B ");

    fun getNameString(): String{
        return this.nameStr;
    }

}