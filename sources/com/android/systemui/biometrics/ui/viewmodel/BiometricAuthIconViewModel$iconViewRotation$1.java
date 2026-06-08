package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.display.shared.model.DisplayRotation;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$iconViewRotation$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconViewRotation$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        BiometricAuthIconViewModel$iconViewRotation$1 biometricAuthIconViewModel$iconViewRotation$1 = new BiometricAuthIconViewModel$iconViewRotation$1(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconViewRotation$1.I$0 = iIntValue;
        biometricAuthIconViewModel$iconViewRotation$1.L$0 = (DisplayRotation) obj2;
        return biometricAuthIconViewModel$iconViewRotation$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iOrdinal;
        int i = this.I$0;
        DisplayRotation displayRotation = (DisplayRotation) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        float f = 0.0f;
        if (this.this$0.assetsReusedAcrossRotations.contains(Integer.valueOf(i)) && (iOrdinal = displayRotation.ordinal()) != 0) {
            if (iOrdinal == 1) {
                f = 270.0f;
            } else if (iOrdinal == 2) {
                f = 180.0f;
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f = 90.0f;
            }
        }
        return new Float(f);
    }
}
