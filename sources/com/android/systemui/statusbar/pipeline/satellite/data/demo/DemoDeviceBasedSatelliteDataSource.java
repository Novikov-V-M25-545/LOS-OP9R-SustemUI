package com.android.systemui.statusbar.pipeline.satellite.data.demo;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoDeviceBasedSatelliteDataSource {
    public static final DemoSatelliteEvent DEFAULT_VALUE = new DemoSatelliteEvent(SatelliteConnectionState.Unknown, 0);
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 _satelliteCommands;
    public final ReadonlyStateFlow satelliteEvents;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DemoSatelliteEvent {
        public final SatelliteConnectionState connectionState;
        public final int signalStrength;

        public DemoSatelliteEvent(SatelliteConnectionState satelliteConnectionState, int i) {
            this.connectionState = satelliteConnectionState;
            this.signalStrength = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DemoSatelliteEvent)) {
                return false;
            }
            DemoSatelliteEvent demoSatelliteEvent = (DemoSatelliteEvent) obj;
            return this.connectionState == demoSatelliteEvent.connectionState && this.signalStrength == demoSatelliteEvent.signalStrength;
        }

        public final int hashCode() {
            return Integer.hashCode(this.signalStrength) + (this.connectionState.hashCode() * 31);
        }

        public final String toString() {
            return "DemoSatelliteEvent(connectionState=" + this.connectionState + ", signalStrength=" + this.signalStrength + ")";
        }
    }

    public DemoDeviceBasedSatelliteDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand();
        DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1 demoDeviceBasedSatelliteDataSource$special$$inlined$map$1 = new DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1();
        demoDeviceBasedSatelliteDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoDeviceBasedSatelliteDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(demoDeviceBasedSatelliteDataSource$special$$inlined$map$1);
        this._satelliteCommands = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        this.satelliteEvents = FlowKt.stateIn(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), DEFAULT_VALUE);
    }
}
