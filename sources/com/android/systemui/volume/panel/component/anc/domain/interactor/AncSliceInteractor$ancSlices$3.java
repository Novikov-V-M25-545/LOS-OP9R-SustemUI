package com.android.systemui.volume.panel.component.anc.domain.interactor;

import androidx.slice.Slice;
import com.android.systemui.volume.panel.component.anc.domain.model.AncSlices;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AncSliceInteractor$ancSlices$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AncSliceInteractor$ancSlices$3 ancSliceInteractor$ancSlices$3 = new AncSliceInteractor$ancSlices$3(3, (Continuation) obj3);
        ancSliceInteractor$ancSlices$3.L$0 = (Slice) obj;
        ancSliceInteractor$ancSlices$3.L$1 = (Slice) obj2;
        return ancSliceInteractor$ancSlices$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Slice slice = (Slice) this.L$0;
        Slice slice2 = (Slice) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (slice == null || slice2 == null) {
            return AncSlices.Unavailable.INSTANCE;
        }
        AncSlices.Ready ready = new AncSlices.Ready();
        ready.popupSlice = slice2;
        ready.buttonSlice = slice;
        VarHandle.storeStoreFence();
        return ready;
    }
}
