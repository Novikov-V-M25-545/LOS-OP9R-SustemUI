package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r7 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2$1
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
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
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
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                r6.getClass()
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r4
                java.lang.Object r5 = r5.emit(r3, r0)
                if (r5 != r1) goto L58
                return r1
            L58:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardDismissInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                KeyguardDismissInteractor$special$$inlined$filter$1 keyguardDismissInteractor$special$$inlined$filter$1 = (KeyguardDismissInteractor$special$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                KeyguardDismissInteractor$special$$inlined$map$2$2 keyguardDismissInteractor$special$$inlined$map$2$2 = new KeyguardDismissInteractor$special$$inlined$map$2$2();
                keyguardDismissInteractor$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = keyguardDismissInteractor$special$$inlined$filter$1.collect(keyguardDismissInteractor$special$$inlined$map$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            case 2:
                KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$2 = (KeyguardDismissInteractor$special$$inlined$filter$2) this.$this_unsafeTransform$inlined;
                KeyguardDismissInteractor$special$$inlined$map$3$2 keyguardDismissInteractor$special$$inlined$map$3$2 = new KeyguardDismissInteractor$special$$inlined$map$3$2();
                keyguardDismissInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = keyguardDismissInteractor$special$$inlined$filter$2.collect(keyguardDismissInteractor$special$$inlined$map$3$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
            case 3:
                KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$22 = (KeyguardDismissInteractor$special$$inlined$filter$2) this.$this_unsafeTransform$inlined;
                KeyguardDismissInteractor$special$$inlined$map$4$2 keyguardDismissInteractor$special$$inlined$map$4$2 = new KeyguardDismissInteractor$special$$inlined$map$4$2();
                keyguardDismissInteractor$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = keyguardDismissInteractor$special$$inlined$filter$22.collect(keyguardDismissInteractor$special$$inlined$map$4$2, continuation);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : unit;
            case 4:
                KeyguardDismissInteractor$special$$inlined$filter$4 keyguardDismissInteractor$special$$inlined$filter$4 = (KeyguardDismissInteractor$special$$inlined$filter$4) this.$this_unsafeTransform$inlined;
                KeyguardDismissInteractor$special$$inlined$map$5$2 keyguardDismissInteractor$special$$inlined$map$5$2 = new KeyguardDismissInteractor$special$$inlined$map$5$2();
                keyguardDismissInteractor$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = keyguardDismissInteractor$special$$inlined$filter$4.collect(keyguardDismissInteractor$special$$inlined$map$5$2, continuation);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : unit;
            default:
                KeyguardDismissInteractor$special$$inlined$filter$4 keyguardDismissInteractor$special$$inlined$filter$42 = (KeyguardDismissInteractor$special$$inlined$filter$4) this.$this_unsafeTransform$inlined;
                KeyguardDismissInteractor$special$$inlined$map$6$2 keyguardDismissInteractor$special$$inlined$map$6$2 = new KeyguardDismissInteractor$special$$inlined$map$6$2();
                keyguardDismissInteractor$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = keyguardDismissInteractor$special$$inlined$filter$42.collect(keyguardDismissInteractor$special$$inlined$map$6$2, continuation);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : unit;
        }
    }
}
