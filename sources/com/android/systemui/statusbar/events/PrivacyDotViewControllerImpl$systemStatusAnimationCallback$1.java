package com.android.systemui.statusbar.events;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 implements SystemStatusAnimationCallback {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final void onHidePersistentDot() {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, false, false, null, null, null, null, false, 0, 0, null, null, null, 65529));
        }
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final void onSystemStatusAnimationTransitionToPersistentDot(String str) {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, true, false, false, false, null, null, null, null, false, 0, 0, null, null, str, 32765));
        }
    }
}
