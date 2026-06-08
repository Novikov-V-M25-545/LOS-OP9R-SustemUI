package com.android.systemui.statusbar.notification;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatedImageNotificationManager$bind$2 implements StatusBarStateController.StateListener {
    public /* synthetic */ AnimatedImageNotificationManager this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onExpandedChanged(boolean z) {
        AnimatedImageNotificationManager animatedImageNotificationManager = this.this$0;
        animatedImageNotificationManager.isStatusBarExpanded = z;
        Iterator it = ((NotifPipeline) animatedImageNotificationManager.notifCollection).getAllNotifs().iterator();
        while (it.hasNext()) {
            AnimatedImageNotificationManager.access$updateAnimatedImageDrawables(animatedImageNotificationManager, (NotificationEntry) it.next());
        }
    }
}
