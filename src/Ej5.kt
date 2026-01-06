import kotlinx.coroutines.*

suspend fun descargarArchivo(nombre: String) {
    for (i in 1..5) {
        delay(500)
        println("$nombre descargado $i/5")
    }
    println("$nombre descargado completamente.")
}

fun main() = runBlocking {
    val archivos = listOf("Archivo1", "Archivo2", "Archivo3")

    val trabajos = archivos.map { archivo ->
        launch {
            descargarArchivo(archivo)
        }
    }

    trabajos.forEach { it.join() }
}
