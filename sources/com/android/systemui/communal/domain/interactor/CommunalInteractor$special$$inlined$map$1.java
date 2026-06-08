package com.android.systemui.communal.domain.interactor;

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
/* JADX INFO: loaded from: classes.dex */
public final class CommunalInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Object $communalSettingsInteractor$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ CommunalSettingsInteractor $communalSettingsInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1$2$1 r7 = (com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L8a
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                kotlin.Pair r8 = (kotlin.Pair) r8
                java.lang.Object r2 = r8.component1()
                com.android.systemui.keyguard.shared.model.TransitionStep r2 = (com.android.systemui.keyguard.shared.model.TransitionStep) r2
                java.lang.Object r8 = r8.component2()
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = r2.from
                com.android.systemui.keyguard.shared.model.KeyguardState r4 = com.android.systemui.keyguard.shared.model.KeyguardState.GLANCEABLE_HUB
                r5 = 0
                if (r2 != r4) goto L57
                r4 = r3
                goto L58
            L57:
                r4 = r5
            L58:
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.DREAMING
                if (r2 != r6) goto L68
                com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r7 = r7.$communalSettingsInteractor$inlined
                com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl r7 = r7.repository
                boolean r7 = r7.getV2FlagEnabled()
                if (r7 != 0) goto L68
                r7 = r3
                goto L69
            L68:
                r7 = r5
            L69:
                if (r8 == 0) goto L71
                if (r4 != 0) goto L6f
                if (r7 == 0) goto L71
            L6f:
                r7 = r3
                goto L72
            L71:
                r7 = r5
            L72:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                r8 = 0
                r0.L$0 = r8
                r0.L$1 = r8
                r0.L$2 = r8
                r0.L$3 = r8
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto L8a
                return r1
            L8a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ CommunalInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = (FlowKt__ZipKt$combine$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                CommunalSettingsInteractor communalSettingsInteractor = (CommunalSettingsInteractor) this.$communalSettingsInteractor$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$communalSettingsInteractor$inlined = communalSettingsInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                CommunalInteractor communalInteractor = (CommunalInteractor) this.$communalSettingsInteractor$inlined;
                CommunalInteractor$special$$inlined$map$3$2 communalInteractor$special$$inlined$map$3$2 = new CommunalInteractor$special$$inlined$map$3$2();
                communalInteractor$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                communalInteractor$special$$inlined$map$3$2.this$0 = communalInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(communalInteractor$special$$inlined$map$3$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
