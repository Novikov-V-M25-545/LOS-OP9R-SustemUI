package com.android.systemui.bouncer.data.repository;

import android.R;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.telephony.euicc.EuiccManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.data.model.SimPukInputModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SimBouncerRepositoryImpl {
    public SimPukInputModel _simPukInputModel;
    public final ReadonlyStateFlow activeSubscriptionInfo;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow errorDialogMessage;
    public final ReadonlyStateFlow isLockedEsim;
    public final boolean isPukScreenAvailable;
    public final ReadonlyStateFlow isSimPukLocked;
    public final SimBouncerRepositoryImpl$special$$inlined$map$1 simBouncerModel;
    public final StateFlowImpl simVerificationErrorMessage;
    public final ReadonlyStateFlow subscriptionId;
    public final SubscriptionManagerProxyImpl subscriptionManager;

    public SimBouncerRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Resources resources, KeyguardUpdateMonitor keyguardUpdateMonitor, SubscriptionManagerProxyImpl subscriptionManagerProxyImpl, BroadcastDispatcher broadcastDispatcher, EuiccManager euiccManager) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.subscriptionManager = subscriptionManagerProxyImpl;
        this.isPukScreenAvailable = resources.getBoolean(R.bool.config_flexibleSplitRatios);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new SimBouncerRepositoryImpl$simBouncerModel$1(keyguardUpdateMonitor, null));
        SimBouncerRepositoryImpl$special$$inlined$map$1 simBouncerRepositoryImpl$special$$inlined$map$1 = new SimBouncerRepositoryImpl$special$$inlined$map$1();
        simBouncerRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        simBouncerRepositoryImpl$special$$inlined$map$1.this$0 = this;
        simBouncerRepositoryImpl$special$$inlined$map$1.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
        VarHandle.storeStoreFence();
        this.simBouncerModel = simBouncerRepositoryImpl$special$$inlined$map$1;
        int i = 0;
        SimBouncerRepositoryImpl$special$$inlined$map$2 simBouncerRepositoryImpl$special$$inlined$map$2 = new SimBouncerRepositoryImpl$special$$inlined$map$2(i);
        simBouncerRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = simBouncerRepositoryImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), -1);
        this.subscriptionId = readonlyStateFlowStateIn;
        SimBouncerRepositoryImpl$special$$inlined$map$3 simBouncerRepositoryImpl$special$$inlined$map$3 = new SimBouncerRepositoryImpl$special$$inlined$map$3(i);
        simBouncerRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        simBouncerRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$3, coroutineScope, startedEagerly, null);
        this.activeSubscriptionInfo = readonlyStateFlowStateIn2;
        int i2 = 1;
        SimBouncerRepositoryImpl$special$$inlined$map$3 simBouncerRepositoryImpl$special$$inlined$map$32 = new SimBouncerRepositoryImpl$special$$inlined$map$3(i2);
        simBouncerRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        simBouncerRepositoryImpl$special$$inlined$map$32.this$0 = euiccManager;
        VarHandle.storeStoreFence();
        this.isLockedEsim = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$32, coroutineScope, startedEagerly, null);
        SimBouncerRepositoryImpl$special$$inlined$map$2 simBouncerRepositoryImpl$special$$inlined$map$22 = new SimBouncerRepositoryImpl$special$$inlined$map$2(i2);
        simBouncerRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = simBouncerRepositoryImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.isSimPukLocked = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$22, coroutineScope, startedEagerly, Boolean.FALSE);
        IntentFilter intentFilter = new IntentFilter("com.android.keyguard.disable_esim");
        SimBouncerRepositoryImpl$$ExternalSyntheticLambda0 simBouncerRepositoryImpl$$ExternalSyntheticLambda0 = new SimBouncerRepositoryImpl$$ExternalSyntheticLambda0();
        simBouncerRepositoryImpl$$ExternalSyntheticLambda0.f$0 = resources;
        VarHandle.storeStoreFence();
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, null, simBouncerRepositoryImpl$$ExternalSyntheticLambda0, 14);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.simVerificationErrorMessage = stateFlowImplMutableStateFlow;
        this.errorDialogMessage = FlowKt.stateIn(FlowKt.merge(flowBroadcastFlow$default, stateFlowImplMutableStateFlow), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this._simPukInputModel = new SimPukInputModel(null, null);
    }

    public static void setSimPukUserInput$default(SimBouncerRepositoryImpl simBouncerRepositoryImpl, String str, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        simBouncerRepositoryImpl.getClass();
        simBouncerRepositoryImpl._simPukInputModel = new SimPukInputModel(str, null);
    }
}
