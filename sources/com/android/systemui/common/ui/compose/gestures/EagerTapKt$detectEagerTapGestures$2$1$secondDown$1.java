package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class EagerTapKt$detectEagerTapGestures$2$1$secondDown$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ PointerInputChange $upOrCancel;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EagerTapKt$detectEagerTapGestures$2$1$secondDown$1(PointerInputChange pointerInputChange, Continuation continuation) {
        super(continuation);
        this.$upOrCancel = pointerInputChange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EagerTapKt$detectEagerTapGestures$2$1$secondDown$1 eagerTapKt$detectEagerTapGestures$2$1$secondDown$1 = new EagerTapKt$detectEagerTapGestures$2$1$secondDown$1(this.$upOrCancel, continuation);
        eagerTapKt$detectEagerTapGestures$2$1$secondDown$1.L$0 = obj;
        return eagerTapKt$detectEagerTapGestures$2$1$secondDown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EagerTapKt$detectEagerTapGestures$2$1$secondDown$1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003f -> B:12:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 1
            if (r2 == 0) goto L1f
            if (r2 != r3) goto L17
            long r4 = r8.J$0
            java.lang.Object r2 = r8.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L42
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.ui.input.pointer.PointerInputChange r9 = r8.$upOrCancel
            long r4 = r9.uptimeMillis
            androidx.compose.ui.platform.ViewConfiguration r9 = r0.getViewConfiguration()
            r9.getClass()
            r6 = 40
            long r6 = r6 + r4
            r4 = r6
        L31:
            r8.L$0 = r0
            r9 = 0
            r8.L$1 = r9
            r8.J$0 = r4
            r8.label = r3
            r2 = 3
            java.lang.Object r9 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r9, r8, r2)
            if (r9 != r1) goto L42
            return r1
        L42:
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            long r6 = r9.uptimeMillis
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 < 0) goto L31
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2$1$secondDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
