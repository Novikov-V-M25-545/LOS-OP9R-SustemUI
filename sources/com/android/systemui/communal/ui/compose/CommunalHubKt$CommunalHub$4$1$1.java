package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalHubKt$CommunalHub$4$1$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ BaseCommunalViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$CommunalHub$4$1$1(BaseCommunalViewModel baseCommunalViewModel, Continuation continuation) {
        super(continuation);
        this.$viewModel = baseCommunalViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalHubKt$CommunalHub$4$1$1 communalHubKt$CommunalHub$4$1$1 = new CommunalHubKt$CommunalHub$4$1$1(this.$viewModel, continuation);
        communalHubKt$CommunalHub$4$1$1.L$0 = obj;
        return communalHubKt$CommunalHub$4$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((CommunalHubKt$CommunalHub$4$1$1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r10 != r1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10 == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:23:0x0067). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L25
            if (r2 == r5) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r2 = r9.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L21:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L35
        L25:
            kotlin.ResultKt.throwOnFailure(r10)
        L28:
            r9.L$0 = r0
            r9.L$1 = r4
            r9.label = r5
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r4, r9, r3)
            if (r10 != r1) goto L35
            goto L66
        L35:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r2 = r9.$viewModel
            r2.onResetTouchState()
            boolean r10 = r10.isConsumed()
            if (r10 == 0) goto L58
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r10 = r9.$viewModel
            kotlinx.coroutines.flow.StateFlowImpl r10 = r10._isTouchConsumed
            java.lang.Object r2 = r10.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L53
            goto L58
        L53:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r10.updateState(r4, r2)
        L58:
            r9.L$0 = r0
            r9.L$1 = r4
            r9.label = r3
            androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            java.lang.Object r10 = r0.awaitPointerEvent(r10, r9)
            if (r10 != r1) goto L67
        L66:
            return r1
        L67:
            androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
            java.util.List r2 = r10.changes
            java.util.Iterator r2 = r2.iterator()
        L6f:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r2.next()
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = r6.isConsumed()
            if (r6 == 0) goto L6f
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r6 = r9.$viewModel
            kotlinx.coroutines.flow.StateFlowImpl r6 = r6._isTouchConsumed
            java.lang.Object r7 = r6.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L92
            goto L6f
        L92:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r6.updateState(r4, r7)
            goto L6f
        L98:
            java.util.List r10 = r10.changes
            int r2 = r10.size()
            r6 = 0
        L9f:
            if (r6 >= r2) goto Lb6
            java.lang.Object r7 = r10.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r7)
            if (r8 != 0) goto Lb3
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r7)
            if (r7 == 0) goto L58
        Lb3:
            int r6 = r6 + 1
            goto L9f
        Lb6:
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r10 = r9.$viewModel
            r10.onResetTouchState()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$4$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
