package com.example.imageeditor.ui

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun MaskPainter(
    imageBitmap: androidx.compose.ui.graphics.ImageBitmap,
    onMaskChanged: (Bitmap) -> Unit
) {
    var paths = remember { mutableStateListOf<Path>() }
    var currentPath = remember { Path() }

    Box {
        Image(
            bitmap = imageBitmap,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )

        Canvas(modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset -> currentPath.moveTo(offset.x, offset.y) },
                    onDrag = { change, _ -> currentPath.lineTo(change.position.x, change.position.y) },
                    onDragEnd = {
                        paths.add(currentPath)
                        currentPath = Path()
                    }
                )
            }
        ) {
            paths.forEach { drawPath(it, Color.Red, style = Stroke(20f)) }
            drawPath(currentPath, Color.Red, style = Stroke(20f))
        }
    }

    // Generate mask bitmap
    LaunchedEffect(paths) {
        val maskBitmap = Bitmap.createBitmap(
            imageBitmap.width,
            imageBitmap.height,
            Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(maskBitmap)
        val paint = Paint().apply {
            color = android.graphics.Color.RED
            strokeWidth = 20f
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
        }
        paths.forEach { path ->
            canvas.drawPath(path.asAndroidPath(), paint)
        }
        onMaskChanged(maskBitmap)
    }
}
