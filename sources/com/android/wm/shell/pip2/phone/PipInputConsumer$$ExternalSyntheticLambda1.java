package com.android.wm.shell.pip2.phone;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipInputConsumer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipInputConsumer f$0;

    public /* synthetic */ PipInputConsumer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipInputConsumer pipInputConsumer = this.f$0;
        switch (i) {
            case 0:
                PipTouchHandler$$ExternalSyntheticLambda9 pipTouchHandler$$ExternalSyntheticLambda9 = pipInputConsumer.mRegistrationListener;
                if (pipTouchHandler$$ExternalSyntheticLambda9 != null) {
                    boolean z = pipInputConsumer.mInputEventReceiver != null;
                    PipTouchHandler pipTouchHandler = pipTouchHandler$$ExternalSyntheticLambda9.f$0;
                    if (!z) {
                        pipTouchHandler.mAccessibilityManager.setPictureInPictureActionReplacingConnection(null);
                    }
                    if (!z && pipTouchHandler.mTouchState.mIsUserInteracting) {
                        pipTouchHandler.mPipDismissTargetHandler.cleanUpDismissTarget();
                        break;
                    }
                }
                break;
            default:
                PipTouchHandler$$ExternalSyntheticLambda9 pipTouchHandler$$ExternalSyntheticLambda92 = pipInputConsumer.mRegistrationListener;
                if (pipTouchHandler$$ExternalSyntheticLambda92 != null) {
                    PipTouchHandler pipTouchHandler2 = pipTouchHandler$$ExternalSyntheticLambda92.f$0;
                    pipTouchHandler2.mAccessibilityManager.setPictureInPictureActionReplacingConnection(null);
                    if (pipTouchHandler2.mTouchState.mIsUserInteracting) {
                        pipTouchHandler2.mPipDismissTargetHandler.cleanUpDismissTarget();
                    }
                }
                break;
        }
    }
}
