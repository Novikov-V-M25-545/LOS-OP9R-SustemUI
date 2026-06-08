package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryImpl$special$$inlined$map$14 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MobileConnectionRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2$1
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
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14$2$1 r4 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L85
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent$OnDisplayInfoChanged r5 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent.OnDisplayInfoChanged) r5
                android.telephony.TelephonyDisplayInfo r6 = r5.telephonyDisplayInfo
                int r6 = r6.getOverrideNetworkType()
                if (r6 == 0) goto L56
                com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType$OverrideNetworkType r6 = new com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType$OverrideNetworkType
                android.telephony.TelephonyDisplayInfo r5 = r5.telephonyDisplayInfo
                int r5 = r5.getOverrideNetworkType()
                java.lang.String r5 = com.android.settingslib.mobile.MobileMappings.toDisplayIconKey(r5)
                r6.<init>(r5)
                goto L70
            L56:
                android.telephony.TelephonyDisplayInfo r6 = r5.telephonyDisplayInfo
                int r6 = r6.getNetworkType()
                if (r6 == 0) goto L6e
                com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType$DefaultNetworkType r6 = new com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType$DefaultNetworkType
                android.telephony.TelephonyDisplayInfo r5 = r5.telephonyDisplayInfo
                int r5 = r5.getNetworkType()
                java.lang.String r5 = java.lang.Integer.toString(r5)
                r6.<init>(r5)
                goto L70
            L6e:
                com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType$UnknownNetworkType r6 = com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType.UnknownNetworkType.INSTANCE
            L70:
                r5 = 0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L85
                return r1
            L85:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$special$$inlined$map$14.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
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
                Flow flow = this.$this_unsafeTransform$inlined;
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = (MobileConnectionRepositoryImpl) this.this$0;
                MobileConnectionRepositoryImpl$special$$inlined$filter$1$2 mobileConnectionRepositoryImpl$special$$inlined$filter$1$2 = new MobileConnectionRepositoryImpl$special$$inlined$filter$1$2();
                mobileConnectionRepositoryImpl$special$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                mobileConnectionRepositoryImpl$special$$inlined$filter$1$2.this$0 = mobileConnectionRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(mobileConnectionRepositoryImpl$special$$inlined$filter$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 = (MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1) this.$this_unsafeTransform$inlined;
                NetworkNameModel networkNameModel = (NetworkNameModel) this.this$0;
                MobileConnectionRepositoryImpl$special$$inlined$map$15$2 mobileConnectionRepositoryImpl$special$$inlined$map$15$2 = new MobileConnectionRepositoryImpl$special$$inlined$map$15$2();
                mobileConnectionRepositoryImpl$special$$inlined$map$15$2.$this_unsafeFlow = flowCollector;
                mobileConnectionRepositoryImpl$special$$inlined$map$15$2.$defaultNetworkName$inlined = networkNameModel;
                VarHandle.storeStoreFence();
                Object objCollect3 = mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1.collect(mobileConnectionRepositoryImpl$special$$inlined$map$15$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
