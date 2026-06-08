package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.SideFpsOverlayViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SideFpsOverlayViewModel$overlayViewProperties$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        SideFpsOverlayViewModel$overlayViewProperties$1 sideFpsOverlayViewModel$overlayViewProperties$1 = new SideFpsOverlayViewModel$overlayViewProperties$1(3, (Continuation) obj3);
        sideFpsOverlayViewModel$overlayViewProperties$1.I$0 = iIntValue;
        sideFpsOverlayViewModel$overlayViewProperties$1.F$0 = fFloatValue;
        return sideFpsOverlayViewModel$overlayViewProperties$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        float f = this.F$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SideFpsOverlayViewModel.OverlayViewProperties overlayViewProperties = new SideFpsOverlayViewModel.OverlayViewProperties();
        overlayViewProperties.indicatorAsset = i;
        overlayViewProperties.overlayViewRotation = f;
        VarHandle.storeStoreFence();
        return overlayViewProperties;
    }
}
