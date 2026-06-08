package com.android.systemui.bouncer.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.CancellableFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CancellableFlow $this_unsafeTransform$inlined;
    public /* synthetic */ BouncerInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BouncerInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7f
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r6
                com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Sim r2 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Sim.INSTANCE
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
                r2 = 0
                if (r6 == 0) goto L49
            L47:
                r5 = r2
                goto L67
            L49:
                com.android.systemui.bouncer.domain.interactor.BouncerInteractor r5 = r5.this$0
                com.android.systemui.bouncer.data.repository.BouncerRepository r5 = r5.repository
                android.content.Context r6 = r5.applicationContext
                android.content.res.Resources r6 = r6.getResources()
                r4 = 2131034131(0x7f050013, float:1.767877E38)
                boolean r6 = r6.getBoolean(r4)
                if (r6 == 0) goto L47
                com.android.systemui.flags.FeatureFlagsClassicDebug r5 = r5.flags
                com.android.systemui.flags.ResourceBooleanFlag r6 = com.android.systemui.flags.Flags.FULL_SCREEN_USER_SWITCHER
                boolean r5 = r5.isEnabled(r6)
                if (r5 == 0) goto L47
                r5 = r3
            L67:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L7f
                return r1
            L7f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BouncerInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SafeFlow safeFlow = (SafeFlow) this.$this_unsafeTransform$inlined;
                BouncerInteractor bouncerInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = bouncerInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                ReadonlySharedFlow readonlySharedFlow = (ReadonlySharedFlow) this.$this_unsafeTransform$inlined;
                BouncerInteractor bouncerInteractor2 = this.this$0;
                BouncerInteractor$special$$inlined$filter$1$2 bouncerInteractor$special$$inlined$filter$1$2 = new BouncerInteractor$special$$inlined$filter$1$2();
                bouncerInteractor$special$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                bouncerInteractor$special$$inlined$filter$1$2.this$0 = bouncerInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlySharedFlow.$$delegate_0.collect(bouncerInteractor$special$$inlined$filter$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
