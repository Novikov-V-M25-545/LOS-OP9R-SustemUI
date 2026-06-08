package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mActionPressListener$1;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mOnHeadsUpChangedListener$1 implements OnHeadsUpChangedListener {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpAnimatingAwayEnded(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1 anonymousClass1 = new HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1(1);
        anonymousClass1.this$0 = headsUpCoordinator;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        if (z) {
            return;
        }
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1 anonymousClass1 = new HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1(2);
        anonymousClass1.this$0 = headsUpCoordinator;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
