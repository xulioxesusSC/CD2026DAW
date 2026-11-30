import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PersonaTest {

    @Test
    fun testCrearPersona() {
        val persona = Persona("Ana", 25)

        assertEquals("Ana", persona.nombre)
        assertEquals(25, persona.edad)
    }

    @Test
    fun testModificarEdad() {
        val persona = Persona("Ana", 25)

        persona.edad = 26

        assertEquals(26, persona.edad)
    }
}