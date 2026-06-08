package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardRootViewModel$alphaOnShadeExpansion$1 extends SuspendLambda implements Function6 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    float F$2;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public KeyguardRootViewModel$alphaOnShadeExpansion$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        float fFloatValue = ((Number) obj4).floatValue();
        float fFloatValue2 = ((Number) obj5).floatValue();
        KeyguardRootViewModel$alphaOnShadeExpansion$1 keyguardRootViewModel$alphaOnShadeExpansion$1 = new KeyguardRootViewModel$alphaOnShadeExpansion$1((Continuation) obj6);
        keyguardRootViewModel$alphaOnShadeExpansion$1.L$0 = (FlowCollector) obj;
        keyguardRootViewModel$alphaOnShadeExpansion$1.Z$0 = zBooleanValue;
        keyguardRootViewModel$alphaOnShadeExpansion$1.Z$1 = zBooleanValue2;
        keyguardRootViewModel$alphaOnShadeExpansion$1.F$0 = fFloatValue;
        keyguardRootViewModel$alphaOnShadeExpansion$1.F$1 = fFloatValue2;
        return keyguardRootViewModel$alphaOnShadeExpansion$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        float f = this.F$0;
        float f2 = this.F$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z2 && !z) {
                float fConstrainedMap = 1.0f - MathUtils.constrainedMap(0.0f, 1.0f, 0.0f, 0.2f, Math.max(f, f2));
                Float f3 = new Float(fConstrainedMap);
                this.L$0 = null;
                this.Z$0 = z;
                this.Z$1 = z2;
                this.F$0 = f;
                this.F$1 = f2;
                this.F$2 = fConstrainedMap;
                this.label = 1;
                if (flowCollector.emit(f3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
