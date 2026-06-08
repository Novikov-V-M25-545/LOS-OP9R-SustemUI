package com.android.systemui.display.data.repository;

import android.R;
import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceStateRepositoryImpl {
    public final Context context;
    public final DeviceStateManager deviceStateManager;
    public final ReadonlyStateFlow state;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IdsPerDeviceState {
        public DeviceStateRepository$DeviceState deviceState;
        public Set ids;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IdsPerDeviceState)) {
                return false;
            }
            IdsPerDeviceState idsPerDeviceState = (IdsPerDeviceState) obj;
            return Intrinsics.areEqual(this.ids, idsPerDeviceState.ids) && this.deviceState == idsPerDeviceState.deviceState;
        }

        public final int hashCode() {
            return this.deviceState.hashCode() + (this.ids.hashCode() * 31);
        }

        public final String toString() {
            return "IdsPerDeviceState(ids=" + this.ids + ", deviceState=" + this.deviceState + ")";
        }
    }

    public DeviceStateRepositoryImpl(Context context, DeviceStateManager deviceStateManager, CoroutineScope coroutineScope, Executor executor) {
        this.context = context;
        this.deviceStateManager = deviceStateManager;
        this.state = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new DeviceStateRepositoryImpl$state$1(this, executor, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), DeviceStateRepository$DeviceState.UNKNOWN);
        List<Pair> listAsList = Arrays.asList(new Pair(Integer.valueOf(R.array.config_healthConnectRestoreKnownSigners), DeviceStateRepository$DeviceState.FOLDED), new Pair(Integer.valueOf(R.array.config_localPrivateDisplayPorts), DeviceStateRepository$DeviceState.HALF_FOLDED), new Pair(Integer.valueOf(R.array.config_requestVibrationParamsForUsages), DeviceStateRepository$DeviceState.UNFOLDED), new Pair(Integer.valueOf(R.array.config_roundedCornerTopRadiusArray), DeviceStateRepository$DeviceState.REAR_DISPLAY), new Pair(Integer.valueOf(R.array.config_defaultImperceptibleKillingExemptionPkgs), DeviceStateRepository$DeviceState.CONCURRENT_DISPLAY));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList, 10));
        for (Pair pair : listAsList) {
            Set set = ArraysKt.toSet(this.context.getResources().getIntArray(((Number) pair.getFirst()).intValue()));
            DeviceStateRepository$DeviceState deviceStateRepository$DeviceState = (DeviceStateRepository$DeviceState) pair.getSecond();
            IdsPerDeviceState idsPerDeviceState = new IdsPerDeviceState();
            idsPerDeviceState.ids = set;
            idsPerDeviceState.deviceState = deviceStateRepository$DeviceState;
            VarHandle.storeStoreFence();
            arrayList.add(idsPerDeviceState);
        }
    }
}
