package com.android.systemui.power.domain.interactor;

import android.os.SystemClock;
import com.android.keyguard.UserActivityNotifier;
import com.android.keyguard.UserActivityNotifier$notifyUserActivity$1;
import com.android.systemui.camera.CameraGestureHelper;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.phone.ScreenOffAnimation;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerInteractor {
    public static final PowerInteractor$$ExternalSyntheticLambda0 checkEquivalentUnlessEmitDuplicatesUnderTest = new PowerInteractor$$ExternalSyntheticLambda0();
    public final Provider cameraGestureHelper;
    public final StateFlow detailedWakefulness;
    public final ReadonlyStateFlow dozeScreenState;
    public final FalsingCollector falsingCollector;
    public final PowerInteractor$special$$inlined$map$1 isAsleep;
    public final DistinctFlowImpl isAwake;
    public final StateFlow isInteractive;
    public final PowerRepositoryImpl repository;
    public final ScreenOffAnimationController screenOffAnimationController;
    public final StateFlow screenPowerState;
    public final StatusBarStateController statusBarStateController;

    public PowerInteractor(PowerRepositoryImpl powerRepositoryImpl, FalsingCollector falsingCollector, ScreenOffAnimationController screenOffAnimationController, StatusBarStateController statusBarStateController, dagger.internal.Provider provider) {
        this.repository = powerRepositoryImpl;
        this.falsingCollector = falsingCollector;
        this.screenOffAnimationController = screenOffAnimationController;
        this.statusBarStateController = statusBarStateController;
        this.cameraGestureHelper = provider;
        this.isInteractive = powerRepositoryImpl.isInteractive;
        ReadonlyStateFlow readonlyStateFlow = powerRepositoryImpl.wakefulness;
        this.detailedWakefulness = readonlyStateFlow;
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$1 = new PowerInteractor$special$$inlined$map$1(0);
        powerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        DistinctFlowImpl distinctFlowImplDistinctUntilChanged = FlowKt.distinctUntilChanged(powerInteractor$special$$inlined$map$1, checkEquivalentUnlessEmitDuplicatesUnderTest);
        this.isAwake = distinctFlowImplDistinctUntilChanged;
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$12 = new PowerInteractor$special$$inlined$map$1(1);
        powerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = distinctFlowImplDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.isAsleep = powerInteractor$special$$inlined$map$12;
        this.screenPowerState = powerRepositoryImpl.screenPowerState;
        this.dozeScreenState = new ReadonlyStateFlow(powerRepositoryImpl.dozeScreenState);
    }

    public static void onUserTouch$default(PowerInteractor powerInteractor) {
        PowerRepositoryImpl powerRepositoryImpl = powerInteractor.repository;
        UserActivityNotifier userActivityNotifier = powerRepositoryImpl.userActivityNotifier;
        ((SystemClockImpl) powerRepositoryImpl.systemClock).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        Executor executor = userActivityNotifier.uiBgExecutor;
        UserActivityNotifier$notifyUserActivity$1 userActivityNotifier$notifyUserActivity$1 = new UserActivityNotifier$notifyUserActivity$1();
        userActivityNotifier$notifyUserActivity$1.this$0 = userActivityNotifier;
        userActivityNotifier$notifyUserActivity$1.$timeOfActivity = jUptimeMillis;
        userActivityNotifier$notifyUserActivity$1.$event = 2;
        VarHandle.storeStoreFence();
        executor.execute(userActivityNotifier$notifyUserActivity$1);
    }

    public final boolean isPowerButtonGestureSuppressed() {
        CameraGestureHelper cameraGestureHelper = (CameraGestureHelper) this.cameraGestureHelper.get();
        return (cameraGestureHelper == null || cameraGestureHelper.canCameraGestureBeLaunched(this.statusBarStateController.getState())) ? false : true;
    }

    public final void wakeUpForFullScreenIntent() {
        PowerRepositoryImpl powerRepositoryImpl = this.repository;
        if (((WakefulnessModel) powerRepositoryImpl.wakefulness.$$delegate_0.getValue()).isAsleep() || this.statusBarStateController.isDozing()) {
            powerRepositoryImpl.wakeUp(2, "full_screen_intent");
        }
    }

    public final void wakeUpIfDozing(int i, String str) {
        if (this.statusBarStateController.isDozing()) {
            List list = this.screenOffAnimationController.animations;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ScreenOffAnimation) it.next()).isAnimationPlaying()) {
                        return;
                    }
                }
            }
            this.repository.wakeUp(i, str);
            this.falsingCollector.onScreenOnFromTouch();
        }
    }
}
