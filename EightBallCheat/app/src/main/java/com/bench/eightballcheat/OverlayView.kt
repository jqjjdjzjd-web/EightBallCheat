package com.bench.eightballcheat

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.view.View

class OverlayView(context: Context) : View(context) {

    private val linePaint = Paint().apply {
        color = Color.GREEN
        strokeWidth = 8f
        style = Paint.Style.STROKE
        pathEffect = DashPathEffect(floatArrayOf(30f, 15f), 0f)
        isAntiAlias = true
    }

    private val dotPaint = Paint().apply {
        color = Color.YELLOW
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()
        val cx = w / 2f
        val cy = h / 2f

        // Ligne verticale du centre vers le bas
        canvas.drawLine(cx, cy, cx, h, linePaint)

        // Ligne diagonale gauche
        canvas.drawLine(cx, cy, cx - w * 0.3f, h, linePaint)

        // Ligne diagonale droite
        canvas.drawLine(cx, cy, cx + w * 0.3f, h, linePaint)

        // Point jaune au centre (position bille)
        canvas.drawCircle(cx, cy, 20f, dotPaint)

        // Point rouge en bas (impact)
        dotPaint.color = Color.RED
        canvas.drawCircle(cx, h - 50f, 15f, dotPaint)
    }
}
