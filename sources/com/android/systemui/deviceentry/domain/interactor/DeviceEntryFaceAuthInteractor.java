package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.CoreStartable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface DeviceEntryFaceAuthInteractor extends CoreStartable {
    boolean canFaceAuthRun();

    Flow getAuthenticationStatus();

    boolean isAuthRunning();

    StateFlow isAuthenticated();

    Flow isBypassEnabled();

    StateFlow isCameraPrivacyInterfering();

    boolean isFaceAuthEnabledAndEnrolled();

    boolean isFaceAuthStrong();

    StateFlow isLockedOut();

    void onAccessibilityAction();

    void onDeviceLifted();

    void onNotificationPanelClicked();

    void onPrimaryBouncerUserInput();

    void onShadeExpansionStarted();

    void onSwipeUpOnBouncer();

    void onUdfpsSensorTouched();

    void onWalletLaunched();
}
