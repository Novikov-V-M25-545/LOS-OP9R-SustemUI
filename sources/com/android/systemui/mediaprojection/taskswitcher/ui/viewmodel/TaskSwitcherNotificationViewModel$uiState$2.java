package com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel;

import com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TaskSwitcherNotificationViewModel$uiState$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TaskSwitcherNotificationViewModel$uiState$2 taskSwitcherNotificationViewModel$uiState$2 = new TaskSwitcherNotificationViewModel$uiState$2(3, (Continuation) obj3);
        taskSwitcherNotificationViewModel$uiState$2.L$0 = (FlowCollector) obj;
        taskSwitcherNotificationViewModel$uiState$2.L$1 = (TaskSwitcherNotificationUiState) obj2;
        return taskSwitcherNotificationViewModel$uiState$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        if (r0.emit(com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState.NotShowing.INSTANCE, r10) != r2) goto L23;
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
            java.lang.Object r1 = r10.L$1
            com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState r1 = (com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r10.label
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L2c
            if (r3 == r6) goto L28
            if (r3 == r5) goto L24
            if (r3 != r4) goto L1c
            kotlin.ResultKt.throwOnFailure(r11)
            goto L73
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L24:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L51
        L28:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3c
        L2c:
            kotlin.ResultKt.throwOnFailure(r11)
            r10.L$0 = r0
            r10.L$1 = r1
            r10.label = r6
            java.lang.Object r11 = r0.emit(r1, r10)
            if (r11 != r2) goto L3c
            goto L72
        L3c:
            boolean r11 = r1 instanceof com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState.Showing
            if (r11 == 0) goto L73
            int r11 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.$r8$clinit
            long r8 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.NOTIFICATION_MAX_SHOW_DURATION
            r10.L$0 = r0
            r10.L$1 = r7
            r10.label = r5
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r8, r10)
            if (r11 != r2) goto L51
            goto L72
        L51:
            int r11 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.$r8$clinit
            long r5 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.NOTIFICATION_MAX_SHOW_DURATION
            java.lang.String r11 = kotlin.time.Duration.m2666toStringimpl(r5)
            java.lang.String r1 = "Auto hiding notification after "
            java.lang.String r11 = r1.concat(r11)
            java.lang.String r1 = "TaskSwitchNotifVM"
            android.util.Log.d(r1, r11)
            r10.L$0 = r7
            r10.L$1 = r7
            r10.label = r4
            com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState$NotShowing r11 = com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState.NotShowing.INSTANCE
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r2) goto L73
        L72:
            return r2
        L73:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel$uiState$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
