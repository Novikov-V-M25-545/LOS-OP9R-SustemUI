package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$special$$inlined$map$4 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ StackedMobileIconViewModelImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl r0 = r5.this$0
                boolean r1 = r7 instanceof com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r7
                com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2$1 r1 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2$1 r1 = new com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2$1
                r1.<init>(r7)
            L1a:
                java.lang.Object r7 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L39
                if (r3 != r4) goto L31
                java.lang.Object r5 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r1.L$1
                com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4$2$1 r5 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6b
            L31:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L39:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
                com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon r6 = (com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon) r6
                r7 = 0
                if (r6 == 0) goto L56
                com.android.systemui.statusbar.connectivity.ui.MobileContextProvider r3 = r0.mobileContextProvider
                int r6 = r6.getSubscriptionId()
                android.content.Context r0 = r0.context
                android.content.Context r6 = r3.getMobileContextForSub(r6, r0)
                goto L57
            L56:
                r6 = r7
            L57:
                r1.L$0 = r7
                r1.L$1 = r7
                r1.L$2 = r7
                r1.L$3 = r7
                r7 = 0
                r1.I$0 = r7
                r1.label = r4
                java.lang.Object r5 = r5.emit(r6, r1)
                if (r5 != r2) goto L6b
                return r2
            L6b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl$special$$inlined$map$4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ StackedMobileIconViewModelImpl$special$$inlined$map$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = (FlowKt__ZipKt$combine$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl = (StackedMobileIconViewModelImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = stackedMobileIconViewModelImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                MobileIconViewModelCommon mobileIconViewModelCommon = (MobileIconViewModelCommon) this.this$0;
                StackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2 stackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2 = new StackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2();
                stackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                stackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2.$vm$inlined = mobileIconViewModelCommon;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(stackedMobileIconViewModelImpl$_dualSim$lambda$3$lambda$1$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
