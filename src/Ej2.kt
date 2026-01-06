import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        for (i in 1..5) {
            println("Segundos: $i")
            delay(1000)
        }
    }

    job.join()
    println("Temporizador finalizado.")
}
