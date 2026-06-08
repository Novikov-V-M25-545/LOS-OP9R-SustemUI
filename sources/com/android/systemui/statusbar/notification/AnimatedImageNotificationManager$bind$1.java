package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatedImageNotificationManager$bind$1 implements OnHeadsUpChangedListener {
    public /* synthetic */ AnimatedImageNotificationManager this$0;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        AnimatedImageNotificationManager.access$updateAnimatedImageDrawables(this.this$0, notificationEntry);
    }
}
