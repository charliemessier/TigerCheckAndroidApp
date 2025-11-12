package edu.auburn.tigercheck.data

import com.squareup.moshi.Json

data class FieldDto(
    val fieldType: String,      // "TEXT", "NUMBER", "RADIO", "CHECKBOX"
    val text: String,
    val options: List<String>
)

data class StationDto(
    val name: String,
    @Json(name = "field_list") val fields: List<FieldDto>
)

data class TemplateDto(
    val id: Int,
    val name: String,
    val stations: List<StationDto>
)
