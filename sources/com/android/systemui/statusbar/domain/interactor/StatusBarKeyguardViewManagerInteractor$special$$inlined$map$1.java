package com.android.systemui.statusbar.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ PowerInteractor $powerInteractor$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ PowerInteractor $powerInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1$2$1 r7 = (com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L92
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                com.android.systemui.keyguard.shared.model.TransitionStep r8 = (com.android.systemui.keyguard.shared.model.TransitionStep) r8
                com.android.systemui.power.domain.interactor.PowerInteractor r7 = r7.$powerInteractor$inlined
                kotlinx.coroutines.flow.StateFlow r7 = r7.detailedWakefulness
                java.lang.Object r7 = r7.getValue()
                com.android.systemui.power.shared.model.WakefulnessModel r7 = (com.android.systemui.power.shared.model.WakefulnessModel) r7
                com.android.systemui.keyguard.shared.model.KeyguardState$Companion r2 = com.android.systemui.keyguard.shared.model.KeyguardState.Companion
                com.android.systemui.keyguard.shared.model.KeyguardState r4 = r8.from
                com.android.systemui.keyguard.shared.model.KeyguardState r5 = r8.to
                r2.getClass()
                boolean r2 = com.android.systemui.keyguard.shared.model.KeyguardState.Companion.deviceIsAsleepInState(r4)
                r4 = 0
                if (r2 == 0) goto L62
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
                if (r5 != r2) goto L62
                boolean r7 = r7.powerButtonLaunchGestureTriggered
                if (r7 == 0) goto L62
                r7 = r3
                goto L63
            L62:
                r7 = r4
            L63:
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
                r6 = 0
                if (r5 != r2) goto L70
                if (r7 != 0) goto L70
                com.android.systemui.statusbar.domain.interactor.OccludedState r7 = new com.android.systemui.statusbar.domain.interactor.OccludedState
                r7.<init>(r3)
                goto L7f
            L70:
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = r8.from
                if (r7 != r2) goto L7e
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = com.android.systemui.keyguard.shared.model.KeyguardState.LOCKSCREEN
                if (r5 != r7) goto L7e
                com.android.systemui.statusbar.domain.interactor.OccludedState r7 = new com.android.systemui.statusbar.domain.interactor.OccludedState
                r7.<init>(r4)
                goto L7f
            L7e:
                r7 = r6
            L7f:
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto L92
                return r1
            L92:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        PowerInteractor powerInteractor = this.$powerInteractor$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
