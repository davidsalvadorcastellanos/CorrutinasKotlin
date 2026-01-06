import kotlinx.coroutines.*

suspend fun obtenerDatosDeAPI(): String {
    delay(2000)
    return "Datos de la API obtenidos"
}

fun main() = runBlocking {
    println("Solicitando datos...")
    val resultado = obtenerDatosDeAPI()
    println(resultado)
}
