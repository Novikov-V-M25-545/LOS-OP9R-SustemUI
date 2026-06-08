package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2$1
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
                com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1$2$1 r4 = (com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L60
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.keyguard.shared.model.DozeTransitionModel r5 = (com.android.systemui.keyguard.shared.model.DozeTransitionModel) r5
                com.android.systemui.keyguard.shared.model.DozeStateModel r5 = r5.to
                com.android.systemui.keyguard.shared.model.DozeStateModel r6 = com.android.systemui.keyguard.shared.model.DozeStateModel.DOZE_PULSING
                r2 = 0
                if (r5 != r6) goto L47
                r5 = r3
                goto L48
            L47:
                r5 = r2
            L48:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                StateFlowImpl stateFlowImpl = (StateFlowImpl) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$filter$1$2 keyguardInteractor$special$$inlined$filter$1$2 = new KeyguardInteractor$special$$inlined$filter$1$2();
                keyguardInteractor$special$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                stateFlowImpl.collect(keyguardInteractor$special$$inlined$filter$1$2, continuation);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            case 2:
                KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$1 = (KeyguardInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$filter$2$2 keyguardInteractor$special$$inlined$filter$2$2 = new KeyguardInteractor$special$$inlined$filter$2$2();
                keyguardInteractor$special$$inlined$filter$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = keyguardInteractor$special$$inlined$map$1.collect(keyguardInteractor$special$$inlined$filter$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 3:
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = (FlowKt__ZipKt$combine$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$filter$3$2 keyguardInteractor$special$$inlined$filter$3$2 = new KeyguardInteractor$special$$inlined$filter$3$2();
                keyguardInteractor$special$$inlined$filter$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(keyguardInteractor$special$$inlined$filter$3$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 4:
                KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$12 = (KeyguardInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$map$3$2 keyguardInteractor$special$$inlined$map$3$2 = new KeyguardInteractor$special$$inlined$map$3$2();
                keyguardInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = keyguardInteractor$special$$inlined$map$12.collect(keyguardInteractor$special$$inlined$map$3$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 5:
                KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$13 = (KeyguardInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$map$4$2 keyguardInteractor$special$$inlined$map$4$2 = new KeyguardInteractor$special$$inlined$map$4$2();
                keyguardInteractor$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = keyguardInteractor$special$$inlined$map$13.collect(keyguardInteractor$special$$inlined$map$4$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            case 6:
                KeyguardInteractor$special$$inlined$map$8 keyguardInteractor$special$$inlined$map$8 = (KeyguardInteractor$special$$inlined$map$8) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$map$5$2 keyguardInteractor$special$$inlined$map$5$2 = new KeyguardInteractor$special$$inlined$map$5$2();
                keyguardInteractor$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = keyguardInteractor$special$$inlined$map$8.collect(keyguardInteractor$special$$inlined$map$5$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
            case 7:
                KeyguardInteractor$special$$inlined$filter$5 keyguardInteractor$special$$inlined$filter$5 = (KeyguardInteractor$special$$inlined$filter$5) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$map$6$2 keyguardInteractor$special$$inlined$map$6$2 = new KeyguardInteractor$special$$inlined$map$6$2();
                keyguardInteractor$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = keyguardInteractor$special$$inlined$filter$5.collect(keyguardInteractor$special$$inlined$map$6$2, continuation);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : unit;
            default:
                ChannelLimitedFlowMerge channelLimitedFlowMerge = (ChannelLimitedFlowMerge) this.$this_unsafeTransform$inlined;
                KeyguardInteractor$special$$inlined$map$7$2 keyguardInteractor$special$$inlined$map$7$2 = new KeyguardInteractor$special$$inlined$map$7$2();
                keyguardInteractor$special$$inlined$map$7$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = channelLimitedFlowMerge.collect(keyguardInteractor$special$$inlined$map$7$2, continuation);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : unit;
        }
    }
}
