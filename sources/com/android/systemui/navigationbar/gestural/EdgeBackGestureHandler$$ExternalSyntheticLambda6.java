package com.android.systemui.navigationbar.gestural;

import com.android.internal.policy.GestureNavigationSettingsObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GestureNavigationSettingsObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GestureNavigationSettingsObserver gestureNavigationSettingsObserver = this.f$0;
        switch (i) {
            case 0:
                gestureNavigationSettingsObserver.unregister();
                break;
            default:
                gestureNavigationSettingsObserver.register();
                break;
        }
    }
}
