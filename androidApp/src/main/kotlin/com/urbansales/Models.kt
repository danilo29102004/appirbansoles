package com.urbansales

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ZapatillaCollection(
    @SerialName("hydra:member") val member: List<Zapatilla>
)

@Serializable
data class Zapatilla(
    val id: Int,
    val modelo: String,
    val marca: String,
    val precio: String,
    val talla: String? = null,
    val stock: Int? = null,
    val imagen: String? = null
)
