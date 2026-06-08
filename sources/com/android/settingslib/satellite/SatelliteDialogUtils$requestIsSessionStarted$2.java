package com.android.settingslib.satellite;

import android.content.Context;
import android.telephony.satellite.SatelliteManager;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SatelliteDialogUtils$requestIsSessionStarted$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SatelliteDialogUtils$requestIsSessionStarted$2(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SatelliteDialogUtils$requestIsSessionStarted$2(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SatelliteDialogUtils$requestIsSessionStarted$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOn;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        if (((SatelliteManager) this.$context.getSystemService(SatelliteManager.class)) == null) {
            Log.w("SatelliteDialogUtils", "SatelliteManager is null");
            return Boolean.FALSE;
        }
        SatelliteManager satelliteManager = (SatelliteManager) this.$context.getSystemService(SatelliteManager.class);
        if (satelliteManager == null) {
            Log.w("SatelliteDialogUtils", "SatelliteManager is null");
            flowFlowOn = FlowKt.flowOf(Boolean.FALSE);
        } else {
            flowFlowOn = FlowKt.flowOn(FlowKt.callbackFlow(new SatelliteDialogUtils$getIsSessionStartedFlow$1(satelliteManager, null)), Dispatchers.Default);
        }
        Flow flowBuffer$default = FlowKt.buffer$default(flowFlowOn, -1, 2);
        this.L$0 = null;
        this.label = 1;
        Object objFirst = FlowKt.first(this, flowBuffer$default);
        return objFirst == coroutineSingletons ? coroutineSingletons : objFirst;
    }
}
