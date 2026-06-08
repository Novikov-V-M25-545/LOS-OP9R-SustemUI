package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.PromptSize;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptViewModel$isIndicatorMessageVisible$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PromptViewModel$isIndicatorMessageVisible$1 promptViewModel$isIndicatorMessageVisible$1 = new PromptViewModel$isIndicatorMessageVisible$1(4, (Continuation) obj4);
        promptViewModel$isIndicatorMessageVisible$1.L$0 = (PromptSize) obj;
        promptViewModel$isIndicatorMessageVisible$1.L$1 = (PromptMessage) obj3;
        return promptViewModel$isIndicatorMessageVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            com.android.systemui.biometrics.ui.PromptSize r0 = (com.android.systemui.biometrics.ui.PromptSize) r0
            java.lang.Object r1 = r3.L$1
            com.android.systemui.biometrics.ui.viewmodel.PromptMessage r1 = (com.android.systemui.biometrics.ui.viewmodel.PromptMessage) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r3.label
            if (r3 != 0) goto L3c
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r3 = com.android.systemui.biometrics.ui.PromptSizeKt.isMedium(r0)
            if (r3 == 0) goto L36
            r1.getClass()
            boolean r3 = r1 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptMessage.Error
            if (r3 == 0) goto L23
            com.android.systemui.biometrics.ui.viewmodel.PromptMessage$Error r1 = (com.android.systemui.biometrics.ui.viewmodel.PromptMessage.Error) r1
            java.lang.String r3 = r1.errorMessage
            goto L2e
        L23:
            boolean r3 = r1 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptMessage.Help
            if (r3 == 0) goto L2c
            com.android.systemui.biometrics.ui.viewmodel.PromptMessage$Help r1 = (com.android.systemui.biometrics.ui.viewmodel.PromptMessage.Help) r1
            java.lang.String r3 = r1.helpMessage
            goto L2e
        L2c:
            java.lang.String r3 = ""
        L2e:
            boolean r3 = kotlin.text.StringsKt.isBlank(r3)
            if (r3 != 0) goto L36
            r3 = 1
            goto L37
        L36:
            r3 = 0
        L37:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L3c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isIndicatorMessageVisible$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
