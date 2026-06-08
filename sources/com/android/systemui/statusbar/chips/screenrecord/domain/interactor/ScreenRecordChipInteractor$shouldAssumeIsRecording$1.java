package com.android.systemui.statusbar.chips.screenrecord.domain.interactor;

import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenRecordChipInteractor$shouldAssumeIsRecording$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordChipInteractor$shouldAssumeIsRecording$1 screenRecordChipInteractor$shouldAssumeIsRecording$1 = new ScreenRecordChipInteractor$shouldAssumeIsRecording$1(3, (Continuation) obj3);
        screenRecordChipInteractor$shouldAssumeIsRecording$1.L$0 = (FlowCollector) obj;
        screenRecordChipInteractor$shouldAssumeIsRecording$1.L$1 = (ScreenRecordModel) obj2;
        return screenRecordChipInteractor$shouldAssumeIsRecording$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r0.emit(r13, r12) == r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (r0.emit(r13, r12) != r2) goto L27;
     */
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
            com.android.systemui.screenrecord.data.model.ScreenRecordModel r1 = (com.android.systemui.screenrecord.data.model.ScreenRecordModel) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r12.label
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L29
            if (r3 == r6) goto L25
            if (r3 == r5) goto L21
            if (r3 != r4) goto L19
            goto L25
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L21:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L58
        L25:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6b
        L29:
            kotlin.ResultKt.throwOnFailure(r13)
            boolean r13 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.DoingNothing
            if (r13 == 0) goto L3f
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r12.L$0 = r7
            r12.L$1 = r7
            r12.label = r6
            java.lang.Object r12 = r0.emit(r13, r12)
            if (r12 != r2) goto L6b
            goto L66
        L3f:
            boolean r13 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.Starting
            if (r13 == 0) goto L67
            com.android.systemui.screenrecord.data.model.ScreenRecordModel$Starting r1 = (com.android.systemui.screenrecord.data.model.ScreenRecordModel.Starting) r1
            long r8 = r1.millisUntilStarted
            r13 = 50
            long r10 = (long) r13
            long r8 = r8 - r10
            r12.L$0 = r0
            r12.L$1 = r7
            r12.label = r5
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r8, r12)
            if (r13 != r2) goto L58
            goto L66
        L58:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r12.L$0 = r7
            r12.L$1 = r7
            r12.label = r4
            java.lang.Object r12 = r0.emit(r13, r12)
            if (r12 != r2) goto L6b
        L66:
            return r2
        L67:
            boolean r12 = r1 instanceof com.android.systemui.screenrecord.data.model.ScreenRecordModel.Recording
            if (r12 == 0) goto L6e
        L6b:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L6e:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$shouldAssumeIsRecording$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
