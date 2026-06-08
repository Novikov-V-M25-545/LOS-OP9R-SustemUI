package com.android.systemui.unfold.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r0 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r0 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1$2$1 r6 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L77
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
                java.lang.Object r2 = r8.previousValue
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r2
                java.lang.Object r8 = r8.newValue
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r8
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r4 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.FOLDED
                if (r2 != r4) goto L56
                boolean r5 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r5 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.HALF_FOLDED
                if (r8 == r5) goto L62
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r5 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.UNFOLDED
                if (r8 != r5) goto L56
                goto L62
            L56:
                if (r8 != r4) goto L77
                boolean r8 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.HALF_FOLDED
                if (r2 == r8) goto L62
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r8 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.UNFOLDED
                if (r2 != r8) goto L77
            L62:
                r8 = 0
                r0.L$0 = r8
                r0.L$1 = r8
                r0.L$2 = r8
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L77
                return r1
            L77:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SafeFlow safeFlow = (SafeFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 flowKt__LimitKt$drop$$inlined$unsafeFlow$1 = (FlowKt__LimitKt$drop$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
                FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2();
                foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2.$this_unsafeFlow = flowCollector;
                foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2.this$0 = foldableDisplaySwitchTrackingInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flowKt__LimitKt$drop$$inlined$unsafeFlow$1.collect(foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$3$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor2 = this.this$0;
                FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2 foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2 = new FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2();
                foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2.this$0 = foldableDisplaySwitchTrackingInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow.collect(foldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$lambda$8$$inlined$filter$1$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
