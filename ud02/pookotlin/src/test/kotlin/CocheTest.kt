import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class CocheTest {

    @Test
    fun testMarca() {
        val coche = Coche()

        coche.marca = "BMW"

        assertEquals("BMW", coche.marca)
    }

    @Test
    fun testModelo() {
        val coche = Coche()

        coche.modelo = "Serie 3"

        assertEquals("Serie 3", coche.modelo)
    }

    @Test
    fun testColor() {
        val coche = Coche()

        coche.color = "Negro"

        assertEquals("Negro", coche.color)
    }

    @Test
    fun testMatricula() {
        val coche = Coche()

        coche.matricula = "1234ABC"

        assertEquals("1234ABC", coche.matricula)
    }

    @Test
    fun testVelocidad() {
        val coche = Coche()

        coche.velocidad = 180

        assertEquals(180, coche.velocidad)
    }

    @Test
    fun testNumeroPuertas() {
        val coche = Coche()

        coche.numeroPuertas = 5

        assertEquals(5, coche.numeroPuertas)
    }

    @Test
    fun testCombustible() {
        val coche = Coche()

        coche.combustible = "Diesel"

        assertEquals("Diesel", coche.combustible)
    }

    @Test
    fun testPrecio() {
        val coche = Coche()

        coche.precio = 35000.0

        assertEquals(35000.0, coche.precio)
    }
}