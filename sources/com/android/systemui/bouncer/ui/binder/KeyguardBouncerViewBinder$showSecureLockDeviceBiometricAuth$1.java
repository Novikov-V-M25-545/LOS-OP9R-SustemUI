package com.android.systemui.bouncer.ui.binder;

import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.log.core.LogLevel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public /* synthetic */ BouncerLogger $bouncerLogger;
    public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
    public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
        keyguardSecurityContainerController.getClass();
        keyguardSecurityContainerController.showPrimarySecurityScreen();
        keyguardSecurityContainerController.setInitialMessage();
        keyguardSecurityContainerController.appear();
        keyguardSecurityContainerController.onResume(1);
        BouncerLogger bouncerLogger = this.$bouncerLogger;
        bouncerLogger.buffer.log("BouncerLog", LogLevel.DEBUG, "Binding BouncerMessageView", null);
        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
        KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
        BouncerMessageView bouncerMessageView = (BouncerMessageView) ((KeyguardInputView) keyguardInputViewController.mView).mBouncerMessageView;
        if (bouncerMessageView != null) {
            BouncerMessageViewBinder.bind(bouncerMessageView, bouncerMessageInteractor, factory, bouncerLogger);
        }
    }
}
