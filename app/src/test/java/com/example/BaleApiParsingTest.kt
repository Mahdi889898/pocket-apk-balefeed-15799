package com.example

import com.example.data.model.BaleResponse
import com.example.data.model.BaleUpdate
import com.example.data.model.BaleUser
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BaleApiParsingTest {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Test
    fun parsesBaleGetMeAndUpdatesJson() {
        val meJson = """{"ok":true,"result":{"id":2097469577,"is_bot":true,"first_name":"جایزه","username":"jayezeeeh_bot"}}"""
        val meType = Types.newParameterizedType(BaleResponse::class.java, BaleUser::class.java)
        val meResp = moshi.adapter<BaleResponse<BaleUser>>(meType).fromJson(meJson)
        assertTrue(meResp?.ok == true)
        assertEquals("جایزه", meResp?.result?.firstName)
        assertEquals("jayezeeeh_bot", meResp?.result?.username)

        val updatesJson = """{"ok":true,"result":[{"update_id":5,"message":{"message_id":31,"from":{"id":60123458,"is_bot":false,"first_name":"مهدی","last_name":"","username":"mz8898"},"date":1796681002,"chat":{"id":60123458,"type":"private","username":"mz8898","first_name":"مهدی"},"text":"سلام"}}]}"""
        val listType = Types.newParameterizedType(List::class.java, BaleUpdate::class.java)
        val updatesType = Types.newParameterizedType(BaleResponse::class.java, listType)
        val updatesResp = moshi.adapter<BaleResponse<List<BaleUpdate>>>(updatesType).fromJson(updatesJson)
        assertTrue(updatesResp?.ok == true)
        assertEquals(1, updatesResp?.result?.size)
        assertEquals("سلام", updatesResp?.result?.first()?.primaryMessage()?.text)
    }
}
