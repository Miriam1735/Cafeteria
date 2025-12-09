package Presentador

import Contrato.MainContrato
import Modelo.CafeteriaModelo
import Modelo.VariedadCafe

class MainPresenter(private val vista: MainContrato.Vista): MainContrato.Presentador {

    private val modelo = CafeteriaModelo()
    private var listaCafes = emptyList<VariedadCafe>()

    override fun cargarCafes() {
        listaCafes = modelo.obtenerVariedadesDeCafe()
        val nombres = listaCafes.map { it.nombre }
        vista.mostrarCafes(nombres)

    }

    override fun onVerDetallesSeleccionado(posicion: Int) {
        if (posicion in listaCafes.indices) {
            val cafeSeleccionado = listaCafes[posicion]
            vista.navegarADetalles(cafeSeleccionado.id)
        }
    }
}