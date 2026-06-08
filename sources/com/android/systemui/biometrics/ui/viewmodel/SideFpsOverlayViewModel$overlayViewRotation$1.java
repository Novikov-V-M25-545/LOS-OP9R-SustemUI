package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.domain.model.SideFpsSensorLocation;
import com.android.systemui.display.shared.model.DisplayRotation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SideFpsOverlayViewModel$overlayViewRotation$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SideFpsOverlayViewModel$overlayViewRotation$1 sideFpsOverlayViewModel$overlayViewRotation$1 = new SideFpsOverlayViewModel$overlayViewRotation$1(3, (Continuation) obj3);
        sideFpsOverlayViewModel$overlayViewRotation$1.L$0 = (DisplayRotation) obj;
        sideFpsOverlayViewModel$overlayViewRotation$1.L$1 = (SideFpsSensorLocation) obj2;
        return sideFpsOverlayViewModel$overlayViewRotation$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisplayRotation displayRotation = (DisplayRotation) this.L$0;
        SideFpsSensorLocation sideFpsSensorLocation = (SideFpsSensorLocation) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = sideFpsSensorLocation.isSensorVerticalInDefaultOrientation;
        int iOrdinal = displayRotation.ordinal();
        float f = 180.0f;
        if (iOrdinal == 1 ? z : !(iOrdinal == 2 || (iOrdinal == 3 && z))) {
            f = 0.0f;
        }
        return new Float(f);
    }
}
