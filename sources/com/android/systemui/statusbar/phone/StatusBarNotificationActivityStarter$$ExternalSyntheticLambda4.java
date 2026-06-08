package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.wmshell.BubblesManager;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ NotificationEntry f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BubblesManager) obj).onUserChangedBubble(this.f$0, !r1.isBubble());
    }
}
