package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.ai.AsistenGagal
import com.example.jurnalkebunkampus.ai.JENIS
import com.example.jurnalkebunkampus.ai.KEBUN
import com.example.jurnalkebunkampus.ai.SKEMA_SARAN
import com.example.jurnalkebunkampus.ai.susunPrompt
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AsistenTest {
    @Test
    fun promptMemuatDaftarDanDeskripsiDiAkhir() {
        val prompt = susunPrompt("tanam kangkung di embung")
        JENIS.forEach { assertTrue(it in prompt) }
        KEBUN.forEach { assertTrue(it in prompt) }
        assertTrue(prompt.endsWith("<deskripsi>tanam kangkung di embung</deskripsi>"))
    }

    @Test
    fun skemaMemakaiDaftarYangSama() {
        assertEquals(JENIS, SKEMA_SARAN.properties!!["jenis"]!!.enum)
        assertEquals(KEBUN, SKEMA_SARAN.properties!!["kebun"]!!.enum)
    }

    @Test
    fun asistenGagalMengembalikanFailure() = runTest {
        assertTrue(AsistenGagal().sarankan("apa saja").isFailure)
    }
}
