package com.android.systemui.media.controls.ui.controller;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        MediaCarouselController mediaCarouselController = this.this$0;
        MediaScrollView mediaScrollView = mediaCarouselController.mediaCarousel;
        MediaCarouselControllerLogger mediaCarouselControllerLogger = mediaCarouselController.debugLogger;
        KeyguardUpdateMonitor keyguardUpdateMonitor = mediaCarouselController.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor.isUserInLockdown(i) || ((Boolean) ((SecureLockDeviceInteractor) mediaCarouselController.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue()) {
            LogBuffer logBuffer = mediaCarouselControllerLogger.buffer;
            logBuffer.commit(logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(1), null));
            mediaScrollView.setVisibility(8);
        } else if (keyguardUpdateMonitor.mUserManager.isUserUnlocked(i)) {
            LogBuffer logBuffer2 = mediaCarouselControllerLogger.buffer;
            logBuffer2.commit(logBuffer2.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(4), null));
            mediaScrollView.setVisibility(0);
        }
    }
}
