package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2$1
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
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1$2$1 r4 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5d
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent$OnServiceStateChanged r5 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent.OnServiceStateChanged) r5
                android.telephony.ServiceState r5 = r5.serviceState
                boolean r5 = r5.isEmergencyOnly()
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L5d
                return r1
            L5d:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ MobileConnectionRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$16 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = mobileConnectionRepositoryImpl$special$$inlined$map$16.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$162 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$map$1$2 mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$map$1$2 = new MobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$map$1$2();
                mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = mobileConnectionRepositoryImpl$special$$inlined$map$162.collect(mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$163 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$10$2 mobileConnectionRepositoryImpl$special$$inlined$map$10$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$10$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$10$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = mobileConnectionRepositoryImpl$special$$inlined$map$163.collect(mobileConnectionRepositoryImpl$special$$inlined$map$10$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$164 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$11$2 mobileConnectionRepositoryImpl$special$$inlined$map$11$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$11$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$11$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = mobileConnectionRepositoryImpl$special$$inlined$map$164.collect(mobileConnectionRepositoryImpl$special$$inlined$map$11$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$165 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$12$2 mobileConnectionRepositoryImpl$special$$inlined$map$12$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$12$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$12$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = mobileConnectionRepositoryImpl$special$$inlined$map$165.collect(mobileConnectionRepositoryImpl$special$$inlined$map$12$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            case 5:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$166 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$13$2 mobileConnectionRepositoryImpl$special$$inlined$map$13$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$13$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$13$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = mobileConnectionRepositoryImpl$special$$inlined$map$166.collect(mobileConnectionRepositoryImpl$special$$inlined$map$13$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
            case 6:
                MobileConnectionRepositoryImpl$special$$inlined$map$14 mobileConnectionRepositoryImpl$special$$inlined$map$14 = (MobileConnectionRepositoryImpl$special$$inlined$map$14) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$17$2 mobileConnectionRepositoryImpl$special$$inlined$map$17$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$17$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$17$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = mobileConnectionRepositoryImpl$special$$inlined$map$14.collect(mobileConnectionRepositoryImpl$special$$inlined$map$17$2, continuation);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : unit;
            case 7:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$167 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$2$2 mobileConnectionRepositoryImpl$special$$inlined$map$2$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$2$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = mobileConnectionRepositoryImpl$special$$inlined$map$167.collect(mobileConnectionRepositoryImpl$special$$inlined$map$2$2, continuation);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : unit;
            case 8:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$168 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$3$2 mobileConnectionRepositoryImpl$special$$inlined$map$3$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$3$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect9 = mobileConnectionRepositoryImpl$special$$inlined$map$168.collect(mobileConnectionRepositoryImpl$special$$inlined$map$3$2, continuation);
                return objCollect9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect9 : unit;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$169 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$4$2 mobileConnectionRepositoryImpl$special$$inlined$map$4$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$4$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect10 = mobileConnectionRepositoryImpl$special$$inlined$map$169.collect(mobileConnectionRepositoryImpl$special$$inlined$map$4$2, continuation);
                return objCollect10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect10 : unit;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$1610 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$5$2 mobileConnectionRepositoryImpl$special$$inlined$map$5$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$5$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect11 = mobileConnectionRepositoryImpl$special$$inlined$map$1610.collect(mobileConnectionRepositoryImpl$special$$inlined$map$5$2, continuation);
                return objCollect11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect11 : unit;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$1611 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$6$2 mobileConnectionRepositoryImpl$special$$inlined$map$6$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$6$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect12 = mobileConnectionRepositoryImpl$special$$inlined$map$1611.collect(mobileConnectionRepositoryImpl$special$$inlined$map$6$2, continuation);
                return objCollect12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect12 : unit;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$1612 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$7$2 mobileConnectionRepositoryImpl$special$$inlined$map$7$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$7$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$7$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect13 = mobileConnectionRepositoryImpl$special$$inlined$map$1612.collect(mobileConnectionRepositoryImpl$special$$inlined$map$7$2, continuation);
                return objCollect13 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect13 : unit;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$1613 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$8$2 mobileConnectionRepositoryImpl$special$$inlined$map$8$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$8$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$8$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect14 = mobileConnectionRepositoryImpl$special$$inlined$map$1613.collect(mobileConnectionRepositoryImpl$special$$inlined$map$8$2, continuation);
                return objCollect14 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect14 : unit;
            default:
                MobileConnectionRepositoryImpl$special$$inlined$map$16 mobileConnectionRepositoryImpl$special$$inlined$map$1614 = (MobileConnectionRepositoryImpl$special$$inlined$map$16) this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$map$9$2 mobileConnectionRepositoryImpl$special$$inlined$map$9$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$9$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$9$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect15 = mobileConnectionRepositoryImpl$special$$inlined$map$1614.collect(mobileConnectionRepositoryImpl$special$$inlined$map$9$2, continuation);
                return objCollect15 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect15 : unit;
        }
    }
}
