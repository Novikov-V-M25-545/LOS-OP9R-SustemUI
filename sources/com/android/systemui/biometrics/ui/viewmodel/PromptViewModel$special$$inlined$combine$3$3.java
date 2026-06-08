package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$combine$3$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptViewModel$special$$inlined$combine$3$3(PromptViewModel promptViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$special$$inlined$combine$3$3 promptViewModel$special$$inlined$combine$3$3 = new PromptViewModel$special$$inlined$combine$3$3(this.this$0, (Continuation) obj3);
        promptViewModel$special$$inlined$combine$3$3.L$0 = (FlowCollector) obj;
        promptViewModel$special$$inlined$combine$3$3.L$1 = (Object[]) obj2;
        return promptViewModel$special$$inlined$combine$3$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r12.L$1
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r12.label
            r4 = 1
            if (r3 == 0) goto L1e
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8d
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = 0
            r3 = r1[r13]
            r5 = r1[r4]
            r6 = 2
            r7 = r1[r6]
            r8 = 3
            r9 = r1[r8]
            r10 = 4
            r10 = r1[r10]
            r11 = 5
            r1 = r1[r11]
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.android.systemui.biometrics.shared.model.BiometricModalities r10 = (com.android.systemui.biometrics.shared.model.BiometricModalities) r10
            com.android.systemui.biometrics.ui.PromptPosition r9 = (com.android.systemui.biometrics.ui.PromptPosition) r9
            com.android.systemui.biometrics.ui.PromptSize r7 = (com.android.systemui.biometrics.ui.PromptSize) r7
            com.android.systemui.biometrics.shared.model.PromptKind r5 = (com.android.systemui.biometrics.shared.model.PromptKind) r5
            android.graphics.Rect r3 = (android.graphics.Rect) r3
            int r3 = r9.ordinal()
            if (r3 == 0) goto L77
            if (r3 == r4) goto L67
            if (r3 == r6) goto L5d
            if (r3 != r8) goto L57
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r12.this$0
            int r1 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.access$getHorizontalPadding(r3, r7, r10, r1)
            r3 = r13
        L55:
            r5 = r3
            goto L7a
        L57:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        L5d:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r12.this$0
            int r1 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.access$getHorizontalPadding(r3, r7, r10, r1)
            r3 = r13
            r5 = r1
            r1 = r3
            goto L7a
        L67:
            boolean r1 = r5.isOnePaneNoSensorLandscapeBiometric()
            if (r1 == 0) goto L6f
            r1 = r13
            goto L73
        L6f:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r1 = r12.this$0
            int r1 = r1.mediumTopGuidelinePadding
        L73:
            r5 = r13
            r3 = r1
            r1 = r5
            goto L7a
        L77:
            r1 = r13
            r3 = r1
            goto L55
        L7a:
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r1, r3, r5, r13)
            r13 = 0
            r12.L$0 = r13
            r12.L$1 = r13
            r12.label = r4
            java.lang.Object r12 = r0.emit(r6, r12)
            if (r12 != r2) goto L8d
            return r2
        L8d:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$3$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
