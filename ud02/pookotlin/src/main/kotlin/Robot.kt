class Robot : Recargable, Movible {

    private var bateria: Int = 100
    private var distanciaPercorrida: Int = 0

    override fun recargar(cantidade: Int) {
        require(cantidade > 0)

        bateria += minOf(cantidade, 100 - bateria)
    }

    override fun obterBateria(): Int {
        return bateria
    }

    override fun mover(distancia: Int): Boolean {
        require(distancia > 0)

        if (distancia > bateria) {
            return false
        }

        bateria -= distancia
        distanciaPercorrida += distancia

        return true
    }

    override fun obterDistancia(): Int {
        return distanciaPercorrida
    }
}