package com.poolvision.pro56

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    private lateinit var previewView: PreviewView
    private lateinit var status: TextView
    private var cameraStarted = false

    private val cameraPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startCamera()
        else status.text = "Kamera icazəsi verilmədi. Demo rejimindən istifadə edə bilərsən."
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildScreen()
    }

    private fun buildScreen() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 18)
            setBackgroundColor(0xFF101014.toInt())
        }

        val title = TextView(this).apply {
            text = "POOLVISION  PRO  56"
            textSize = 23f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
            letterSpacing = 0.08f
        }
        page.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "BILLIARDS TRAINING & SHOT ANALYSIS"
            textSize = 11f
            setTextColor(0xFFE53935.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 22)
        }
        page.addView(subtitle, matchWrap())

        previewView = PreviewView(this).apply {
            setBackgroundColor(0xFF202027.toInt())
        }
        page.addView(previewView, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        status = TextView(this).apply {
            text = "Hazırdır. Kamera analizi yalnız məşq görüntüləri üçündür."
            textSize = 13f
            setTextColor(0xFFCCCCD4.toInt())
            setPadding(2, 14, 2, 14)
        }
        page.addView(status, matchWrap())

        val start = makeButton("KAMERA ANALİZİNİ BAŞLAT")
        start.setOnClickListener { requestCamera() }
        page.addView(start, buttonParams())

        val modeRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val eight = makeButton("8 BALL")
        val nine = makeButton("9 BALL")
        eight.setOnClickListener { status.text = "8 Ball məşq rejimi seçildi. Top qruplarını əl ilə qeyd et." }
        nine.setOnClickListener { status.text = "9 Ball məşq rejimi seçildi. Ən aşağı nömrəli top qaydasını izlə." }
        modeRow.addView(eight, LinearLayout.LayoutParams(0, 52, 1f).apply { marginEnd = 6 })
        modeRow.addView(nine, LinearLayout.LayoutParams(0, 52, 1f).apply { marginStart = 6 })
        page.addView(modeRow)

        val analyze = makeButton("ZƏRBƏ ANALİZİ")
        analyze.setOnClickListener {
            status.text = "Demo: masanın görüntüsündə ağ topu, hədəf topu və cibi seçərək məşq analizi apar."
        }
        page.addView(analyze, buttonParams())

        val note = TextView(this).apply {
            text = "Qeyd: Bu ilkin versiya kamera önizləməsi və məşq interfeysidir; avtomatik top tanıma və canlı oyuna müdaxilə daxil deyil."
            textSize = 10f
            setTextColor(0xFF888892.toInt())
            setPadding(0, 12, 0, 0)
        }
        page.addView(note, matchWrap())
        setContentView(page)
    }

    private fun requestCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) startCamera()
        else cameraPermission.launch(Manifest.permission.CAMERA)
    }

    private fun startCamera() {
        val future = ProcessCameraProvider.getInstance(this)
        future.addListener({
            val provider = future.get()
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(previewView.surfaceProvider)
            }
            try {
                provider.unbindAll()
                provider.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, preview)
                cameraStarted = true
                status.text = "Kamera aktivdir. Məşq masasını kameraya göstər."
            } catch (e: Exception) {
                status.text = "Kamera açıla bilmədi: ${e.localizedMessage}"
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun makeButton(label: String) = Button(this).apply {
        text = label
        isAllCaps = false
        textSize = 13f
        setTextColor(0xFFFFFFFF.toInt())
        backgroundTintList = android.content.res.ColorStateList.valueOf(0xFFE53935.toInt())
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun buttonParams() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, 54
    ).apply { topMargin = 8; bottomMargin = 5 }
}
