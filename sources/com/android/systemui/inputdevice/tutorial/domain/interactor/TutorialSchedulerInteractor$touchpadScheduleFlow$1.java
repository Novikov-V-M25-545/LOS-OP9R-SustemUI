package com.android.systemui.inputdevice.tutorial.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TutorialSchedulerInteractor$touchpadScheduleFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TutorialSchedulerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialSchedulerInteractor$touchpadScheduleFlow$1(TutorialSchedulerInteractor tutorialSchedulerInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tutorialSchedulerInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TutorialSchedulerInteractor$touchpadScheduleFlow$1 tutorialSchedulerInteractor$touchpadScheduleFlow$1 = new TutorialSchedulerInteractor$touchpadScheduleFlow$1(this.this$0, continuation);
        tutorialSchedulerInteractor$touchpadScheduleFlow$1.L$0 = obj;
        return tutorialSchedulerInteractor$touchpadScheduleFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TutorialSchedulerInteractor$touchpadScheduleFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r0.emit(r7, r6) != r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L27
            if (r2 == r5) goto L23
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3b
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r7 = r6.this$0
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r7 = r7.repo
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r2 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            r6.L$0 = r0
            r6.label = r5
            java.lang.Object r7 = r7.isNotified(r2, r6)
            if (r7 != r1) goto L3b
            goto L5f
        L3b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L60
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r7 = r6.this$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r2 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r7 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$schedule(r7, r2, r6)
            if (r7 != r1) goto L52
            goto L5f
        L52:
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            r2 = 0
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r6 = r0.emit(r7, r6)
            if (r6 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$touchpadScheduleFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
