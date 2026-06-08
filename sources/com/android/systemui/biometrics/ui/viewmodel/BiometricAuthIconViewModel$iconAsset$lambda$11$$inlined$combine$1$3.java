package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.util.kotlin.Sextuple;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3 biometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3 = new BiometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3(3, (Continuation) obj3);
        biometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return biometricAuthIconViewModel$iconAsset$lambda$11$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            Boolean bool = (Boolean) objArr[5];
            bool.booleanValue();
            Boolean bool2 = (Boolean) obj6;
            bool2.booleanValue();
            Boolean bool3 = (Boolean) obj5;
            bool3.booleanValue();
            Boolean bool4 = (Boolean) obj3;
            bool4.booleanValue();
            Sextuple sextuple = new Sextuple();
            sextuple.first = (DisplayRotation) obj2;
            sextuple.second = bool4;
            sextuple.third = (PromptAuthState) obj4;
            sextuple.fourth = bool3;
            sextuple.fifth = bool2;
            sextuple.sixth = bool;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(sextuple, this) == coroutineSingletons) {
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
