package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerStatusBarViewBinder {
    public ConnectedDisplaysStatusBarNotificationIconViewStore.Factory connectedDisplaysViewStoreFactory;
    public StatusBarNotificationIconViewStore defaultDisplayViewStore;
    public StatusBarIconViewBindingFailureTracker failureTracker;
    public PerDisplayRepository perDisplaySubcomponentRepository;
    public NotificationIconContainerStatusBarViewModel viewModel;

    public final RepeatWhenAttachedKt$repeatWhenAttached$1 bindWhileAttached(NotificationIconContainer notificationIconContainer, int i) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "NICStatusBar#bindWhileAttached");
        }
        try {
            return RepeatWhenAttachedKt.repeatWhenAttached$default(notificationIconContainer, null, new NotificationIconContainerStatusBarViewBinder$bindWhileAttached$1$1(i, this, notificationIconContainer, null), 3);
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
