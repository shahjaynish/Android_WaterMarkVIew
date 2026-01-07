package com.ext.watermarkview

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import kotlin.math.hypot

class WaterMarkView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    /* ---------- TEXT ---------- */
    private var watermarkText: String? = null
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.GRAY
        textSize = 48f
        alpha = 80
        textAlign = Paint.Align.CENTER
    }

    /* ---------- IMAGE ---------- */
    private var watermarkBitmap: Bitmap? = null
    private var imageScale = 1f
    private val imagePaint = Paint(Paint.ANTI_ALIAS_FLAG)

    /* ---------- COMMON ---------- */
    private var rotationAngle = -30f
    private var repeat = false
    private var spacing = 200f

    init {
        context.obtainStyledAttributes(attrs, R.styleable.WaterMarkView).apply {

            // Text
            watermarkText = getString(R.styleable.WaterMarkView_wm_text)
            textPaint.color = getColor(
                R.styleable.WaterMarkView_wm_textColor,
                Color.GRAY
            )
            textPaint.textSize = getDimension(
                R.styleable.WaterMarkView_wm_textSize,
                48f
            )

            // Image
            val imageResId = getResourceId(
                R.styleable.WaterMarkView_wm_image,
                0
            )
            if (imageResId != 0) {
                watermarkBitmap = BitmapFactory.decodeResource(resources, imageResId)
            }
            imageScale = getFloat(R.styleable.WaterMarkView_wm_imageScale, 1f)

            // Common
            rotationAngle = getFloat(R.styleable.WaterMarkView_wm_rotation, -30f)
            val opacity = getInt(R.styleable.WaterMarkView_wm_opacity, 80)
            textPaint.alpha = opacity
            imagePaint.alpha = opacity

            // Repeat
            repeat = getBoolean(R.styleable.WaterMarkView_wm_repeat, false)
            spacing = getDimension(R.styleable.WaterMarkView_wm_spacing, 200f)

            recycle()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.save()
        canvas.rotate(rotationAngle, width / 2f, height / 2f)

        if (repeat) {
            drawRepeated(canvas)
        } else {
            drawSingle(canvas)
        }

        canvas.restore()
    }

    /* ---------- SINGLE ---------- */
    private fun drawSingle(canvas: Canvas) {
        watermarkBitmap?.let {
            drawImage(canvas, width / 2f, height / 2f)
        } ?: watermarkText?.let {
            drawText(canvas, it, width / 2f, height / 2f)
        }
    }

    /* ---------- REPEAT ---------- */
    private fun drawRepeated(canvas: Canvas) {
        val maxSize = hypot(width.toDouble(), height.toDouble()).toFloat()

        var y = -maxSize
        while (y < maxSize) {
            var x = -maxSize
            while (x < maxSize) {

                watermarkBitmap?.let {
                    drawImage(canvas, x, y)
                } ?: watermarkText?.let {
                    drawText(canvas, it, x, y)
                }

                x += spacing
            }
            y += spacing
        }
    }

    /* ---------- DRAW HELPERS ---------- */
    private fun drawText(canvas: Canvas, text: String, x: Float, y: Float) {
        val baseline = y - (textPaint.descent() + textPaint.ascent()) / 2
        canvas.drawText(text, x, baseline, textPaint)
    }

    private fun drawImage(canvas: Canvas, x: Float, y: Float) {
        watermarkBitmap?.let { bitmap ->
            val w = bitmap.width * imageScale
            val h = bitmap.height * imageScale

            val rect = RectF(
                x - w / 2,
                y - h / 2,
                x + w / 2,
                y + h / 2
            )
            canvas.drawBitmap(bitmap, null, rect, imagePaint)
        }
    }

    /* ---------- PUBLIC APIs ---------- */
    fun setRepeat(enable: Boolean) {
        repeat = enable
        invalidate()
    }
}
