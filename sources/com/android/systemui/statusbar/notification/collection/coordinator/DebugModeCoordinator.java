package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Build;
import android.util.Log;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.provider.DebugModeFilterProvider;
import com.android.systemui.statusbar.notification.collection.provider.DebugModeFilterProvider$$ExternalSyntheticLambda0;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugModeCoordinator implements Coordinator {
    public DebugModeFilterProvider debugModeFilterProvider;
    public DebugModeCoordinator$filter$1 filter;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.DebugModeCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DebugModeCoordinator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            invalidateList(null);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.filter);
        DebugModeFilterProvider debugModeFilterProvider = this.debugModeFilterProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ListenerSet listenerSet = debugModeFilterProvider.listeners;
        Assert.isMainThread();
        if (Build.isDebuggable()) {
            boolean zIsEmpty = listenerSet.listeners.isEmpty();
            listenerSet.addIfAbsent(anonymousClass1);
            if (zIsEmpty) {
                CommandRegistry commandRegistry = debugModeFilterProvider.commandRegistry;
                DebugModeFilterProvider$$ExternalSyntheticLambda0 debugModeFilterProvider$$ExternalSyntheticLambda0 = new DebugModeFilterProvider$$ExternalSyntheticLambda0();
                debugModeFilterProvider$$ExternalSyntheticLambda0.f$0 = debugModeFilterProvider;
                VarHandle.storeStoreFence();
                commandRegistry.registerCommand("notif-filter", debugModeFilterProvider$$ExternalSyntheticLambda0);
                Log.d("DebugModeFilterProvider", "Registered notif-filter command");
            }
        }
    }
}
