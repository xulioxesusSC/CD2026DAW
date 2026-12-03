import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class RobotTest {

    private lateinit var robot: Robot

    @BeforeEach
    fun preparar() {
        robot = Robot()
    }

    @Test
    fun testEstadoInicial() {
        assertEquals(100, robot.obterBateria())
        assertEquals(0, robot.obterDistancia())
    }

    @Test
    fun testMover() {
        assertTrue(robot.mover(30))
        assertEquals(70, robot.obterBateria())
        assertEquals(30, robot.obterDistancia())
    }

    @Test
    fun testMoverSenBateriaSuficiente() {
        assertFalse(robot.mover(120))
        assertEquals(100, robot.obterBateria())
        assertEquals(0, robot.obterDistancia())
    }

    @Test
    fun testMoverConsumindoTodaABateria() {
        assertTrue(robot.mover(100))
        assertEquals(0, robot.obterBateria())
        assertEquals(100, robot.obterDistancia())
    }

    @Test
    fun testVariosMovementos() {
        robot.mover(20)
        robot.mover(30)

        assertEquals(50, robot.obterBateria())
        assertEquals(50, robot.obterDistancia())
    }

    @Test
    fun testRecargar() {
        robot.mover(60)
        robot.recargar(20)

        assertEquals(60, robot.obterBateria())
    }

    @Test
    fun testRecargarSuperandoCapacidade() {
        robot.mover(20)
        robot.recargar(50)

        assertEquals(100, robot.obterBateria())
    }

    @Test
    fun testMoverDistanciaNegativa() {
        assertThrows(IllegalArgumentException::class.java) {
            robot.mover(-10)
        }
    }

    @Test
    fun testRecargarCantidadeNegativa() {
        assertThrows(IllegalArgumentException::class.java) {
            robot.recargar(-10)
        }
    }

    @Test
    fun testMoverDistanciaCero() {
        assertThrows(IllegalArgumentException::class.java) {
            robot.mover(0)
        }
    }

    @Test
    fun testRecargarCantidadeCero() {
        assertThrows(IllegalArgumentException::class.java) {
            robot.recargar(0)
        }
    }
}