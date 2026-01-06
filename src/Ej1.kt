import kotlinx.coroutines.*

fun main() = runBlocking {
    login()
    cargarPerfil()
    cargarPreferencias()
}

suspend fun login() {
    delay(1000)
    println("Login exitoso.")
}

suspend fun cargarPerfil() {
    delay(1500)
    println("Perfil cargado.")
}

suspend fun cargarPreferencias() {
    delay(1000)
    println("Preferencias cargadas.")
}
