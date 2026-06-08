package com.android.systemui.volume.dialog.sliders.domain.interactor;

import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogSlidersInteractor$sliders$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSlidersInteractor$sliders$3 volumeDialogSlidersInteractor$sliders$3 = new VolumeDialogSlidersInteractor$sliders$3(3, (Continuation) obj3);
        volumeDialogSlidersInteractor$sliders$3.L$0 = (LinkedHashSet) obj;
        volumeDialogSlidersInteractor$sliders$3.L$1 = (LinkedHashSet) obj2;
        return volumeDialogSlidersInteractor$sliders$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.L$0;
        LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        linkedHashSet.addAll(linkedHashSet2);
        return linkedHashSet;
    }
}
