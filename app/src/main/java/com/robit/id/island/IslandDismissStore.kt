package com.robit.id.island

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.concurrent.ConcurrentHashMap

/**
 * Tracks Islands temporarily dismissed via swipe-to-dismiss so routine updates
 * do not immediately resurrect an Island the user just closed.
 * Call [clear] when a genuinely new event/session starts or a toggle is flipped.
 */
object IslandDismissStore {
    const val ACTION_DISMISSED = "com.robit.id.ISLAND_DISMISSED"
    const val EXTRA_ISLAND_ID = "island_id"

    private val dismissedIds = ConcurrentHashMap.newKeySet<Int>()

    fun markDismissed(id: Int) {
        dismissedIds.add(id)
    }

    fun isDismissed(id: Int): Boolean = dismissedIds.contains(id)

    fun clear(id: Int) {
        dismissedIds.remove(id)
    }

    fun clearAll() {
        dismissedIds.clear()
    }

    fun deleteIntent(ctx: Context, id: Int): PendingIntent =
        PendingIntent.getBroadcast(
            ctx.applicationContext,
            5000 + id,
            Intent(ctx.applicationContext, IslandDismissReceiver::class.java)
                .setAction(ACTION_DISMISSED)
                .putExtra(EXTRA_ISLAND_ID, id),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
}
