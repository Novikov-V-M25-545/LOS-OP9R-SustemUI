package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$glanceableHubAlpha$2 extends SuspendLambda implements Function6 {
    /* synthetic */ float F$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    public SharedNotificationContainerViewModel$glanceableHubAlpha$2(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        float fFloatValue = ((Number) obj5).floatValue();
        SharedNotificationContainerViewModel$glanceableHubAlpha$2 sharedNotificationContainerViewModel$glanceableHubAlpha$2 = new SharedNotificationContainerViewModel$glanceableHubAlpha$2((Continuation) obj6);
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$0 = zBooleanValue;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$1 = zBooleanValue2;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$2 = zBooleanValue3;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.F$0 = fFloatValue;
        return sharedNotificationContainerViewModel$glanceableHubAlpha$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r0.emit(r6, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r0.emit(r6, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (r0.emit(r6, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        return r5;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            boolean r1 = r10.Z$0
            boolean r2 = r10.Z$1
            boolean r3 = r10.Z$2
            float r4 = r10.F$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r10.label
            r7 = 3
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L28
            if (r6 == r9) goto L24
            if (r6 == r8) goto L24
            if (r6 != r7) goto L1c
            goto L24
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L24:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7f
        L28:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            if (r1 != 0) goto L30
            if (r3 == 0) goto L4b
        L30:
            if (r2 != 0) goto L4b
            java.lang.Float r6 = new java.lang.Float
            r7 = 0
            r6.<init>(r7)
            r10.L$0 = r11
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r9
            java.lang.Object r10 = r0.emit(r6, r10)
            if (r10 != r5) goto L7f
            goto L7e
        L4b:
            if (r1 == 0) goto L65
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r4)
            r10.L$0 = r11
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r8
            java.lang.Object r10 = r0.emit(r6, r10)
            if (r10 != r5) goto L7f
            goto L7e
        L65:
            java.lang.Float r6 = new java.lang.Float
            r8 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r8)
            r10.L$0 = r11
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r7
            java.lang.Object r10 = r0.emit(r6, r10)
            if (r10 != r5) goto L7f
        L7e:
            return r5
        L7f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$glanceableHubAlpha$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
