package com.android.systemui.keyguard.ui.preview;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewRenderer$hideSmartspace$1 implements Runnable {
    public /* synthetic */ boolean $hide;
    public /* synthetic */ KeyguardPreviewRenderer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getClass();
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(!this.$hide, this.this$0.clockViewModel._showClock, null);
    }
}
