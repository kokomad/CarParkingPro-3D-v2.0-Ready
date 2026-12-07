package com.khader.parking

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.opengl.GLES30
import android.opengl.GLUtils
import kotlin.random.Random

object Art {

    fun createAsphaltTexture(): Int {
        val size = 256
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val rnd = Random(42)
        val pixels = IntArray(size * size)
        for (i in pixels.indices) {
            val base = 44 + rnd.nextInt(-8, 9)
            val speck = if (rnd.nextInt(55) == 0) 20 else 0
            pixels[i] = Color.rgb(base + speck, base + speck + 2, base + speck + 6)
        }
        bmp.setPixels(pixels, 0, size, 0, 0, size, size)

        val canvas = Canvas(bmp)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.color = Color.argb(40, 10, 12, 16)
        for (i in 0 until 10) {
            canvas.drawCircle(
                rnd.nextFloat() * size,
                rnd.nextFloat() * size,
                12f + rnd.nextFloat() * 20f,
                paint
            )
        }

        val texIds = IntArray(1)
        GLES30.glGenTextures(1, texIds, 0)
        val texId = texIds[0]
        GLES30.glBindTexture(GLES30.GL_TEXTURE_2D, texId)
        GLES30.glTexParameteri(GLES30.GL_TEXTURE_2D, GLES30.GL_TEXTURE_MIN_FILTER, GLES30.GL_LINEAR_MIPMAP_LINEAR)
        GLES30.glTexParameteri(GLES30.GL_TEXTURE_2D, GLES30.GL_TEXTURE_MAG_FILTER, GLES30.GL_LINEAR)
        GLES30.glTexParameteri(GLES30.GL_TEXTURE_2D, GLES30.GL_TEXTURE_WRAP_S, GLES30.GL_REPEAT)
        GLES30.glTexParameteri(GLES30.GL_TEXTURE_2D, GLES30.GL_TEXTURE_WRAP_T, GLES30.GL_REPEAT)
        GLUtils.texImage2D(GLES30.GL_TEXTURE_2D, 0, bmp, 0)
        GLES30.glGenerateMipmap(GLES30.GL_TEXTURE_2D)
        bmp.recycle()
        return texId
    }

    fun buildTargetSpotMesh(glModeTriangles: Int, w: Float, d: Float, r: Float, g: Float, b: Float): Mesh3D {
        val bar = 0.14f
        val h = 0.08f
        val hw = w / 2f
        val hd = d / 2f

        val frontBar = CarArt.boxVertices(w, h, bar, r, g, b, 1f, 0f, 0.01f, hd - bar / 2f)
        val backBar = CarArt.boxVertices(w, h, bar, r, g, b, 1f, 0f, 0.01f, -hd + bar / 2f)
        val leftBar = CarArt.boxVertices(bar, h, d, r, g, b, 1f, -hw + bar / 2f, 0.01f, 0f)
        val rightBar = CarArt.boxVertices(bar, h, d, r, g, b, 1f, hw - bar / 2f, 0.01f, 0f)
        val innerPad = CarArt.boxVertices(w - bar * 2f, 0.02f, d - bar * 2f, r * 0.7f, g * 0.7f, b * 0.7f, 0.45f, 0f, 0.005f, 0f)

        val all = frontBar + backBar + leftBar + rightBar + innerPad
        return Mesh3D(CarArt.createFloatBuffer(all), all.size / 7, glModeTriangles)
    }

    fun buildBarrierMesh(glModeTriangles: Int, length: Float = 3.2f): Mesh3D {
        val base = CarArt.boxVertices(length, 0.65f, 0.45f, 0.95f, 0.74f, 0.10f, 1f, 0f, 0f, 0f)
        val stripe = CarArt.boxVertices(length * 0.45f, 0.67f, 0.47f, 0.12f, 0.14f, 0.18f, 1f, 0f, 0f, 0f)
        val combined = base + stripe
        return Mesh3D(CarArt.createFloatBuffer(combined), combined.size / 7, glModeTriangles)
    }

    fun buildCarShadowMesh(glModeTriangles: Int, w: Float = 2.15f, d: Float = 4.55f): Mesh3D {
        val shadow = CarArt.boxVertices(w, 0.015f, d, 0.03f, 0.04f, 0.06f, 0.72f, 0f, 0.004f, 0f)
        return Mesh3D(CarArt.createFloatBuffer(shadow), shadow.size / 7, glModeTriangles)
    }
}
