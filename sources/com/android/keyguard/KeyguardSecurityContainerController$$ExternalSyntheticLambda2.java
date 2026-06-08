package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda2 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                KeyguardSecurityContainerController keyguardSecurityContainerController = (KeyguardSecurityContainerController) obj;
                keyguardInputViewController.onResume(2);
                KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = keyguardSecurityContainerController.mSecurityViewFlipperController;
                int iIndexOfChild = ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).indexOfChild(keyguardInputViewController.mView);
                if (iIndexOfChild != -1) {
                    ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).setDisplayedChild(iIndexOfChild);
                }
                keyguardSecurityContainerController.configureMode();
                KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = keyguardSecurityContainerController.mKeyguardSecurityCallback;
                boolean zNeedsInput = keyguardInputViewController.needsInput();
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((StatusBarKeyguardViewManager) anonymousClass3.this$0.mViewMediatorCallback.this$0.mKeyguardViewControllerLazy.get()).mNotificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.keyguardNeedsInput = zNeedsInput;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                break;
            default:
                Runnable runnable = (Runnable) obj;
                if (!keyguardInputViewController.startDisappearAnimation(runnable) && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
