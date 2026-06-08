package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekAlreadyBubbledSuppressor extends VisualInterruptionFilter {
    public Optional bubbles;
    public StatusBarStateController statusBarStateController;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public final boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (this.statusBarStateController.getState() != 0) {
            return false;
        }
        Optional map = this.bubbles.map(PeekAlreadyBubbledSuppressor$shouldSuppress$bubblesCanShowNotification$1.INSTANCE);
        return notificationEntry.isBubble() && ((Boolean) (map.isPresent() ? map.get() : Boolean.FALSE)).booleanValue();
    }
}
