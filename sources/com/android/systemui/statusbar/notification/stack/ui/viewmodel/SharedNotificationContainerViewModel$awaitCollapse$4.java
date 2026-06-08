package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$awaitCollapse$4 extends SuspendLambda implements Function3 {
    final /* synthetic */ Ref$BooleanRef $aodTransitionIsComplete;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$awaitCollapse$4(Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
        super(3, continuation);
        this.$aodTransitionIsComplete = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SharedNotificationContainerViewModel$awaitCollapse$4 sharedNotificationContainerViewModel$awaitCollapse$4 = new SharedNotificationContainerViewModel$awaitCollapse$4(this.$aodTransitionIsComplete, (Continuation) obj3);
        sharedNotificationContainerViewModel$awaitCollapse$4.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$awaitCollapse$4.L$1 = (Triple) obj2;
        return sharedNotificationContainerViewModel$awaitCollapse$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        if (r0.emit(r4, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r0.emit(r4, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r0.emit(r5, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r11.L$1
            kotlin.Triple r1 = (kotlin.Triple) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r11.label
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L26
            if (r3 == r7) goto L21
            if (r3 == r5) goto L21
            if (r3 != r4) goto L19
            goto L21
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L21:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L9b
        L26:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r1.component1()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            java.lang.Object r3 = r1.component2()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Object r1 = r1.component3()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            kotlin.jvm.internal.Ref$BooleanRef r8 = r11.$aodTransitionIsComplete
            boolean r9 = r8.element
            r10 = 0
            if (r9 != 0) goto L67
            if (r3 != 0) goto L67
            r8.element = r7
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r11.L$0 = r10
            r11.L$1 = r10
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r1
            r11.label = r7
            java.lang.Object r11 = r0.emit(r4, r11)
            if (r11 != r2) goto L9b
            goto L9a
        L67:
            if (r3 == 0) goto L6d
            r8.element = r6
        L6b:
            r6 = r7
            goto L9b
        L6d:
            if (r12 == 0) goto L84
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r11.L$0 = r10
            r11.L$1 = r10
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r1
            r11.label = r5
            java.lang.Object r11 = r0.emit(r4, r11)
            if (r11 != r2) goto L9b
            goto L9a
        L84:
            if (r1 == 0) goto L6b
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r11.L$0 = r10
            r11.L$1 = r10
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r1
            r11.label = r4
            java.lang.Object r11 = r0.emit(r5, r11)
            if (r11 != r2) goto L9b
        L9a:
            return r2
        L9b:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r6)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
