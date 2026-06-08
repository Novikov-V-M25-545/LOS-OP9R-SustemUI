package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.ui.StateToValue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3 aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3 = new AodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3(3, (Continuation) obj3);
        aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return aodBurnInViewModel$movement$lambda$2$lambda$1$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float fFloatValue;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fFloatValue2 = ((Float) objArr[0]).floatValue();
            BurnInModel burnInModel = (BurnInModel) objArr[1];
            StateToValue stateToValue = (StateToValue) objArr[2];
            StateToValue stateToValue2 = (StateToValue) objArr[3];
            StateToValue stateToValue3 = (StateToValue) objArr[4];
            float fFloatValue3 = ((Float) objArr[5]).floatValue();
            StateToValue stateToValue4 = (StateToValue) objArr[6];
            StateToValue stateToValue5 = (StateToValue) objArr[7];
            if (stateToValue5.transitionState.isTransitioning()) {
                Float f = stateToValue5.value;
                fFloatValue = f != null ? f.floatValue() : 0.0f;
            } else if (stateToValue.transitionState.isTransitioning()) {
                Float f2 = stateToValue.value;
                fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) + burnInModel.translationY;
            } else {
                fFloatValue = fFloatValue2 + burnInModel.translationY + fFloatValue3;
            }
            if (stateToValue4.transitionState.isTransitioning()) {
                Float f3 = stateToValue4.value;
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                }
            } else {
                float f4 = burnInModel.translationX;
                Float f5 = stateToValue2.value;
                float fFloatValue4 = f4 + (f5 != null ? f5.floatValue() : 0.0f);
                Float f6 = stateToValue3.value;
                fFloatValue = (f6 != null ? f6.floatValue() : 0.0f) + fFloatValue4;
            }
            BurnInModel burnInModel2 = new BurnInModel((int) fFloatValue, (int) fFloatValue, burnInModel.scale, burnInModel.scaleClockOnly);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(burnInModel2, this) == coroutineSingletons) {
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
