package com.android.systemui.bouncer.domain.interactor;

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
public final class BouncerActionButtonInteractor$special$$inlined$map$3 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2$1, reason: invalid class name */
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
                boolean r5 = r6 instanceof com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r5 == 0) goto L13
                r5 = r6
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2$1 r5 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r5
                int r0 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r0 & r1
                if (r2 == 0) goto L13
                int r0 = r0 - r1
                r5.label = r0
                goto L18
            L13:
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2$1 r5 = new com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2$1
                r5.<init>(r6)
            L18:
                java.lang.Object r6 = r5.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 1
                if (r1 == 0) goto L39
                if (r1 != r3) goto L31
                java.lang.Object r4 = r5.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r5.L$1
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3$2$1 r4 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                return r2
            L31:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L39:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                r6 = 0
                r5.L$0 = r6
                r5.L$1 = r6
                r5.L$2 = r6
                r5.L$3 = r6
                r6 = 0
                r5.I$0 = r6
                r5.label = r3
                java.lang.Object r4 = r4.emit(r2, r5)
                if (r4 != r0) goto L53
                return r0
            L53:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
