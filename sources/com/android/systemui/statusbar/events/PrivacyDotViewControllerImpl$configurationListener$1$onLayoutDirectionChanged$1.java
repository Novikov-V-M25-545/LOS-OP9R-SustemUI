package com.android.systemui.statusbar.events;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 implements Runnable {
    public /* synthetic */ boolean $isRtl;
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;
    public /* synthetic */ PrivacyDotViewControllerImpl$configurationListener$1 this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.setCornerVisibilities();
        PrivacyDotViewControllerImpl$configurationListener$1 privacyDotViewControllerImpl$configurationListener$1 = this.this$1;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        boolean z = this.$isRtl;
        synchronized (privacyDotViewControllerImpl$configurationListener$1) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, false, false, null, null, null, null, z, 0, 0, null, privacyDotViewControllerImpl.selectDesignatedCorner(privacyDotViewControllerImpl.nextViewState.rotation, z), null, 48127));
        }
    }
}
