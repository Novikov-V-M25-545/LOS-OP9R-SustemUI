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
public final class BiometricMessageInteractor$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BiometricMessageInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2$1 r0 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2$1 r0 = new com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2$1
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
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3$2$1 r4 = (com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L63
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                kotlin.Pair r5 = (kotlin.Pair) r5
                com.android.systemui.deviceentry.shared.model.FingerprintMessage r5 = new com.android.systemui.deviceentry.shared.model.FingerprintMessage
                com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor r4 = r4.this$0
                android.content.res.Resources r4 = r4.resources
                r2 = 2131952782(0x7f13048e, float:1.9542016E38)
                java.lang.String r4 = r4.getString(r2)
                r5.<init>(r4)
                r4 = 0
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r4 = 0
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r4 = r6.emit(r5, r0)
                if (r4 != r1) goto L63
                return r1
            L63:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BiometricMessageInteractor$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$1 = (BiometricMessageInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor biometricMessageInteractor = (BiometricMessageInteractor) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = biometricMessageInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = biometricMessageInteractor$special$$inlined$map$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = (DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$filterNot$1$2 biometricMessageInteractor$special$$inlined$filterNot$1$2 = new BiometricMessageInteractor$special$$inlined$filterNot$1$2();
                biometricMessageInteractor$special$$inlined$filterNot$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = deviceEntryFingerprintAuthInteractor$special$$inlined$map$1.collect(biometricMessageInteractor$special$$inlined$filterNot$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                BiometricMessageInteractor$special$$inlined$filterIsInstance$1 biometricMessageInteractor$special$$inlined$filterIsInstance$1 = (BiometricMessageInteractor$special$$inlined$filterIsInstance$1) this.$this_unsafeTransform$inlined;
                FaceHelpMessageDeferralInteractor faceHelpMessageDeferralInteractor = (FaceHelpMessageDeferralInteractor) this.this$0;
                BiometricMessageInteractor$special$$inlined$filterNot$2$2 biometricMessageInteractor$special$$inlined$filterNot$2$2 = new BiometricMessageInteractor$special$$inlined$filterNot$2$2();
                biometricMessageInteractor$special$$inlined$filterNot$2$2.$this_unsafeFlow = flowCollector;
                biometricMessageInteractor$special$$inlined$filterNot$2$2.$faceHelpMessageDeferralInteractor$inlined = faceHelpMessageDeferralInteractor;
                VarHandle.storeStoreFence();
                Object objCollect3 = biometricMessageInteractor$special$$inlined$filterIsInstance$1.collect(biometricMessageInteractor$special$$inlined$filterNot$2$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                BiometricMessageInteractor$special$$inlined$filterIsInstance$1 biometricMessageInteractor$special$$inlined$filterIsInstance$12 = (BiometricMessageInteractor$special$$inlined$filterIsInstance$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor$special$$inlined$filterNot$3$2 biometricMessageInteractor$special$$inlined$filterNot$3$2 = new BiometricMessageInteractor$special$$inlined$filterNot$3$2();
                biometricMessageInteractor$special$$inlined$filterNot$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = biometricMessageInteractor$special$$inlined$filterIsInstance$12.collect(biometricMessageInteractor$special$$inlined$filterNot$3$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                Flow flow = this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor biometricMessageInteractor2 = (BiometricMessageInteractor) this.this$0;
                BiometricMessageInteractor$special$$inlined$map$4$2 biometricMessageInteractor$special$$inlined$map$4$2 = new BiometricMessageInteractor$special$$inlined$map$4$2();
                biometricMessageInteractor$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                biometricMessageInteractor$special$$inlined$map$4$2.this$0 = biometricMessageInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect5 = flow.collect(biometricMessageInteractor$special$$inlined$map$4$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            default:
                BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = (BiometricMessageInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                BiometricMessageInteractor biometricMessageInteractor3 = (BiometricMessageInteractor) this.this$0;
                BiometricMessageInteractor$special$$inlined$map$6$2 biometricMessageInteractor$special$$inlined$map$6$2 = new BiometricMessageInteractor$special$$inlined$map$6$2();
                biometricMessageInteractor$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                biometricMessageInteractor$special$$inlined$map$6$2.this$0 = biometricMessageInteractor3;
                VarHandle.storeStoreFence();
                Object objCollect6 = biometricMessageInteractor$special$$inlined$filter$1.collect(biometricMessageInteractor$special$$inlined$map$6$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
        }
    }
}
