package com.android.systemui.lowlight;

import android.os.UserHandle;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LowLightBehaviorCoreStartable$shouldTrackLowLight$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LowLightBehaviorCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightBehaviorCoreStartable$shouldTrackLowLight$1(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lowLightBehaviorCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LowLightBehaviorCoreStartable$shouldTrackLowLight$1 lowLightBehaviorCoreStartable$shouldTrackLowLight$1 = new LowLightBehaviorCoreStartable$shouldTrackLowLight$1(this.this$0, continuation);
        lowLightBehaviorCoreStartable$shouldTrackLowLight$1.Z$0 = ((Boolean) obj).booleanValue();
        return lowLightBehaviorCoreStartable$shouldTrackLowLight$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((LowLightBehaviorCoreStartable$shouldTrackLowLight$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable = this.this$0;
        return BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{lowLightBehaviorCoreStartable.isLowLight, ((Boolean) lowLightBehaviorCoreStartable.lowLightSettingsInteractor.settingsRepository.allowLowLightBehaviorWhenLocked$delegate.getValue()).booleanValue() ? BooleanFlowOperators.not(this.this$0.userLockedInteractor.isUserUnlocked(UserHandle.CURRENT)) : FlowKt.flowOf(Boolean.FALSE)}));
    }
}
