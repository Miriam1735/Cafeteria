package Vista

import Contrato.DetalleContrato
import Modelo.VariedadCafe
import Presentador.DetallePresenter
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.R

class DetalleViewActivity: AppCompatActivity(), DetalleContrato.Vista {

    private lateinit var Presentador: DetalleContrato.Presentador
    private lateinit var txvNombre: TextView
    private lateinit var txvVariedad: TextView
    private lateinit var txvPrecio: TextView
    private lateinit var txvStock: TextView
    private lateinit var edtCantidadCompra: EditText
    private lateinit var txvTotal: TextView
    private lateinit var txvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_view)

        txvNombre = findViewById(R.id.txvNombre)
        txvVariedad = findViewById(R.id.txvVariedad)
        txvPrecio = findViewById(R.id.txvPrecio)
        txvStock = findViewById(R.id.txvStock)
        edtCantidadCompra = findViewById(R.id.edtCantidadCompra)
        txvTotal = findViewById(R.id.txvTotal)
        txvError = findViewById(R.id.txvError)

        Presentador = DetallePresenter(this)

        val idCafe = intent.getIntExtra("ID_CAFE", -1)
        if (idCafe != -1) {
            Presentador.cargarCafe(idCafe)
        }

        edtCantidadCompra.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                Presentador.calcularTotal(cantidad)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarDetalles(cafe: VariedadCafe) {
        txvNombre.text = cafe.nombre
        txvVariedad.text = cafe.descripcion
        txvPrecio.text = "Precio: $${cafe.precio}"
        txvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        txvTotal.text = "Total a pagar: $total"

    }

    override fun mostrarError(mensaje: String) {
        txvError.text = mensaje
        txvError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        txvError.visibility = TextView.GONE
    }
}