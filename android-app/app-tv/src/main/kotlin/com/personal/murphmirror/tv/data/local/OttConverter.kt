package com.personal.murphmirror.tv.data.local

import androidx.room.TypeConverter
import com.personal.murphmirror.tv.data.api.Ott

class OttConverter {
    @TypeConverter
    fun toOtt(code: String?): Ott? {
        return Ott.entries.firstOrNull { it.code == code }
    }

    @TypeConverter
    fun toCode(ott: Ott?): String? = ott?.code
}
