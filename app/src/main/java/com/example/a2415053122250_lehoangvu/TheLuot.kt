package com.example.a2415053122250_lehoangvu

data class TheLuot(
    val maThe_2250 : String,
    val hoTen_2250 : String,
    val soLuot_2250 : Int,
    val tenVietTat_2250 : String,
    val nhomLuot_2250 : String
)

fun String.chuanHoaTen_2250(): String = trim()

fun String.vietTatTen_2250(): String {
    val t =trim()
    if (t.isEmpty()) return ""
    return  t.split(Regex("\\s+")).joinToString("") { it.first().uppercase()}
}
object QuyTacThe_2250 {
    fun taoMaThe_2250(soThuTu: Int) : String ="T$soThuTu"

    fun phanLoai_2250(soLuong: Int) : String = when (soLuong) {
        in 1..3 -> "Ít luot"
        in 4..6 -> " Vừa lượt"
        in 7..9 -> "Nhiều lượt"
        else -> "Không hợp lệ"
    }
}
