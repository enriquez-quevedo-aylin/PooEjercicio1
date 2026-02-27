//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Lampara {
    var encendida: Boolean = false
    fun encender(){
        encendida = true
    }

    fun apagar (){
        encendida=false
    }
    fun estado(): String{
        return if (encendida) "encendida" else "apagar"

    }
}
class Semaforo{
    var color : String = "Rojo"
    fun colorRojo(){
        color = "Rojo"
    }
    fun colorAmarillo(){
        color = "Amarillo"
    }
    fun colorVerde(){
        color = "Verde"
    }
    fun mostrarColor(): String{
        return color
    }
}


class Reproductor{
    var cancion: String= ""
    var reproductor: Boolean = false
    fun reproductor(nombreCancion: String){
        cancion = nombreCancion
        reproductor = true
    }

    fun pausar(){
        reproductor = false
    }
    fun estado(): String{
        return if(reproductor) "reproductor" else "pausar"
    }
}

class Termometro {
    var temperatura: Double = 0.0

    fun subir(grados: Double) {
        temperatura += grados
    }

    fun bajar(grados: Double) {
        temperatura -= grados
    }
    fun mostrarTemperatura(): Double {
        return temperatura
    }
}

class Puerta {

    var abierta: Boolean = false

    fun abrir() {
        abierta = true
    }
    fun cerrar() {
        abierta = false
    }
    fun estado(): String {
        return if (abierta) "Abierta" else "Cerrada"
    }
}


fun main() {
    var lampara = Lampara()
    println(lampara.estado())
    lampara.encender()
    println(lampara.estado())

    val semaforo = Semaforo()
    println(semaforo.mostrarColor())
    semaforo.colorVerde()
    println(semaforo.mostrarColor())

    val repetor = Reproductor()
    repetor.reproductor("HOla")
    println(repetor.estado())
    repetor.pausar()
    println(repetor.estado())

    val t = Termometro()
    t.subir(5.0)
    t.bajar(2.0)
    println(t.mostrarTemperatura()) // 3.0

    val puerta = Puerta()
    println(puerta.estado())
    puerta.abrir()
    println(puerta.estado())
}
