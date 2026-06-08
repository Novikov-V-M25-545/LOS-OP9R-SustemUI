package com.android.systemui.statusbar.pipeline.battery.data.repository;

import android.content.Context;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryRepositoryImpl {
    public final ReadonlyStateFlow batteryIconStyle;
    public final ReadonlyStateFlow batteryState;
    public final ReadonlyStateFlow batteryTimeRemainingEstimate;
    public final BatteryController controller;
    public final SafeFlow estimate;
    public final ReadonlyStateFlow isBatteryDefenderEnabled;
    public final ReadonlyStateFlow isIncompatibleCharging;
    public final ReadonlyStateFlow isPluggedIn;
    public final ReadonlyStateFlow isPowerSaveEnabled;
    public final ReadonlyStateFlow isStateUnknown;
    public final ReadonlyStateFlow level;
    public final ReadonlyStateFlow showBatteryPercentMode;

    public BatteryRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BatteryController batteryController, TableLogBuffer tableLogBuffer) {
        this.controller = batteryController;
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.runningFold(FlowKt.callbackFlow(new BatteryRepositoryImpl$batteryState$1(this, null)), new BatteryCallbackState(127), new BatteryRepositoryImpl$batteryState$2(3, null)), coroutineDispatcher);
        BatteryCallbackState batteryCallbackState = new BatteryCallbackState(127);
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, startedLazily, batteryCallbackState);
        this.batteryState = readonlyStateFlowStateIn;
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$1 = new BatteryRepositoryImpl$special$$inlined$map$1(0);
        batteryRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$1);
        StateFlow stateFlow = readonlyStateFlowStateIn.$$delegate_0;
        this.isPluggedIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged, tableLogBuffer, "", "pluggedIn", ((BatteryCallbackState) stateFlow.getValue()).isPluggedIn), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((BatteryCallbackState) stateFlow.getValue()).isPluggedIn));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$12 = new BatteryRepositoryImpl$special$$inlined$map$1(1);
        batteryRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isPowerSaveEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$12), tableLogBuffer, "", "powerSave", ((BatteryCallbackState) stateFlow.getValue()).isPowerSaveEnabled), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((BatteryCallbackState) stateFlow.getValue()).isPowerSaveEnabled));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$13 = new BatteryRepositoryImpl$special$$inlined$map$1(2);
        batteryRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$13);
        ((BatteryCallbackState) stateFlow.getValue()).getClass();
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged2, tableLogBuffer, "", "extremePowerSave", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        ((BatteryCallbackState) stateFlow.getValue()).getClass();
        FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, Boolean.FALSE);
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$14 = new BatteryRepositoryImpl$special$$inlined$map$1(3);
        batteryRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isBatteryDefenderEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$14), tableLogBuffer, "", "defend", ((BatteryCallbackState) stateFlow.getValue()).isBatteryDefenderEnabled), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((BatteryCallbackState) stateFlow.getValue()).isBatteryDefenderEnabled));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$15 = new BatteryRepositoryImpl$special$$inlined$map$1(4);
        batteryRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isIncompatibleCharging = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$15), tableLogBuffer, "", "incompatibleCharging", ((BatteryCallbackState) stateFlow.getValue()).isIncompatibleCharging), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((BatteryCallbackState) stateFlow.getValue()).isIncompatibleCharging));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$16 = new BatteryRepositoryImpl$special$$inlined$map$1(5);
        batteryRepositoryImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.level = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$16), tableLogBuffer, "", "level", ((BatteryCallbackState) stateFlow.getValue()).level), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((BatteryCallbackState) stateFlow.getValue()).level);
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$17 = new BatteryRepositoryImpl$special$$inlined$map$1(6);
        batteryRepositoryImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isStateUnknown = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$17), tableLogBuffer, "", "unknown", ((BatteryCallbackState) stateFlow.getValue()).isStateUnknown), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((BatteryCallbackState) stateFlow.getValue()).isStateUnknown));
        this.batteryIconStyle = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new BatteryRepositoryImpl$batteryIconStyle$1(context, null))), coroutineDispatcher), coroutineScope, startedLazily, 0);
        this.showBatteryPercentMode = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.callbackFlow(new BatteryRepositoryImpl$showBatteryPercentMode$1(context, null)), coroutineDispatcher)), tableLogBuffer, "showPercentSetting", 0), coroutineScope, startedLazily, 0);
        SafeFlow safeFlowFlow = FlowKt.flow(new BatteryRepositoryImpl$estimate$1(this, null));
        this.estimate = safeFlowFlow;
        this.batteryTimeRemainingEstimate = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(safeFlowFlow, coroutineDispatcher)), tableLogBuffer, "", "timeRemainingEstimate", (String) null), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }
}
