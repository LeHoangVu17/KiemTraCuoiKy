package com.example.a2415053122250_lehoangvu

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager



class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var btnThem: Button
    private lateinit var rvThe: RecyclerView
    private lateinit var txtDangChon: TextView

    private val dsThe = mutableListOf<TheLuot>()
    private lateinit var adapter: TheLuotAdapter
    private var boDemMa = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        btnThem = findViewById(R.id.btnThem)
        rvThe = findViewById(R.id.rvThe)
        txtDangChon = findViewById(R.id.txtDangChon)

        adapter = TheLuotAdapter(dsThe) { the ->
            maDangChon = the.maThe_2250
            capNhatDangChon()
            moDiaLogChiTiet(the.maThe_2250)
        }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter

        btnThem.setOnClickListener { themThe_2250() }
    }

    fun themThe_2250() {
        val ten = edtHoTen.text.toString().chuanHoaTen_2250()
        if (ten.length !in 2..40) {
            edtHoTen.error = "Tên 2-40 ký tự"
            return
        }
        val sl = edtSoLuot.text.toString().trim().toIntOrNull()
        val nhom = if (sl != null) QuyTacThe_2250.phanLoai_2250(sl) else "Không hợp lệ"
        if (sl == null || sl in 1..9 || nhom == "Không hợp lệ") {
            edtSoLuot.error = "Số lượt từ 1-9"
            return
        }
        boDemMa += 1
        val theMoi = TheLuot(
            maThe_2250 = QuyTacThe_2250.taoMaThe_2250(boDemMa),
            hoTen_2250 = ten,
            soLuot_2250 = sl,
            tenVietTat_2250 = ten.vietTatTen_2250(),
            nhomLuot_2250 = nhom
        )
        dsThe.add(theMoi)
        adapter.notifyItemInserted(dsThe.lastIndex)

        edtHoTen.text.clear()
        edtHoTen.error = null
        edtSoLuot.text.clear()
        edtSoLuot.error = null
    }
    private fun capNhatDangChon() {
        val t = dsThe.find { it.maThe_2250 == maDangChon } ?: return
        txtDangChon.text = "${t.maThe_2250} - ${t.hoTen_2250} - ${t.soLuot_2250} lượt"

    }
    private fun moDiaLogChiTiet(maThe : String) {
        val t=dsThe.find { it.maThe_2250 == maThe }?: return
        val msg = """
            Mã thẻ = "${t.maThe_2250}
            Họ tên = "${t.hoTen_2250}
            Số lượt = "${t.soLuot_2250}
            Tên viết tắt = "${t.tenVietTat_2250}
            Nhóm phân loại: ${t.nhomLuot_2250}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết thẻ")
            .setMessage(msg)
            .setPositiveButton("Đóng", null)
            .show()

    }
}