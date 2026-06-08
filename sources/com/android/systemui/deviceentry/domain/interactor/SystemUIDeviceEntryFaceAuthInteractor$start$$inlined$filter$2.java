package com.android.systemui.deviceentry.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2 implements Flow {
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 $this_unsafeTransform$inlined;
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2$1 r1 = (com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2$1 r1 = new com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L39
                if (r3 != r4) goto L31
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2$2$1 r9 = (com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto L91
            L31:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                com.android.systemui.keyguard.shared.model.TransitionStep r11 = (com.android.systemui.keyguard.shared.model.TransitionStep) r11
                com.android.systemui.power.domain.interactor.PowerInteractor r11 = r0.powerInteractor
                kotlinx.coroutines.flow.StateFlow r11 = r11.detailedWakefulness
                java.lang.Object r11 = r11.getValue()
                com.android.systemui.power.shared.model.WakefulnessModel r11 = (com.android.systemui.power.shared.model.WakefulnessModel) r11
                com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig r3 = r0.faceWakeUpTriggersConfig
                com.android.systemui.power.shared.model.WakeSleepReason r5 = r11.lastWakeReason
                com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl r3 = (com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl) r3
                java.util.Set r3 = r3.wakeSleepReasonsToTriggerFaceAuth
                boolean r3 = r3.contains(r5)
                r5 = 0
                if (r3 != 0) goto L7b
                com.android.systemui.log.FaceAuthenticationLogger r0 = r0.faceAuthenticationLogger
                com.android.systemui.power.shared.model.WakeSleepReason r11 = r11.lastWakeReason
                com.android.systemui.log.LogBuffer r0 = r0.logBuffer
                com.android.systemui.log.core.LogLevel r6 = com.android.systemui.log.core.LogLevel.DEBUG
                com.android.systemui.log.FaceAuthenticationLogger$$ExternalSyntheticLambda0 r7 = new com.android.systemui.log.FaceAuthenticationLogger$$ExternalSyntheticLambda0
                r8 = 8
                r7.<init>(r8)
                java.lang.String r8 = "DeviceEntryFaceAuthRepositoryLog"
                com.android.systemui.log.core.LogMessage r6 = r0.obtain(r8, r6, r7, r5)
                java.lang.String r11 = java.lang.String.valueOf(r11)
                r7 = r6
                com.android.systemui.log.LogMessageImpl r7 = (com.android.systemui.log.LogMessageImpl) r7
                r7.str1 = r11
                r0.commit(r6)
            L7b:
                if (r3 == 0) goto L91
                r1.L$0 = r5
                r1.L$1 = r5
                r1.L$2 = r5
                r1.L$3 = r5
                r11 = 0
                r1.I$0 = r11
                r1.label = r4
                java.lang.Object r9 = r9.emit(r10, r1)
                if (r9 != r2) goto L91
                return r2
            L91:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 = this.$this_unsafeTransform$inlined;
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = systemUIDeviceEntryFaceAuthInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
