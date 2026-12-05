package com.example.data.curriculum

object RotationScheduler {
    const val ROTATION_INTERVAL_MS: Long = 30L * 60L * 60L * 1000L

    fun currentCycleIndex(nowMs: Long = System.currentTimeMillis()): Long {
        return nowMs.coerceAtLeast(0L) / ROTATION_INTERVAL_MS
    }

    fun remainingUntilNextRotationMs(nowMs: Long = System.currentTimeMillis()): Long {
        val safeNow = nowMs.coerceAtLeast(0L)
        val elapsedInCycle = safeNow % ROTATION_INTERVAL_MS
        return ROTATION_INTERVAL_MS - elapsedInCycle
    }

    fun formatRemainingRotationAr(remainingMs: Long): String {
        val totalMinutes = (remainingMs / 60_000L).coerceAtLeast(1L)
        val hours = totalMinutes / 60L
        val minutes = totalMinutes % 60L
        return when {
            hours > 0L && minutes > 0L -> "$hours س و $minutes د"
            hours > 0L -> "$hours ساعة"
            else -> "$minutes دقيقة"
        }
    }
}
