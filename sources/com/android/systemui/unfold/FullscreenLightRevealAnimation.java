package com.android.systemui.unfold;

import com.android.systemui.util.concurrency.PendingTasksContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FullscreenLightRevealAnimation {
    void init();

    void onScreenTurningOn(PendingTasksContainer.AnonymousClass1 anonymousClass1);
}
