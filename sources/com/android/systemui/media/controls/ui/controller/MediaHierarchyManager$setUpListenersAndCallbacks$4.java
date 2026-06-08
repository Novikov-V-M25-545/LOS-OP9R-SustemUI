package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.WakefulnessLifecycle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$4 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        MediaHierarchyManager.access$setGoingToSleep(this.this$0, false);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        MediaHierarchyManager.access$setGoingToSleep(mediaHierarchyManager, false);
        if (!mediaHierarchyManager.fullyAwake) {
            mediaHierarchyManager.fullyAwake = true;
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, true, 2);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        MediaHierarchyManager.access$setGoingToSleep(mediaHierarchyManager, true);
        if (mediaHierarchyManager.fullyAwake) {
            mediaHierarchyManager.fullyAwake = false;
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        MediaHierarchyManager.access$setGoingToSleep(this.this$0, false);
    }
}
