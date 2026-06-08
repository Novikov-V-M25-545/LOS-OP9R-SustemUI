package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthStatusInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ DeviceEntryFaceAuthStatusInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01141 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C01141(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
        
            if (r8.emit(r9, r1) == r2) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
        
            if (r8.emit(r9, r1) == r2) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
        
            return r2;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1.AnonymousClass1.C01141
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1$1$1 r1 = (com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1.AnonymousClass1.C01141) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1$1$1 r1 = new com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1$1$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L45
                if (r3 == r5) goto L31
                if (r3 != r4) goto L29
                goto L35
            L29:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L31:
                java.lang.Object r8 = r1.L$4
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r8 = (com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus) r8
            L35:
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$2
                com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus r8 = (com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus) r8
                java.lang.Object r8 = r1.L$1
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb1
            L45:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$$this$flow
                com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus r9 = (com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus) r9
                boolean r10 = r9 instanceof com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus
                if (r10 == 0) goto L60
                r10 = r9
                com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus r10 = (com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus) r10
                int r3 = r10.acquiredInfo
                r6 = 20
                if (r3 != r6) goto L60
                com.android.systemui.biometrics.FaceHelpMessageDebouncer r3 = r0.faceHelpMessageDebouncer
                long r6 = r10.createdAt
                r3.startNewFaceAuthSession(r6)
            L60:
                boolean r10 = r9 instanceof com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus
                r3 = 0
                r6 = 0
                if (r10 == 0) goto L9e
                java.util.Set r10 = r0.faceAcquiredInfoIgnoreList
                com.android.systemui.biometrics.FaceHelpMessageDebouncer r0 = r0.faceHelpMessageDebouncer
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r9 = (com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus) r9
                int r4 = r9.msgId
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r4)
                boolean r10 = r10.contains(r7)
                if (r10 != 0) goto L81
                java.util.List r10 = r0.helpFaceAuthStatuses
                r10.add(r9)
                java.util.Objects.toString(r9)
            L81:
                long r9 = r9.createdAt
                com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus r9 = r0.getMessageToShow(r9)
                if (r9 == 0) goto Lb1
                r1.L$0 = r3
                r1.L$1 = r3
                r1.L$2 = r3
                r1.L$3 = r3
                r1.L$4 = r3
                r1.I$0 = r6
                r1.label = r5
                java.lang.Object r8 = r8.emit(r9, r1)
                if (r8 != r2) goto Lb1
                goto Lb0
            L9e:
                r1.L$0 = r3
                r1.L$1 = r3
                r1.L$2 = r3
                r1.L$3 = r3
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r8 = r8.emit(r9, r1)
                if (r8 != r2) goto Lb1
            Lb0:
                return r2
            Lb1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1(Flow flow, Continuation continuation, DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = deviceEntryFaceAuthStatusInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1 deviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1 = new DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        deviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1.L$0 = obj;
        return deviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthStatusInteractor$special$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = deviceEntryFaceAuthStatusInteractor;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
