package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TextFeedbackInteractor$textFeedback$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$textFeedback$1(TextFeedbackInteractor textFeedbackInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = textFeedbackInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextFeedbackInteractor$textFeedback$1 textFeedbackInteractor$textFeedback$1 = new TextFeedbackInteractor$textFeedback$1(this.this$0, (Continuation) obj3);
        textFeedbackInteractor$textFeedback$1.L$0 = (FlowCollector) obj;
        textFeedbackInteractor$textFeedback$1.L$1 = (TextFeedbackRequestModel) obj2;
        return textFeedbackInteractor$textFeedback$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r0, r8) == r2) goto L17;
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
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r8.L$1
            com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel r1 = (com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r8.label
            com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel$NoFeedback r4 = com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel.NoFeedback.INSTANCE
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L27
            if (r3 == r6) goto L23
            if (r3 != r5) goto L1b
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4c
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L37
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.L$0 = r7
            r8.L$1 = r1
            r8.label = r6
            java.lang.Object r9 = r0.emit(r1, r8)
            if (r9 != r2) goto L37
            goto L4b
        L37:
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r9 != 0) goto L63
            long r0 = com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.CLEAR_DELAY
            r8.L$0 = r7
            r8.L$1 = r7
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r0, r8)
            if (r9 != r2) goto L4c
        L4b:
            return r2
        L4c:
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor r8 = r8.this$0
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository r8 = r8.repository
            kotlinx.coroutines.flow.StateFlowImpl r8 = r8._textFeedback
            r0 = -1
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r4, r9)
            r8.getClass()
            r8.updateState(r7, r0)
        L63:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$textFeedback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
