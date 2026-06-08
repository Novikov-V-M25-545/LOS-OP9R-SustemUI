package com.android.systemui.communal.ui.viewmodel;

import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetViewModel$onActivated$2$1 implements FlowCollector {
    public /* synthetic */ CommunalAppWidgetViewModel this$0;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(com.android.systemui.communal.ui.viewmodel.Request r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1 r1 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1 r1 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1
            r1.<init>(r6, r8)
        L1a:
            java.lang.Object r6 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r1.L$0
            com.android.systemui.communal.ui.viewmodel.Request r7 = (com.android.systemui.communal.ui.viewmodel.Request) r7
            kotlin.ResultKt.throwOnFailure(r6)
            return r3
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r7 = r1.L$0
            com.android.systemui.communal.ui.viewmodel.Request r7 = (com.android.systemui.communal.ui.viewmodel.Request) r7
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.DeadObjectException -> L42
            return r3
        L42:
            r6 = move-exception
            goto L60
        L44:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r7 instanceof com.android.systemui.communal.ui.viewmodel.SetListener
            r2 = 0
            if (r6 == 0) goto L6c
            r6 = r7
            com.android.systemui.communal.ui.viewmodel.SetListener r6 = (com.android.systemui.communal.ui.viewmodel.SetListener) r6     // Catch: android.os.DeadObjectException -> L42
            int r6 = r6.appWidgetId     // Catch: android.os.DeadObjectException -> L42
            com.android.systemui.communal.ui.viewmodel.SetListener r7 = (com.android.systemui.communal.ui.viewmodel.SetListener) r7     // Catch: android.os.DeadObjectException -> L42
            com.android.systemui.communal.widgets.CommunalAppWidgetHostView r7 = r7.listener     // Catch: android.os.DeadObjectException -> L42
            r1.L$0 = r2     // Catch: android.os.DeadObjectException -> L42
            r1.label = r5     // Catch: android.os.DeadObjectException -> L42
            java.lang.Object r6 = com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleSetListener(r0, r6, r7, r1)     // Catch: android.os.DeadObjectException -> L42
            if (r6 != r8) goto L81
            goto L80
        L60:
            java.lang.String r7 = "CommunalAppWidgetViewModel"
            java.lang.String r8 = "could not set listener"
            int r6 = android.util.Log.e(r7, r8, r6)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            return r3
        L6c:
            boolean r6 = r7 instanceof com.android.systemui.communal.ui.viewmodel.UpdateSize
            if (r6 == 0) goto L82
            com.android.systemui.communal.ui.viewmodel.UpdateSize r7 = (com.android.systemui.communal.ui.viewmodel.UpdateSize) r7
            android.util.SizeF r6 = r7.size
            com.android.systemui.communal.widgets.CommunalAppWidgetHostView r7 = r7.view
            r1.L$0 = r2
            r1.label = r4
            java.lang.Object r6 = com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleUpdateSize(r0, r6, r7, r1)
            if (r6 != r8) goto L81
        L80:
            return r8
        L81:
            return r3
        L82:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1.emit(com.android.systemui.communal.ui.viewmodel.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
