package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3(DeviceEntryIconViewModel deviceEntryIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = deviceEntryIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3 deviceEntryIconViewModel$special$$inlined$flatMapLatest$3 = new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return deviceEntryIconViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.this$0.iconType;
                DeviceEntryIconViewModel$special$$inlined$map$2 deviceEntryIconViewModel$special$$inlined$map$2 = new DeviceEntryIconViewModel$special$$inlined$map$2(i2);
                deviceEntryIconViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
                VarHandle.storeStoreFence();
                flowFlowOf = deviceEntryIconViewModel$special$$inlined$map$2;
            } else {
                flowFlowOf = FlowKt.flowOf(DeviceEntryIconView.AccessibilityHintType.NONE);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
