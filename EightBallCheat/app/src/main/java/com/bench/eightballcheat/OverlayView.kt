package com.bench.eightballcheat

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.view.View
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

class OverlayView(context: Context) : View(context) {

    private var cueBallX = 540f
    private var cueBallY = 960f
    private var angleRad = (-PI / 4).toFloat()
    private val lineLength = 900f
    private val reflectLength = 600f

    private val linePaint = Paint().apply {
        color = Color.GREEN
        strokeWidth = 4f
        style = Paint.Style.STROKE
        pathEffect = DashPathEffect(floatArrayOf(20f, 10f), 0f)
        isAntiAlias = true
    }

    private val reflectPaint = Paint().apply {
        color = Color.BLUE
        strokeWidth = 3f
        style = Paint.Style.STROKE
        pathEffect = DashPathEffect(floatArrayOf(15f, 8f), 0f)
        isAntiAlias = true
    }

    private val cueBallDotPaint = Paint().apply {
        color = Color.YELLOW
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    private val impactDotPaint = Paint().apply {
        color = Color.RED
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    fun updateAim(newAngle: Float, ballX: Float, ballY: Float) {
        angleRad = newAngle
        cueBallX = ballX
        cueBallY = ballY
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Impact point
        val impactX = cueBallX + cos(angleRad) * lineLength
        val impactY = cueBallY + sin(angleRad) * lineLength

        // Draw main guideline
        canvas.drawLine(cueBallX, cueBallY, impactX, impactY, linePaint)

        // Reflection angle (mirror on Y axis for simple table reflection)
        val reflectAngle = (PI - angleRad).toFloat()
        val reflectEndX = impactX + cos(reflectAngle) * reflectLength
        val reflectEndY = impactY + sin(reflectAngle) * reflectLength

        // Draw reflection line
        canvas.drawLine(impactX, impactY, reflectEndX, reflectEndY, reflectPaint)

        // Cue ball dot
        canvas.drawCircle(cueBallX, cueBallY, 12f, cueBallDotPaint)

        // Impact dot
        canvas.drawCircle(impactX, impactY, 10f, impactDotPaint)
    }
}
