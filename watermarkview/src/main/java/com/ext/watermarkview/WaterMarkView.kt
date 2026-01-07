package com.ext.watermarkview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class WaterMarkView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.GRAY
        textSize = 48f
        alpha = 80
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val text = "Sample Watermark"

        canvas.save()
        canvas.rotate(-30f, width / 2f, height / 2f)
        canvas.drawText(
            text,
            width / 4f,
            height / 2f,
            paint
        )
        canvas.restore()
    }
}
