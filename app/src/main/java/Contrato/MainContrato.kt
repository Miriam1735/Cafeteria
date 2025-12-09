package Contrato

interface MainContrato {
    interface Vista {
        fun mostrarCafes(nombres: List<String>)
        fun navegarADetalles(idCafe: Int)
    }

    interface Presentador {
        fun cargarCafes()
        fun onVerDetallesSeleccionado(posicion: Int)
    }
}