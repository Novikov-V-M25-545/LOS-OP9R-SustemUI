package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1$2$1 r4 = (com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L70
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.power.shared.model.WakefulnessModel r5 = (com.android.systemui.power.shared.model.WakefulnessModel) r5
                boolean r6 = r5.powerButtonLaunchGestureTriggered
                if (r6 == 0) goto L4c
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r2 = "ChangeScene Gone -> LS, power button launch"
                r6.<init>(r5, r2)
                goto L5b
            L4c:
                boolean r5 = r5.isAwake()
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r2 = "ChangeScene Gone -> LS, awake w/ no power button launch"
                r6.<init>(r5, r2)
            L5b:
                r5 = 0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L70
                return r1
            L70:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = distinctFlowImpl.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                WindowManagerLockscreenVisibilityInteractor$isDeviceNotEnteredDirectly_delegate$lambda$3$$inlined$map$1$2 windowManagerLockscreenVisibilityInteractor$isDeviceNotEnteredDirectly_delegate$lambda$3$$inlined$map$1$2 = new WindowManagerLockscreenVisibilityInteractor$isDeviceNotEnteredDirectly_delegate$lambda$3$$inlined$map$1$2();
                windowManagerLockscreenVisibilityInteractor$isDeviceNotEnteredDirectly_delegate$lambda$3$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow.collect(windowManagerLockscreenVisibilityInteractor$isDeviceNotEnteredDirectly_delegate$lambda$3$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                SafeFlow safeFlow = (SafeFlow) this.$this_unsafeTransform$inlined;
                WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$3$2 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$3$2 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$3$2();
                windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = safeFlow.collect(windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$3$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = (FlowKt__ZipKt$combine$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$invokeSuspend$$inlined$map$1$2 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$invokeSuspend$$inlined$map$1$2 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$invokeSuspend$$inlined$map$1$2();
                windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$invokeSuspend$$inlined$map$1$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            default:
                MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) this.$this_unsafeTransform$inlined;
                WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3$2 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3$2 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3$2();
                windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = mutableSharedFlow.collect(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
        }
    }
}
