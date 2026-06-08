package com.android.systemui.dreams;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayService dreamOverlayService = this.f$0;
                Boolean bool = this.f$1;
                boolean z = DreamOverlayService.DEBUG;
                boolean zBooleanValue = bool.booleanValue();
                if (dreamOverlayService.mBouncerShowing != zBooleanValue) {
                    dreamOverlayService.mBouncerShowing = zBooleanValue;
                    dreamOverlayService.updateLifecycleStateLocked();
                    dreamOverlayService.updateGestureBlockingLocked();
                    break;
                }
                break;
            default:
                DreamOverlayService dreamOverlayService2 = this.f$0;
                Boolean bool2 = this.f$1;
                boolean z2 = DreamOverlayService.DEBUG;
                dreamOverlayService2.getClass();
                boolean zBooleanValue2 = bool2.booleanValue();
                if (dreamOverlayService2.mBiometricPromptShowing != zBooleanValue2) {
                    dreamOverlayService2.mBiometricPromptShowing = zBooleanValue2;
                    dreamOverlayService2.updateLifecycleStateLocked();
                    dreamOverlayService2.updateGestureBlockingLocked();
                    break;
                }
                break;
        }
    }
}
