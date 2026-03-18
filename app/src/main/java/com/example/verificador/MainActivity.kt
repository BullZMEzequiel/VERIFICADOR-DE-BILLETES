package com.example.verificador

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.style.TabStopSpan
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import com.example.verificador.utils.DatosBilletes

class MainActivity : AppCompatActivity() {
    //Variables Globales
    private var ultimaDenominacion: Int=0
    private var ultimoNumeroSerie: Long=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinnerDenominacion = findViewById<Spinner>(R.id.spinnerDenominacion)
        val editNumeroSerie = findViewById<EditText>(R.id.editNumeroSerie)
        val btnVerificar = findViewById<Button>(R.id.btnVerificar)
        val btnVerTabla = findViewById<Button>(R.id.btnVerTabla)
        val btnContacto = findViewById<Button>(R.id.btnContacto)


        btnVerificar.setOnClickListener{
            val denominacionStr = spinnerDenominacion.selectedItem.toString()
            val numeroSerieStr= editNumeroSerie.text.toString()

            //validacion basica
            if (denominacionStr=="Seleccione"){
                Toast.makeText(this, "Seleccione una denominacion", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (numeroSerieStr.isEmpty()){
                Toast.makeText(this, "Ingrese un numero de serie", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val denominacion = denominacionStr.replace("Bs. ","").toInt()
                val numeroSerie = numeroSerieStr.toLong()

                ultimaDenominacion = denominacion
                ultimoNumeroSerie= numeroSerie

                //verificar si e billete es valido
                val esInvalido= DatosBilletes.verificarBillete(denominacion,numeroSerie)
                val mensaje= if (esInvalido){
                    "☢ BILLETE SIN VALOR LEGAL"
                }else{
                    "BILLETE VALIDO..✓"
                }

                Toast.makeText(this,mensaje, Toast.LENGTH_SHORT).show()

            } catch (e:NumberFormatException){
                Toast.makeText(this, "Numero de serie Invalido", Toast.LENGTH_SHORT).show()

            }
        }

        btnVerTabla.setOnClickListener {
            if (ultimaDenominacion == 0 || ultimoNumeroSerie == 0L) {

                Toast.makeText(this, "Primero verifique un Billete", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val i = Intent(this,TablaActivity::class.java).apply {
                putExtra("DENOMINACION",ultimaDenominacion)
                putExtra("NUMERO_SERIE",ultimoNumeroSerie)
            }
            startActivity(i)
        }

        btnContacto.setOnClickListener{
            val i=Intent(this,ContactoActivity::class.java)
            startActivity(i)

        }
    }
}