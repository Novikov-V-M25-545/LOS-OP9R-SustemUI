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
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryImpl$special$$inlined$map$16 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L31
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16$2$1 r5 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                return r3
            L31:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L39:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.TelephonyCallbackState r6 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.TelephonyCallbackState) r6
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r4
                java.lang.Object r5 = r5.emit(r3, r0)
                if (r5 != r1) goto L55
                return r1
            L55:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$16.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                ReadonlyStateFlow readonlyStateFlow2 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$mapNotNull$1$2 mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$mapNotNull$1$2 = new MobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$mapNotNull$1$2();
                mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlyStateFlow2.$$delegate_0.collect(mobileConnectionRepositoryImpl$dataEnabled$lambda$38$$inlined$mapNotNull$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                ReadonlyStateFlow readonlyStateFlow3 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$10$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$10$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$10$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$10$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = readonlyStateFlow3.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$10$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                ReadonlyStateFlow readonlyStateFlow4 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$11$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$11$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$11$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$11$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = readonlyStateFlow4.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$11$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                ReadonlyStateFlow readonlyStateFlow5 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$12$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$12$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$12$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$12$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = readonlyStateFlow5.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$12$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            case 5:
                ReadonlyStateFlow readonlyStateFlow6 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$13$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$13$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$13$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$13$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = readonlyStateFlow6.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$13$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
            case 6:
                ReadonlyStateFlow readonlyStateFlow7 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$14$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$14$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$14$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$14$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = readonlyStateFlow7.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$14$2, continuation);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : unit;
            case 7:
                ReadonlyStateFlow readonlyStateFlow8 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$1$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$1$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$1$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = readonlyStateFlow8.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$1$2, continuation);
                return objCollect8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect8 : unit;
            case 8:
                ReadonlyStateFlow readonlyStateFlow9 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$2$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$2$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$2$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect9 = readonlyStateFlow9.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$2$2, continuation);
                return objCollect9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect9 : unit;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                ReadonlyStateFlow readonlyStateFlow10 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$3$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$3$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$3$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect10 = readonlyStateFlow10.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$3$2, continuation);
                return objCollect10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect10 : unit;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                ReadonlyStateFlow readonlyStateFlow11 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$4$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$4$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$4$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect11 = readonlyStateFlow11.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$4$2, continuation);
                return objCollect11 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect11 : unit;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                ReadonlyStateFlow readonlyStateFlow12 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$5$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$5$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$5$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect12 = readonlyStateFlow12.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$5$2, continuation);
                return objCollect12 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect12 : unit;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                ReadonlyStateFlow readonlyStateFlow13 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$6$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$6$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$6$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect13 = readonlyStateFlow13.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$6$2, continuation);
                return objCollect13 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect13 : unit;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                ReadonlyStateFlow readonlyStateFlow14 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$7$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$7$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$7$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$7$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect14 = readonlyStateFlow14.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$7$2, continuation);
                return objCollect14 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect14 : unit;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                ReadonlyStateFlow readonlyStateFlow15 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$8$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$8$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$8$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$8$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect15 = readonlyStateFlow15.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$8$2, continuation);
                return objCollect15 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect15 : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow16 = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$9$2 mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$9$2 = new MobileConnectionRepositoryImpl$special$$inlined$mapNotNull$9$2();
                mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$9$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect16 = readonlyStateFlow16.$$delegate_0.collect(mobileConnectionRepositoryImpl$special$$inlined$mapNotNull$9$2, continuation);
                return objCollect16 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect16 : unit;
        }
    }
}
