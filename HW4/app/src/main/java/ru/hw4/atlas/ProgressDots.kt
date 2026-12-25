package ru.hw4.atlas

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

// Обычный View. Все точки рисуются на Canvas без библиотек индикаторов.
class ProgressDots(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val dp = resources.displayMetrics.density
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = 1.4f * dp }
    private val active = context.getColor(R.color.dot_active)
    private val outline = context.getColor(R.color.line)
    private var count = 0
    private var current = 0

    fun showStep(index: Int, total: Int) {
        count = total
        current = index
        contentDescription = context.getString(R.string.progress, index + 1, total)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val spacing = 23f * dp
        val firstX = (width - (count - 1) * spacing) / 2f
        for (i in 0 until count) {
            val selected = i == current
            paint.style = if (selected) Paint.Style.FILL else Paint.Style.STROKE
            paint.color = if (selected) active else outline
            val radius = if (selected) 5.5f * dp else 4.7f * dp
            canvas.drawCircle(firstX + i * spacing, height / 2f, radius, paint)
        }
    }
}
