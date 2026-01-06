import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        var contador = 0
        while (contador < 5) {
            delay(1000)
            contador++
            println("Notificación $contador")
        }
    }

    job.join()
    println("Sistema de notificaciones detenido.")
}
