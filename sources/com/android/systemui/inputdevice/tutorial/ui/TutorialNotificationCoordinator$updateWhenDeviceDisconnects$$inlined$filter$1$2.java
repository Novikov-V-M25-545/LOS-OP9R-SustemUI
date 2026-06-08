package com.android.systemui.inputdevice.tutorial.ui;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ TutorialNotificationCoordinator this$0;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2$1 r0 = (com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2$1 r0 = new com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r0.L$1
            com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2$1 r8 = (com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6d
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
            r2 = r9
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r2 = (com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType) r2
            com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator r8 = r8.this$0
            android.app.NotificationManager r8 = r8.notificationManager
            android.service.notification.StatusBarNotification[] r8 = r8.getActiveNotifications()
            int r2 = r8.length
            r4 = 0
            r5 = r4
        L4a:
            if (r5 >= r2) goto L6d
            r6 = r8[r5]
            int r6 = r6.getId()
            r7 = 5566(0x15be, float:7.8E-42)
            if (r6 != r7) goto L6a
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.L$3 = r8
            r0.I$0 = r4
            r0.label = r3
            java.lang.Object r8 = r10.emit(r9, r0)
            if (r8 != r1) goto L6d
            return r1
        L6a:
            int r5 = r5 + 1
            goto L4a
        L6d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
