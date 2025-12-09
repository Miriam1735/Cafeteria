package Contrato

import Modelo.VariedadCafe

interface DetalleContrato {
    interface  Vista {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presentador {
        fun cargarCafe(id: Int)
        fun calcularTotal(cantidad: Int)
    }

}