package com.android.systemui.authentication.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ AuthenticationInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AuthenticationInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            boolean Z$0;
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

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
        
            if (r3.emit(r9, r1) != r2) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.authentication.domain.interactor.AuthenticationInteractor r0 = r7.this$0
                com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r0 = r0.repository
                boolean r1 = r9 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L17
                r1 = r9
                com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1 r1 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L17
                int r2 = r2 - r3
                r1.label = r2
                goto L1c
            L17:
                com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1 r1 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1
                r1.<init>(r9)
            L1c:
                java.lang.Object r9 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 2
                r5 = 1
                r6 = 0
                if (r3 == 0) goto L57
                if (r3 == r5) goto L3f
                if (r3 != r4) goto L37
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1 r7 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto La6
            L37:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3f:
                boolean r7 = r1.Z$0
                int r8 = r1.I$0
                java.lang.Object r3 = r1.L$5
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r3 = r1.L$4
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                java.lang.Object r5 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r1.L$1
                com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7e
            L57:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r3 = r7.$this_unsafeFlow
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r7 = r8.booleanValue()
                r1.L$0 = r6
                r1.L$1 = r6
                r1.L$2 = r6
                r1.L$3 = r6
                r1.L$4 = r3
                r1.L$5 = r6
                r8 = 0
                r1.I$0 = r8
                r1.Z$0 = r7
                r1.I$1 = r8
                r1.label = r5
                java.lang.Object r9 = r0.getPinLength(r1)
                if (r9 != r2) goto L7e
                goto La5
            L7e:
                r5 = r9
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                if (r7 == 0) goto L8e
                r0.getClass()
                r7 = 6
                if (r5 != r7) goto L8e
                goto L8f
            L8e:
                r9 = r6
            L8f:
                r1.L$0 = r6
                r1.L$1 = r6
                r1.L$2 = r6
                r1.L$3 = r6
                r1.L$4 = r6
                r1.L$5 = r6
                r1.I$0 = r8
                r1.label = r4
                java.lang.Object r7 = r3.emit(r9, r1)
                if (r7 != r2) goto La6
            La5:
                return r2
            La6:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AuthenticationInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
                AuthenticationInteractor authenticationInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = authenticationInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow2 = this.$this_unsafeTransform$inlined;
                AuthenticationInteractor authenticationInteractor2 = this.this$0;
                AuthenticationInteractor$special$$inlined$map$2$2 authenticationInteractor$special$$inlined$map$2$2 = new AuthenticationInteractor$special$$inlined$map$2$2();
                authenticationInteractor$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                authenticationInteractor$special$$inlined$map$2$2.this$0 = authenticationInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlyStateFlow2.$$delegate_0.collect(authenticationInteractor$special$$inlined$map$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
