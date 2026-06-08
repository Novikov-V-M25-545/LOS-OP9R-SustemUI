package com.android.systemui.statusbar.ui;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemBarUtilsState$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Context $context$inlined;
    public /* synthetic */ SystemBarUtilsProxyImpl $proxy$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Context $context$inlined;
        public /* synthetic */ SystemBarUtilsProxyImpl $proxy$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
            /*
                r3 = this;
                boolean r4 = r5 instanceof com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r4 == 0) goto L13
                r4 = r5
                com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2$1 r4 = (com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                int r0 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r0 & r1
                if (r2 == 0) goto L13
                int r0 = r0 - r1
                r4.label = r0
                goto L18
            L13:
                com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2$1 r4 = new com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2$1
                r4.<init>(r5)
            L18:
                java.lang.Object r5 = r4.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L37
                if (r1 != r2) goto L2f
                java.lang.Object r3 = r4.L$3
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                java.lang.Object r3 = r4.L$1
                com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1$2$1 r3 = (com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                kotlin.ResultKt.throwOnFailure(r5)
                goto L62
            L2f:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L37:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.flow.FlowCollector r5 = r3.$this_unsafeFlow
                com.android.systemui.statusbar.ui.SystemBarUtilsProxyImpl r1 = r3.$proxy$inlined
                android.content.Context r3 = r3.$context$inlined
                if (r3 != 0) goto L44
                android.content.Context r3 = r1.appContext
            L44:
                int r3 = com.android.internal.policy.SystemBarUtils.getStatusBarHeight(r3)
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r3)
                r3 = 0
                r4.L$0 = r3
                r4.L$1 = r3
                r4.L$2 = r3
                r4.L$3 = r3
                r3 = 0
                r4.I$0 = r3
                r4.label = r2
                java.lang.Object r3 = r5.emit(r1, r4)
                if (r3 != r0) goto L62
                return r0
            L62:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.ui.SystemBarUtilsState$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ SystemBarUtilsState$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                SystemBarUtilsProxyImpl systemBarUtilsProxyImpl = this.$proxy$inlined;
                Context context = this.$context$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$proxy$inlined = systemBarUtilsProxyImpl;
                anonymousClass2.$context$inlined = context;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                SystemBarUtilsProxyImpl systemBarUtilsProxyImpl2 = this.$proxy$inlined;
                Context context2 = this.$context$inlined;
                SystemBarUtilsState$special$$inlined$map$2$2 systemBarUtilsState$special$$inlined$map$2$2 = new SystemBarUtilsState$special$$inlined$map$2$2();
                systemBarUtilsState$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                systemBarUtilsState$special$$inlined$map$2$2.$proxy$inlined = systemBarUtilsProxyImpl2;
                systemBarUtilsState$special$$inlined$map$2$2.$context$inlined = context2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(systemBarUtilsState$special$$inlined$map$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
