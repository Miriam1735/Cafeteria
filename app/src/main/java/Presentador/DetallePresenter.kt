package Presentador

import Contrato.DetalleContrato
import Modelo.CafeteriaModelo
import Modelo.VariedadCafe

class DetallePresenter (private val vista: DetalleContrato.Vista): DetalleContrato.Presentador{

    private val modelo = CafeteriaModelo()
    private var cafe: VariedadCafe? = null

    override fun cargarCafe(id: Int) {
        cafe = modelo.obtenerCafePorId(id)
        cafe?.let {
            vista.mostrarDetalles(it)
        }
    }

    override fun calcularTotal(cantidad: Int) {
        cafe?.let {
            if (cantidad > it.stock) {
                vista.mostrarError("Stock insuficiente. Máximo: ${it.stock}")
                vista.mostrarTotal("$0.00")
            } else {
                vista.ocultarError()
                val total = it.precio * cantidad
                vista.mostrarTotal(String.format("$%.2f", total))
            }
        }

    }
}