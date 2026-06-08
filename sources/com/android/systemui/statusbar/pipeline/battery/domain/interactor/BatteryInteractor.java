package com.android.systemui.statusbar.pipeline.battery.domain.interactor;

import com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryInteractor {
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 batteryAttributionType;
    public final ReadonlyStateFlow batteryIconStyle;
    public final ReadonlyStateFlow batteryTimeRemainingEstimate;
    public final ReadonlyStateFlow isBatteryDefenderEnabled;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isCharging;
    public final BatteryInteractor$special$$inlined$map$1 isCritical;
    public final BatteryInteractor$special$$inlined$map$1 isFull;
    public final ReadonlyStateFlow isPluggedIn;
    public final ReadonlyStateFlow isStateUnknown;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 level;
    public final ReadonlyStateFlow powerSave;
    public final ReadonlyStateFlow showPercentInsideIcon;
    public final ReadonlyStateFlow showPercentNextToIcon;

    public BatteryInteractor(BatteryRepositoryImpl batteryRepositoryImpl, CoroutineScope coroutineScope) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(batteryRepositoryImpl.isStateUnknown, batteryRepositoryImpl.level, new BatteryInteractor$level$1(3, null));
        this.level = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        int i = 0;
        BatteryInteractor$special$$inlined$map$1 batteryInteractor$special$$inlined$map$1 = new BatteryInteractor$special$$inlined$map$1(i);
        batteryInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.isFull = batteryInteractor$special$$inlined$map$1;
        ReadonlyStateFlow readonlyStateFlow = batteryRepositoryImpl.isPluggedIn;
        this.isPluggedIn = readonlyStateFlow;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(readonlyStateFlow, batteryRepositoryImpl.isIncompatibleCharging, new BatteryInteractor$isCharging$1(3, null));
        this.isCharging = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        int i2 = 1;
        BatteryInteractor$special$$inlined$map$1 batteryInteractor$special$$inlined$map$12 = new BatteryInteractor$special$$inlined$map$1(i2);
        batteryInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.isCritical = batteryInteractor$special$$inlined$map$12;
        ReadonlyStateFlow readonlyStateFlow2 = batteryRepositoryImpl.isStateUnknown;
        this.isStateUnknown = readonlyStateFlow2;
        ReadonlyStateFlow readonlyStateFlow3 = batteryRepositoryImpl.isBatteryDefenderEnabled;
        this.isBatteryDefenderEnabled = readonlyStateFlow3;
        ReadonlyStateFlow readonlyStateFlow4 = batteryRepositoryImpl.isPowerSaveEnabled;
        this.powerSave = readonlyStateFlow4;
        this.batteryIconStyle = batteryRepositoryImpl.batteryIconStyle;
        ReadonlyStateFlow readonlyStateFlow5 = batteryRepositoryImpl.showBatteryPercentMode;
        BatteryInteractor$special$$inlined$map$3 batteryInteractor$special$$inlined$map$3 = new BatteryInteractor$special$$inlined$map$3(i);
        batteryInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow5;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        this.showPercentInsideIcon = FlowKt.stateIn(batteryInteractor$special$$inlined$map$3, coroutineScope, startedLazily, bool);
        BatteryInteractor$special$$inlined$map$3 batteryInteractor$special$$inlined$map$32 = new BatteryInteractor$special$$inlined$map$3(i2);
        batteryInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlow5;
        VarHandle.storeStoreFence();
        this.showPercentNextToIcon = FlowKt.stateIn(batteryInteractor$special$$inlined$map$32, coroutineScope, startedLazily, bool);
        this.batteryAttributionType = FlowKt.combine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, readonlyStateFlow4, readonlyStateFlow3, readonlyStateFlow2, new BatteryInteractor$batteryAttributionType$1(5, null));
        this.batteryTimeRemainingEstimate = batteryRepositoryImpl.batteryTimeRemainingEstimate;
    }
}
