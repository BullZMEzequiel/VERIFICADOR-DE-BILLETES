package com.example.verificador.utils

import com.example.verificador.models.RangoBillete
object DatosBilletes {
    val rangosInvalidos = mapOf(
        10 to listOf(
            RangoBillete(77100001, 77550000),
            RangoBillete(78000001, 78450000),
            RangoBillete(78900001, 96350000),
            RangoBillete(96350001, 96800000),
            RangoBillete(96800001, 97250000),
            RangoBillete(98150001, 98600000),
            RangoBillete(104900001, 105350000),
            RangoBillete(105350001, 105800000),
            RangoBillete(106700001, 107150000),
            RangoBillete(107600001, 108050000),
            RangoBillete(108050001, 108500000),
            RangoBillete(109400001, 109850000)
        ),
        20 to listOf(
            RangoBillete(87280145, 91646549),
            RangoBillete(96650001, 97100000),
            RangoBillete(99800001, 100250000),
            RangoBillete(100250001, 100700000),
            RangoBillete(109250001, 109700000),
            RangoBillete(110600001, 111050000),
            RangoBillete(111050001, 111500000),
            RangoBillete(111950001, 112400000),
            RangoBillete(112400001, 112850000),
            RangoBillete(112850001, 113300000),
            RangoBillete(114200001, 114650000),
            RangoBillete(115100001, 115550000),
            RangoBillete(118700001, 119150000),
            RangoBillete(119150001, 119600000),
            RangoBillete(120500001, 120950000)
        ),
        50 to listOf(
            RangoBillete(67250001, 67700000),
            RangoBillete(69050001, 69500000),
            RangoBillete(69500001, 69950000),
            RangoBillete(69950001, 70400000),
            RangoBillete(70400001, 70850000),
            RangoBillete(70850001, 71300000),
            RangoBillete(76310012, 85139995),
            RangoBillete(86400001, 86850000),
            RangoBillete(90900001, 91350000),
            RangoBillete(91800001, 92250000)
        )

    )
    val denominaciones = listOf(50, 20, 10);

    fun formatearNumero(numero: Long): String{
        return String.format("%,d", numero).replace( ",",  ".")
    }
    fun verificarBillete(denominacion:Int, numeroSerie: Long): Boolean {
        val rangos = rangosInvalidos[denominacion] ?: return false
        return rangos.any { numeroSerie in it.desde..it.hasta }
    }
    fun obtenerMaxFilas(): Int {
        return denominaciones.maxOfOrNull { denominacion ->
            rangosInvalidos[denominacion]?.size ?: 0
        } ?: 0
    }
    fun obtenerRangoPorIndice(denominacion: Int, indice: Int): RangoBillete? {
        return rangosInvalidos[denominacion]?.getOrNull(indice)
    }
}