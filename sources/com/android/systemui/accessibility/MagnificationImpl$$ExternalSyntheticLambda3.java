package com.android.systemui.accessibility;

import com.android.systemui.accessibility.MagnificationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ MagnificationImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((MagnificationImpl) this.f$0).toggleSettingsPanelVisibility(this.f$1);
                break;
            case 1:
                MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) this.f$0;
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) anonymousClass3.this$0.mWindowMagnificationControllerSupplier.get(this.f$1);
                if (windowMagnificationController != null && windowMagnificationController.isActivated()) {
                    windowMagnificationController.setEditMagnifierSizeMode(true);
                    break;
                }
                break;
            default:
                MagnificationImpl.AnonymousClass3 anonymousClass32 = (MagnificationImpl.AnonymousClass3) this.f$0;
                anonymousClass32.this$0.toggleSettingsPanelVisibility(this.f$1);
                break;
        }
    }
}
