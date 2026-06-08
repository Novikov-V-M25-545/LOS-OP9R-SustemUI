package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DreamOverlayService.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayService.AnonymousClass1 anonymousClass1 = this.f$0;
        boolean z = this.f$1;
        DreamOverlayService dreamOverlayService = anonymousClass1.this$0;
        if (dreamOverlayService.mShadeExpanded == z) {
            return;
        }
        dreamOverlayService.mShadeExpanded = z;
        dreamOverlayService.updateLifecycleStateLocked();
        dreamOverlayService.updateGestureBlockingLocked();
    }
}
