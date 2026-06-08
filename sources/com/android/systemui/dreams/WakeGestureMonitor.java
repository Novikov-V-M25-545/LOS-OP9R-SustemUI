package com.android.systemui.dreams;

import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WakeGestureMonitor {
    public final AmbientDisplayConfiguration ambientDisplayConfiguration;
    public final AsyncSensorManager asyncSensorManager;
    public final Lazy pickupSensor$delegate;
    public final SecureSettings secureSettings;
    public final Flow wakeUpDetected;

    public WakeGestureMonitor(AmbientDisplayConfiguration ambientDisplayConfiguration, AsyncSensorManager asyncSensorManager, CoroutineContext coroutineContext, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor) {
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.asyncSensorManager = asyncSensorManager;
        this.secureSettings = secureSettings;
        WakeGestureMonitor$$ExternalSyntheticLambda0 wakeGestureMonitor$$ExternalSyntheticLambda0 = new WakeGestureMonitor$$ExternalSyntheticLambda0();
        wakeGestureMonitor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pickupSensor$delegate = LazyKt__LazyJVMKt.lazy(wakeGestureMonitor$$ExternalSyntheticLambda0);
        this.wakeUpDetected = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.selectedUser, new WakeGestureMonitor$pickupGestureEnabled$1(this, null)), new WakeGestureMonitor$wakeUpDetected$1(this, null)), coroutineContext);
    }
}
