package com.example.verificador

import android.content.pm.ActivityInfo
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import com.example.verificador.utils.DatosBilletes

class TablaActivity : AppCompatActivity() {

    private val FILAS_TABLA = 15

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            // Forzar orientación horizontal
            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE

            setContentView(R.layout.activity_tabla)

            // Validar que recibimos datos
            if (!intent.hasExtra("DENOMINACION") || !intent.hasExtra("NUMERO_SERIE")) {
                Toast.makeText(this, "Error: No se recibieron datos", Toast.LENGTH_SHORT).show()
                finish()
                return
            }

            val denominacion = intent.getIntExtra("DENOMINACION", 0)
            val numeroSerie = intent.getLongExtra("NUMERO_SERIE", 0)

            // Validar datos
            if (denominacion == 0 || numeroSerie == 0L) {
                Toast.makeText(this, "Error: Datos inválidos", Toast.LENGTH_SHORT).show()
                finish()
                return
            }

            // Configurar título
            val txtTitulo = findViewById<TextView>(R.id.txtTituloTabla)
            txtTitulo.text = "Bs.$denominacion - N°: ${DatosBilletes.formatearNumero(numeroSerie)}"

            // Configurar scroll views
            configurarScrollViews()

            // Generar tabla
            generarTabla(denominacion, numeroSerie)

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun configurarScrollViews() {
        val scrollHorizontal = findViewById<HorizontalScrollView>(R.id.horizontalScrollView)
        val scrollVertical = findViewById<ScrollView>(R.id.scrollViewVertical)

        scrollHorizontal.apply {
            isHorizontalScrollBarEnabled = true
            isScrollbarFadingEnabled = false
        }

        scrollVertical.apply {
            isVerticalScrollBarEnabled = true
            isScrollbarFadingEnabled = false
        }
    }

    private fun generarTabla(denominacionBuscada: Int, numeroBuscado: Long) {
        val tablaLayout = findViewById<TableLayout>(R.id.tablaLayout)

        // Limpiar tabla
        tablaLayout.removeAllViews()

        // Generar filas (15 filas)
        for (i in 0 until FILAS_TABLA) {
            val tableRow = TableRow(this)
            tableRow.layoutParams = TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT,
                TableRow.LayoutParams.WRAP_CONTENT
            )

            // Agregar celdas para cada denominación
            DatosBilletes.denominaciones.forEach { denom ->
                val rango = DatosBilletes.obtenerRangoPorIndice(denom, i)

                if (rango != null) {
                    // Verificar si este es el número buscado
                    val esBuscado = (denom == denominacionBuscada &&
                            numeroBuscado >= rango.desde &&
                            numeroBuscado <= rango.hasta)

                    // Celda "Desde"
                    val txtDesde = crearTextView(
                        DatosBilletes.formatearNumero(rango.desde),
                        esBuscado
                    )

                    // Celda "Hasta"
                    val txtHasta = crearTextView(
                        DatosBilletes.formatearNumero(rango.hasta),
                        esBuscado
                    )

                    tableRow.addView(txtDesde)
                    tableRow.addView(txtHasta)
                } else {
                    // Mostrar guiones si no hay rango
                    tableRow.addView(crearTextView("—", false))
                    tableRow.addView(crearTextView("—", false))
                }
            }

            tablaLayout.addView(tableRow)
        }
    }

    private fun crearTextView(texto: String, resaltar: Boolean): TextView {
        return TextView(this).apply {
            this.text = texto
            layoutParams = TableRow.LayoutParams(
                0,
                TableRow.LayoutParams.WRAP_CONTENT,
                1f
            )
            setPadding(12, 8, 12, 8)
            gravity = Gravity.CENTER
            maxLines = 1

            if (resaltar) {
                setBackgroundColor(Color.parseColor("#FF9800"))
                setTextColor(Color.WHITE)
                textSize = 14f
            } else {
                setBackgroundColor(Color.WHITE)
                setTextColor(Color.BLACK)
                textSize = 12f
                // Borde sutil
                setBackgroundResource(android.R.drawable.edit_text)
            }
        }
    }

    // Restaurar orientación al salir
    override fun onPause() {
        super.onPause()
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

    override fun onStop() {
        super.onStop()
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

    override fun onDestroy() {
        super.onDestroy()
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }
}
