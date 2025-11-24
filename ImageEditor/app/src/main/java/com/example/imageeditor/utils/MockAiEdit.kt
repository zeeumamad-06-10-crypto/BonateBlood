package com.example.imageeditor.utils

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

object MockAiEdit {
    fun applyMockEdit(original: Bitmap, mask: Bitmap?, prompt: String): Bitmap {
        val result = original.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(result)
        val paint = Paint().apply {
            color = Color.argb(80, 255, 0, 0) // semi-transparent red overlay
            style = Paint.Style.FILL
        }
        mask?.let {
            canvas.drawBitmap(it, 0f, 0f, paint)
        }
        return result
    }
}
