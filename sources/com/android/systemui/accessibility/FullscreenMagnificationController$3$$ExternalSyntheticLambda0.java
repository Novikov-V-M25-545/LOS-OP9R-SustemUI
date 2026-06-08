package com.android.systemui.accessibility;

import com.android.systemui.accessibility.FullscreenMagnificationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FullscreenMagnificationController$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenMagnificationController.AnonymousClass3 anonymousClass3 = (FullscreenMagnificationController.AnonymousClass3) this.f$0;
        switch (i) {
            case 0:
                if (anonymousClass3.this$0.getState() == 2) {
                    anonymousClass3.this$0.setState(3);
                }
                break;
            default:
                if (anonymousClass3.this$0.getState() == 1) {
                    anonymousClass3.this$0.cleanUpBorder();
                }
                break;
        }
    }
}
