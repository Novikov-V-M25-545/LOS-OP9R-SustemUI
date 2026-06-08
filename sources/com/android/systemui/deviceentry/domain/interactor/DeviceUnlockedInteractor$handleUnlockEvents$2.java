package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockSource;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor$handleUnlockEvents$2 implements FlowCollector {
    public /* synthetic */ DeviceUnlockedInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        DeviceUnlockSource deviceUnlockSource = (DeviceUnlockSource) obj;
        Log.d("DeviceUnlockedInteractor", "unlocking due to \"" + deviceUnlockSource + "\"");
        StateFlowImpl stateFlowImpl = this.this$0.repository.deviceUnlockStatus;
        DeviceUnlockStatus deviceUnlockStatus = new DeviceUnlockStatus(true, deviceUnlockSource);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, deviceUnlockStatus);
        return Unit.INSTANCE;
    }
}
