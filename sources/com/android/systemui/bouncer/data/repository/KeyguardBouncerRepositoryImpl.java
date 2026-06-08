package com.android.systemui.bouncer.data.repository;

import android.os.Build;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBouncerRepositoryImpl {
    public final StateFlowImpl _alternateBouncerVisible;
    public final StateFlowImpl _isBackButtonEnabled;
    public final StateFlowImpl _keyguardAuthenticatedBiometrics;
    public final SharedFlowImpl _keyguardAuthenticatedPrimaryAuth;
    public final StateFlowImpl _keyguardPosition;
    public final StateFlowImpl _lastShownSecurityMode;
    public final StateFlowImpl _panelExpansionAmount;
    public final StateFlowImpl _primaryBouncerScrimmed;
    public final StateFlowImpl _primaryBouncerShow;
    public final StateFlowImpl _primaryBouncerShowingSoon;
    public final StateFlowImpl _primaryBouncerStartingToHide;
    public final StateFlowImpl _resourceUpdateRequests;
    public final StateFlowImpl _showMessage;
    public final SharedFlowImpl _userRequestedBouncerWhenAlreadyAuthenticated;
    public final ReadonlyStateFlow alternateBouncerVisible;
    public final SystemClock clock;
    public final ReadonlyStateFlow isBackButtonEnabled;
    public final ReadonlyStateFlow keyguardAuthenticatedBiometrics;
    public final SharedFlow keyguardAuthenticatedPrimaryAuth;
    public final ReadonlyStateFlow keyguardPosition;
    public final ReadonlyStateFlow lastShownSecurityMode;
    public final ReadonlyStateFlow panelExpansionAmount;
    public final ReadonlyStateFlow primaryBouncerScrimmed;
    public final ReadonlyStateFlow primaryBouncerShow;
    public final ReadonlyStateFlow primaryBouncerShowingSoon;
    public final SharedFlowImpl primaryBouncerStartingDisappearAnimation;
    public final ReadonlyStateFlow primaryBouncerStartingToHide;
    public final ReadonlyStateFlow resourceUpdateRequests;
    public final ReadonlyStateFlow showMessage;
    public final SharedFlow userRequestedBouncerWhenAlreadyAuthenticated;

    public KeyguardBouncerRepositoryImpl(SystemClock systemClock, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer) {
        this.clock = systemClock;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerShow = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.primaryBouncerShow = readonlyStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerShowingSoon = stateFlowImplMutableStateFlow2;
        ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        this.primaryBouncerShowingSoon = readonlyStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerStartingToHide = stateFlowImplMutableStateFlow3;
        ReadonlyStateFlow readonlyStateFlow3 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.primaryBouncerStartingToHide = readonlyStateFlow3;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 2, null, 4);
        this.primaryBouncerStartingDisappearAnimation = sharedFlowImplMutableSharedFlow$default;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerScrimmed = stateFlowImplMutableStateFlow4;
        ReadonlyStateFlow readonlyStateFlow4 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        this.primaryBouncerScrimmed = readonlyStateFlow4;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this._panelExpansionAmount = stateFlowImplMutableStateFlow5;
        ReadonlyStateFlow readonlyStateFlow5 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        this.panelExpansionAmount = readonlyStateFlow5;
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this._keyguardPosition = stateFlowImplMutableStateFlow6;
        ReadonlyStateFlow readonlyStateFlow6 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
        this.keyguardPosition = readonlyStateFlow6;
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._isBackButtonEnabled = stateFlowImplMutableStateFlow7;
        ReadonlyStateFlow readonlyStateFlow7 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow7);
        this.isBackButtonEnabled = readonlyStateFlow7;
        StateFlowImpl stateFlowImplMutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._keyguardAuthenticatedBiometrics = stateFlowImplMutableStateFlow8;
        this.keyguardAuthenticatedBiometrics = new ReadonlyStateFlow(stateFlowImplMutableStateFlow8);
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._keyguardAuthenticatedPrimaryAuth = sharedFlowImplMutableSharedFlow$default2;
        this.keyguardAuthenticatedPrimaryAuth = FlowExtKt.traceAs("keyguardAuthenticatedPrimaryAuth", new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default2));
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default3 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._userRequestedBouncerWhenAlreadyAuthenticated = sharedFlowImplMutableSharedFlow$default3;
        this.userRequestedBouncerWhenAlreadyAuthenticated = FlowExtKt.traceAs("userRequestedBouncerWhenAlreadyAuthenticated", new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default3));
        StateFlowImpl stateFlowImplMutableStateFlow9 = StateFlowKt.MutableStateFlow(null);
        this._showMessage = stateFlowImplMutableStateFlow9;
        ReadonlyStateFlow readonlyStateFlow8 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow9);
        this.showMessage = readonlyStateFlow8;
        StateFlowImpl stateFlowImplMutableStateFlow10 = StateFlowKt.MutableStateFlow(KeyguardSecurityModel.SecurityMode.Invalid);
        this._lastShownSecurityMode = stateFlowImplMutableStateFlow10;
        ReadonlyStateFlow readonlyStateFlow9 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow10);
        this.lastShownSecurityMode = readonlyStateFlow9;
        StateFlowImpl stateFlowImplMutableStateFlow11 = StateFlowKt.MutableStateFlow(bool);
        this._resourceUpdateRequests = stateFlowImplMutableStateFlow11;
        ReadonlyStateFlow readonlyStateFlow10 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow11);
        this.resourceUpdateRequests = readonlyStateFlow10;
        StateFlowImpl stateFlowImplMutableStateFlow12 = StateFlowKt.MutableStateFlow(bool);
        this._alternateBouncerVisible = stateFlowImplMutableStateFlow12;
        ReadonlyStateFlow readonlyStateFlow11 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow12);
        this.alternateBouncerVisible = readonlyStateFlow11;
        if (Build.IS_DEBUGGABLE) {
            FlowKt.launchIn(FlowKt.onEach(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow, tableLogBuffer, "", "PrimaryBouncerShow", false), new KeyguardBouncerRepositoryImpl$setUpLogging$1(2, null)), coroutineScope);
            int i = 0;
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow2, tableLogBuffer, "", "PrimaryBouncerShowingSoon", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow3, tableLogBuffer, "", "PrimaryBouncerStartingToHide", false), coroutineScope);
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1(i);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowImplMutableSharedFlow$default;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1, tableLogBuffer, "", "PrimaryBouncerStartingDisappearAnimation", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow4, tableLogBuffer, "", "PrimaryBouncerScrimmed", false), coroutineScope);
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(i);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow5;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2, tableLogBuffer, "PanelExpansionAmountMillis", -1), coroutineScope);
            FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(readonlyStateFlow6);
            int i2 = 1;
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1(i2);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12, tableLogBuffer, "KeyguardPosition", -1), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.filterNotNull(readonlyStateFlow7), tableLogBuffer, "", "IsBackButtonEnabled", false), coroutineScope);
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(i2);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow8;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22, tableLogBuffer, "", "ShowMessage", (String) null), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow10, tableLogBuffer, "", "ResourceUpdateRequests", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) readonlyStateFlow11, tableLogBuffer, "", "AlternateBouncerVisible", false), coroutineScope);
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(2);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23.$this_unsafeTransform$inlined = readonlyStateFlow9;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23, tableLogBuffer, "", "lastShownSecurityMode", (String) null), coroutineScope);
        }
    }

    public final boolean isPrimaryBouncerStartingDisappearAnimation() {
        List replayCache = this.primaryBouncerStartingDisappearAnimation.getReplayCache();
        return (replayCache.isEmpty() || CollectionsKt.last(replayCache) == null) ? false : true;
    }

    public final void setAlternateVisible(boolean z) {
        StateFlowImpl stateFlowImpl = this._alternateBouncerVisible;
        if (z && !((Boolean) stateFlowImpl.getValue()).booleanValue()) {
            ((SystemClockImpl) this.clock).getClass();
            android.os.SystemClock.uptimeMillis();
        }
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, stateFlowImpl, null);
    }
}
