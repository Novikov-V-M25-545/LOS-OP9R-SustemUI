package com.android.systemui.telephony.data.repository;

import android.content.Context;
import android.telecom.TelecomManager;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TelephonyRepositoryImpl {
    public final CoroutineDispatcher backgroundDispatcher;
    public final Flow callState;
    public final boolean hasTelephonyRadio;
    public final ReadonlyStateFlow isInCall;
    public final TelephonyListenerManager manager;
    public final TelecomManager telecomManager;

    public TelephonyRepositoryImpl(CoroutineScope coroutineScope, Context context, CoroutineDispatcher coroutineDispatcher, TelephonyListenerManager telephonyListenerManager, TelecomManager telecomManager) {
        Flow flowFlowOf;
        this.backgroundDispatcher = coroutineDispatcher;
        this.manager = telephonyListenerManager;
        this.telecomManager = telecomManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new TelephonyRepositoryImpl$callState$1(this, null));
        this.callState = flowConflatedCallbackFlow;
        if (telecomManager == null) {
            flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        } else {
            TelephonyRepositoryImpl$special$$inlined$map$1 telephonyRepositoryImpl$special$$inlined$map$1 = new TelephonyRepositoryImpl$special$$inlined$map$1();
            telephonyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
            telephonyRepositoryImpl$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = telephonyRepositoryImpl$special$$inlined$map$1;
        }
        this.isInCall = FlowKt.stateIn(flowFlowOf, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.hasTelephonyRadio = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }
}
