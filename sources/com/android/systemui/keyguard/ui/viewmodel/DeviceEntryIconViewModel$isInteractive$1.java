package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryIconViewModel$isInteractive$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        DeviceEntryIconViewModel$isInteractive$1 deviceEntryIconViewModel$isInteractive$1 = new DeviceEntryIconViewModel$isInteractive$1(3, (Continuation) obj3);
        deviceEntryIconViewModel$isInteractive$1.L$0 = (DeviceEntryIconView.IconType) obj;
        deviceEntryIconViewModel$isInteractive$1.Z$0 = zBooleanValue;
        return deviceEntryIconViewModel$isInteractive$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.L$0
            com.android.systemui.keyguard.ui.view.DeviceEntryIconView$IconType r0 = (com.android.systemui.keyguard.ui.view.DeviceEntryIconView.IconType) r0
            boolean r1 = r3.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r3.label
            if (r3 != 0) goto L30
            kotlin.ResultKt.throwOnFailure(r4)
            int r3 = r0.ordinal()
            r4 = 0
            r0 = 1
            if (r3 == 0) goto L28
            if (r3 == r0) goto L26
            r0 = 2
            if (r3 == r0) goto L2b
            r0 = 3
            if (r3 != r0) goto L20
            goto L2b
        L20:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L26:
            r4 = r0
            goto L2b
        L28:
            if (r1 == 0) goto L2b
            goto L26
        L2b:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            return r3
        L30:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$isInteractive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
