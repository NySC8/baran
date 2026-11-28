package ir.baran.redesign

import android.content.Context

class Prefs(ctx: Context) {
    private val p = ctx.getSharedPreferences("baran", Context.MODE_PRIVATE)
    var theme: String
        get() = p.getString("theme", "green") ?: "green"
        set(v) = p.edit().putString("theme", v).apply()
    var scale: Float
        get() = p.getFloat("scale", 1.15f)
        set(v) = p.edit().putFloat("scale", v).apply()
}
