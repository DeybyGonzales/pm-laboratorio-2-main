package acuario

fun construirAcuario(){
    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamaño()
    val miAcuario = Acuario(ancho = 25, largo = 25, alto = 40)
    miAcuario.imprimirTamaño()
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamaño()

}

fun main(){
    construirAcuario()
}