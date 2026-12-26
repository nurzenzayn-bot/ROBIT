package com.robit.id.island

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Lightweight receiver invoked by Notification.deleteIntent when the user
 * swipes away an Island.
 */
class IslandDismissReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != IslandDismissStore.ACTION_DISMISSED) return
        val id = intent.getIntExtra(IslandDismissStore.EXTRA_ISLAND_ID, -1)
        if (id < 0) return
        IslandDismissStore.markDismissed(id)
        IslandMarquee.stop(id)
        IslandPoster.forget(id)
        if (id == RobitNotifications.ID_PINNED) {
            PinnedController.forget()
        }
    }
}
