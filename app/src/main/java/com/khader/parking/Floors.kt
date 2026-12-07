package com.khader.parking

data class FloorSpec3D(
    val floorIndex: Int,
    val title: String,
    val arenaHalfSize: Float = 22f,
    val bgR: Float = 0.08f,
    val bgG: Float = 0.10f,
    val bgB: Float = 0.14f,
    val spotColorR: Float = 0.18f,
    val spotColorG: Float = 0.88f,
    val spotColorB: Float = 0.45f
)

object Floors {

    val allFloors: List<FloorSpec3D> = listOf(
        FloorSpec3D(
            floorIndex = 1,
            title = "الطابق 1 — الموقف المفتوح",
            arenaHalfSize = 22f,
            bgR = 0.08f, bgG = 0.10f, bgB = 0.14f,
            spotColorR = 0.18f, spotColorG = 0.88f, spotColorB = 0.45f
        ),
        FloorSpec3D(
            floorIndex = 2,
            title = "الطابق 2 — الساحة الضيقة",
            arenaHalfSize = 20f,
            bgR = 0.09f, bgG = 0.11f, bgB = 0.17f,
            spotColorR = 0.20f, spotColorG = 0.84f, spotColorB = 0.96f
        ),
        FloorSpec3D(
            floorIndex = 3,
            title = "الطابق 3 — تحدي الرجوع للخلف",
            arenaHalfSize = 22f,
            bgR = 0.13f, bgG = 0.09f, bgB = 0.12f,
            spotColorR = 0.98f, spotColorG = 0.78f, spotColorB = 0.18f
        ),
        FloorSpec3D(
            floorIndex = 4,
            title = "الطابق 4 — الاصطفاف الموازي الاحترافي",
            arenaHalfSize = 22f,
            bgR = 0.07f, bgG = 0.13f, bgB = 0.13f,
            spotColorR = 0.25f, spotColorG = 0.95f, spotColorB = 0.65f
        )
    )

    fun byIndex(index: Int): FloorSpec3D {
        return allFloors.firstOrNull { it.floorIndex == index } ?: allFloors.first()
    }
}
