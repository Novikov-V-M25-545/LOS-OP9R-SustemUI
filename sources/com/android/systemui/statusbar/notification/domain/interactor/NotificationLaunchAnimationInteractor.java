package com.android.systemui.statusbar.notification.domain.interactor;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.data.repository.NotificationLaunchAnimationRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationLaunchAnimationInteractor {
    public final NotificationLaunchAnimationRepository repository;

    public NotificationLaunchAnimationInteractor(NotificationLaunchAnimationRepository notificationLaunchAnimationRepository) {
        this.repository = notificationLaunchAnimationRepository;
    }

    public final void setIsLaunchAnimationRunning(boolean z) {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimationInteractor", "setIsLaunchAnimationRunning(running=" + z + ")");
        }
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.repository.isLaunchAnimationRunning, null);
    }
}
