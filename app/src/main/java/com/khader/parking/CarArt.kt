package com.khader.parking

import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import kotlin.math.cos
import kotlin.math.sin

data class Mesh3D(
    val vertexBuffer: FloatBuffer,
    val vertexCount: Int,
    val mode: Int
)

object CarArt {

    fun createFloatBuffer(data: FloatArray): FloatBuffer {
        return ByteBuffer.allocateDirect(data.size * 4)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()
            .apply {
                put(data)
                position(0)
            }
    }

    fun boxVertices(
        w: Float,
        h: Float,
        d: Float,
        r: Float,
        g: Float,
        b: Float,
        a: Float = 1f,
        offsetX: Float = 0f,
        offsetY: Float = 0f,
        offsetZ: Float = 0f
    ): FloatArray {
        val hw = w / 2f + offsetX
        val lw = -w / 2f + offsetX
        val hh = h + offsetY
        val lh = offsetY
        val hd = d / 2f + offsetZ
        val ld = -d / 2f + offsetZ

        fun v(x: Float, y: Float, z: Float, shade: Float): FloatArray {
            return floatArrayOf(
                x, y, z,
                (r * shade).coerceIn(0f, 1f),
                (g * shade).coerceIn(0f, 1f),
                (b * shade).coerceIn(0f, 1f),
                a
            )
        }

        val faces = listOf(
            listOf(v(lw, lh, hd, 0.96f), v(hw, lh, hd, 0.96f), v(hw, hh, hd, 1.02f),
                   v(lw, lh, hd, 0.96f), v(hw, hh, hd, 1.02f), v(lw, hh, hd, 1.02f)),
            listOf(v(hw, lh, ld, 0.74f), v(lw, lh, ld, 0.74f), v(lw, hh, ld, 0.82f),
                   v(hw, lh, ld, 0.74f), v(lw, hh, ld, 0.82f), v(hw, hh, ld, 0.82f)),
            listOf(v(hw, lh, hd, 0.86f), v(hw, lh, ld, 0.80f), v(hw, hh, ld, 0.90f),
                   v(hw, lh, hd, 0.86f), v(hw, hh, ld, 0.90f), v(hw, hh, hd, 0.94f)),
            listOf(v(lw, lh, ld, 0.80f), v(lw, lh, hd, 0.86f), v(lw, hh, hd, 0.94f),
                   v(lw, lh, ld, 0.80f), v(lw, hh, hd, 0.94f), v(lw, hh, ld, 0.90f)),
            listOf(v(lw, hh, hd, 1.08f), v(hw, hh, hd, 1.08f), v(hw, hh, ld, 1.02f),
                   v(lw, hh, hd, 1.08f), v(hw, hh, ld, 1.02f), v(lw, hh, ld, 1.02f)),
            listOf(v(lw, lh, ld, 0.50f), v(hw, lh, ld, 0.50f), v(hw, lh, hd, 0.50f),
                   v(lw, lh, ld, 0.50f), v(hw, lh, hd, 0.50f), v(lw, lh, hd, 0.50f))
        )

        val out = FloatArray(36 * 7)
        var idx = 0
        for (face in faces) {
            for (pt in face) {
                for (f in pt) {
                    out[idx++] = f
                }
            }
        }
        return out
    }

    fun buildCarMesh(
        glModeTriangles: Int,
        bodyR: Float = 0.14f,
        bodyG: Float = 0.62f,
        bodyB: Float = 0.96f
    ): Mesh3D {
        val chassis = boxVertices(
            w = 1.90f, h = 0.58f, d = 4.24f,
            r = bodyR, g = bodyG, b = bodyB,
            offsetY = 0.26f
        )
        val bumperFront = boxVertices(
            w = 1.94f, h = 0.24f, d = 0.25f,
            r = 0.15f, g = 0.17f, b = 0.21f,
            offsetY = 0.24f, offsetZ = 2.08f
        )
        val bumperRear = boxVertices(
            w = 1.94f, h = 0.24f, d = 0.25f,
            r = 0.15f, g = 0.17f, b = 0.21f,
            offsetY = 0.24f, offsetZ = -2.08f
        )
        val cabin = boxVertices(
            w = 1.54f, h = 0.50f, d = 2.15f,
            r = 0.13f, g = 0.18f, b = 0.25f,
            offsetY = 0.84f, offsetZ = -0.18f
        )
        val roofCap = boxVertices(
            w = 1.46f, h = 0.06f, d = 1.75f,
            r = bodyR * 0.92f, g = bodyG * 0.92f, b = bodyB * 0.92f,
            offsetY = 1.34f, offsetZ = -0.22f
        )
        val headlightLeft = boxVertices(
            w = 0.34f, h = 0.15f, d = 0.08f,
            r = 1.0f, g = 0.96f, b = 0.70f,
            offsetX = -0.62f, offsetY = 0.54f, offsetZ = 2.14f
        )
        val headlightRight = boxVertices(
            w = 0.34f, h = 0.15f, d = 0.08f,
            r = 1.0f, g = 0.96f, b = 0.70f,
            offsetX = 0.62f, offsetY = 0.54f, offsetZ = 2.14f
        )
        val taillightLeft = boxVertices(
            w = 0.36f, h = 0.14f, d = 0.08f,
            r = 0.98f, g = 0.14f, b = 0.16f,
            offsetX = -0.62f, offsetY = 0.56f, offsetZ = -2.14f
        )
        val taillightRight = boxVertices(
            w = 0.36f, h = 0.14f, d = 0.08f,
            r = 0.98f, g = 0.14f, b = 0.16f,
            offsetX = 0.62f, offsetY = 0.56f, offsetZ = -2.14f
        )

        val combined = chassis + bumperFront + bumperRear + cabin + roofCap +
            headlightLeft + headlightRight + taillightLeft + taillightRight

        return Mesh3D(
            vertexBuffer = createFloatBuffer(combined),
            vertexCount = combined.size / 7,
            mode = glModeTriangles
        )
    }

    fun buildWheelMesh(glModeTriangles: Int, radius: Float = 0.36f, width: Float = 0.26f): Mesh3D {
        val segments = 18
        val list = ArrayList<Float>(segments * 24 * 7)

        fun pushVertex(x: Float, y: Float, z: Float, r: Float, g: Float, b: Float) {
            list.add(x); list.add(y); list.add(z)
            list.add(r); list.add(g); list.add(b); list.add(1.0f)
        }

        val halfW = width / 2f
        for (i in 0 until segments) {
            val a0 = (i.toFloat() / segments) * (Math.PI * 2.0)
            val a1 = ((i + 1).toFloat() / segments) * (Math.PI * 2.0)

            val y0 = (cos(a0) * radius).toFloat()
            val z0 = (sin(a0) * radius).toFloat()
            val y1 = (cos(a1) * radius).toFloat()
            val z1 = (sin(a1) * radius).toFloat()

            pushVertex(halfW, y0, z0, 0.12f, 0.13f, 0.15f)
            pushVertex(-halfW, y0, z0, 0.10f, 0.11f, 0.13f)
            pushVertex(-halfW, y1, z1, 0.10f, 0.11f, 0.13f)

            pushVertex(halfW, y0, z0, 0.12f, 0.13f, 0.15f)
            pushVertex(-halfW, y1, z1, 0.10f, 0.11f, 0.13f)
            pushVertex(halfW, y1, z1, 0.12f, 0.13f, 0.15f)

            val rimShade = if (i % 3 == 0) 0.55f else 0.26f
            pushVertex(halfW, 0f, 0f, rimShade, rimShade, rimShade + 0.04f)
            pushVertex(halfW, y0, z0, 0.18f, 0.20f, 0.22f)
            pushVertex(halfW, y1, z1, 0.18f, 0.20f, 0.22f)

            pushVertex(-halfW, 0f, 0f, rimShade * 0.8f, rimShade * 0.8f, rimShade * 0.8f)
            pushVertex(-halfW, y1, z1, 0.15f, 0.16f, 0.18f)
            pushVertex(-halfW, y0, z0, 0.15f, 0.16f, 0.18f)
        }

        val arr = list.toFloatArray()
        return Mesh3D(createFloatBuffer(arr), arr.size / 7, glModeTriangles)
    }

    fun buildGroundBaseMesh(glModeTriangles: Int, halfSize: Float = 26f): Mesh3D {
        val slab = boxVertices(
            w = halfSize * 2f,
            h = 0.10f,
            d = halfSize * 2f,
            r = 0.16f,
            g = 0.18f,
            b = 0.21f,
            offsetY = -0.10f
        )
        return Mesh3D(createFloatBuffer(slab), slab.size / 7, glModeTriangles)
    }

    fun buildGroundGridMesh(glModeLines: Int, halfSize: Float = 24f, step: Float = 2f): Mesh3D {
        val verts = ArrayList<Float>()
        fun linePt(x: Float, y: Float, z: Float, r: Float, g: Float, b: Float) {
            verts.add(x); verts.add(y); verts.add(z)
            verts.add(r); verts.add(g); verts.add(b); verts.add(1f)
        }

        var p = -halfSize
        while (p <= halfSize + 0.001f) {
            val isMajor = kotlin.math.abs(p % 6f) < 0.05f
            val c = if (isMajor) 0.36f else 0.24f
            linePt(p, 0.008f, -halfSize, c, c + 0.02f, c + 0.04f)
            linePt(p, 0.008f, halfSize, c, c + 0.02f, c + 0.04f)

            linePt(-halfSize, 0.008f, p, c, c + 0.02f, c + 0.04f)
            linePt(halfSize, 0.008f, p, c, c + 0.02f, c + 0.04f)
            p += step
        }

        val arr = verts.toFloatArray()
        return Mesh3D(createFloatBuffer(arr), arr.size / 7, glModeLines)
    }
}
