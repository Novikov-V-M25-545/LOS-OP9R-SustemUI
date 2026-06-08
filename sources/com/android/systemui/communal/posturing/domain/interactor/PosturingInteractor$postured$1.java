package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.communal.posturing.shared.model.PosturedState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PosturingInteractor$postured$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PosturingInteractor$postured$1 posturingInteractor$postured$1 = new PosturingInteractor$postured$1(3, (Continuation) obj3);
        posturingInteractor$postured$1.L$0 = (PosturedState) obj;
        posturingInteractor$postured$1.L$1 = (PosturedState) obj2;
        return posturingInteractor$postured$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolValueOf;
        PosturedState posturedState = (PosturedState) this.L$0;
        PosturedState posturedState2 = (PosturedState) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PosturedState.Unknown unknown = PosturedState.Unknown.INSTANCE;
        Boolean boolValueOf2 = null;
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(posturedState2, unknown)) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(posturedState2.isStationary() && posturedState2.getInOrientation());
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            if (!Intrinsics.areEqual(posturedState, unknown)) {
                boolValueOf2 = Boolean.valueOf(posturedState.isStationary() && posturedState.getInOrientation());
            }
            if (boolValueOf2 != null) {
                zBooleanValue = boolValueOf2.booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
