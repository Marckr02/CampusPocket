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
            else -> R.drawable.ic_move_expense
        }
    }
}
