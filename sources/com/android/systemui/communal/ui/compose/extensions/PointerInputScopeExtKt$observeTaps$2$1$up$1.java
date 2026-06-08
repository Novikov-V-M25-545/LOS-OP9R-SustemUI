package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PointerInputScopeExtKt$observeTaps$2$1$up$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ PointerEventPass $pass;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointerInputScopeExtKt$observeTaps$2$1$up$1(PointerEventPass pointerEventPass, Continuation continuation) {
        super(continuation);
        this.$pass = pointerEventPass;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PointerInputScopeExtKt$observeTaps$2$1$up$1 pointerInputScopeExtKt$observeTaps$2$1$up$1 = new PointerInputScopeExtKt$observeTaps$2$1$up$1(this.$pass, continuation);
        pointerInputScopeExtKt$observeTaps$2$1$up$1.L$0 = obj;
        return pointerInputScopeExtKt$observeTaps$2$1$up$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PointerInputScopeExtKt$observeTaps$2$1$up$1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        PointerEventPass pointerEventPass = this.$pass;
        this.L$0 = null;
        this.label = 1;
        Object objWaitForUpOrCancellation = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine, pointerEventPass, this);
        return objWaitForUpOrCancellation == coroutineSingletons ? coroutineSingletons : objWaitForUpOrCancellation;
    }
}
