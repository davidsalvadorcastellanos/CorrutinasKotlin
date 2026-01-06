import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun obtenerTemperatura(): String {
    delay(1500)
    return "25°C"
}

suspend fun obtenerHumedad(): String {
    delay(1000)
    return "60%"
}

suspend fun obtenerViento(): String {
    delay(800)
    return "10 km/h"
}

fun main() = runBlocking {
    val tiempo = measureTimeMillis {
        val temperatura = async { obtenerTemperatura() }
        val humedad = async { obtenerHumedad() }
        val viento = async { obtenerViento() }

        println("Temperatura: ${temperatura.await()}")
        println("Humedad: ${humedad.await()}")
        println("Viento: ${viento.await()}")
    }
    println("Tiempo total: $tiempo ms")
}
