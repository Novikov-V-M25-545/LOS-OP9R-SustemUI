package com.android.systemui.dreams;

import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class WakeGestureMonitor$pickupGestureEnabled$1 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ WakeGestureMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WakeGestureMonitor$pickupGestureEnabled$1(WakeGestureMonitor wakeGestureMonitor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wakeGestureMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WakeGestureMonitor$pickupGestureEnabled$1 wakeGestureMonitor$pickupGestureEnabled$1 = new WakeGestureMonitor$pickupGestureEnabled$1(this.this$0, continuation);
        wakeGestureMonitor$pickupGestureEnabled$1.I$0 = ((Number) obj).intValue();
        return wakeGestureMonitor$pickupGestureEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WakeGestureMonitor$pickupGestureEnabled$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WakeGestureMonitor wakeGestureMonitor = this.this$0;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(wakeGestureMonitor.secureSettings, i, "doze_pulse_on_pick_up"), new WakeGestureMonitor$isPickupEnabledForUser$$inlined$emitOnStart$1(2, null));
        WakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1 wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1 = new WakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1();
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.this$0 = wakeGestureMonitor;
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        return wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1;
    }
}
