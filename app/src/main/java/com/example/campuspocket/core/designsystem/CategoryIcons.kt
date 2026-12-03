package com.example.campuspocket.core.designsystem

import androidx.annotation.DrawableRes
import com.example.campuspocket.R

/**
 * Mapeo inteligente de íconos representativos para categorías de finanzas.
 */
object CategoryIcons {
    @DrawableRes
    fun getIconRes(categoryName: String, iconKey: String? = null): Int {
        val nameLower = categoryName.lowercase().trim()
        val keyLower = (iconKey ?: "").lowercase().trim()

        return when {
            keyLower == "withdrawal" || nameLower.contains("retiro") || nameLower.contains("cajero") || nameLower.contains("efectivo") -> R.drawable.ic_move_withdraw
            keyLower == "transfer" || nameLower.contains("transferencia") -> R.drawable.ic_move_transfer
            keyLower == "payment" || nameLower.contains("pago") || nameLower.contains("factura") || nameLower.contains("servicio") -> R.drawable.ic_move_payment
            keyLower == "income" || nameLower.contains("sueldo") || nameLower.contains("salario") || nameLower.contains("ingreso") || nameLower.contains("mesada") -> R.drawable.ic_move_income
            keyLower == "school" || nameLower.contains("educación") || nameLower.contains("educacion") || nameLower.contains("universidad") || nameLower.contains("colegio") || nameLower.contains("curso") || nameLower.contains("estudio") -> R.drawable.ic_dock_school_outline
            keyLower == "wallet" || nameLower.contains("ahorro") || nameLower.contains("banco") || nameLower.contains("cuenta") -> R.drawable.ic_dock_wallet_outline
            keyLower == "notes" || nameLower.contains("nota") -> R.drawable.ic_dock_notes_outline
            // Categorías de gasto comunes
            nameLower.contains("transporte") || nameLower.contains("bus") || nameLower.contains("metro") || nameLower.contains("taxi") || nameLower.contains("uber") || nameLower.contains("gasolina") || nameLower.contains("combustible") -> R.drawable.ic_move_transport
            nameLower.contains("comida") || nameLower.contains("aliment") || nameLower.contains("restaurante") || nameLower.contains("supermercado") || nameLower.contains("mercado") || nameLower.contains("desayuno") || nameLower.contains("almuerzo") || nameLower.contains("cena") || nameLower.contains("snack") -> R.drawable.ic_move_food
            nameLower.contains("ocio") || nameLower.contains("entreten") || nameLower.contains("juego") || nameLower.contains("cine") || nameLower.contains("fiesta") || nameLower.contains("bar") || nameLower.contains("cerveza") || nameLower.contains("copas") -> R.drawable.ic_move_entertainment
            nameLower.contains("salud") || nameLower.contains("médico") || nameLower.contains("medico") || nameLower.contains("farmacia") || nameLower.contains("hospital") || nameLower.contains("seguro") || nameLower.contains("medicin") -> R.drawable.ic_move_health
            nameLower.contains("suscrip") || nameLower.contains("netflix") || nameLower.contains("spotify") || nameLower.contains("prime") || nameLower.contains("disney") || nameLower.contains("membres") -> R.drawable.ic_move_subscription
            nameLower.contains("ropa") || nameLower.contains("zapato") || nameLower.contains("calzado") || nameLower.contains("vestir") -> R.drawable.ic_move_shopping
            nameLower.contains("hogar") || nameLower.contains("casa") || nameLower.contains("alquiler") || nameLower.contains("hipoteca") || nameLower.contains("luz") || nameLower.contains("agua") || nameLower.contains("internet") || nameLower.contains("teléfono") || nameLower.contains("telefono") -> R.drawable.ic_move_home
            else -> R.drawable.ic_move_expense
        }
    }
}
