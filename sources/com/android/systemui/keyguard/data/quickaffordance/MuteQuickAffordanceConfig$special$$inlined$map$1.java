package com.android.systemui.keyguard.data.quickaffordance;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuteQuickAffordanceConfig$special$$inlined$map$1 implements Flow {
    public /* synthetic */ FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 $this_unsafeTransform$inlined;
    public /* synthetic */ MuteQuickAffordanceConfig this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MuteQuickAffordanceConfig this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1$2$1 r6 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb5
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                java.lang.Integer r7 = (java.lang.Integer) r7
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig r6 = r6.this$0
                android.media.AudioManager r6 = r6.audioManager
                boolean r6 = r6.isVolumeFixed()
                r2 = 2131954938(0x7f130cfa, float:1.954639E38)
                if (r6 == 0) goto L59
                com.android.systemui.keyguard.shared.quickaffordance.ActivationState$Inactive r6 = com.android.systemui.keyguard.shared.quickaffordance.ActivationState.Inactive.INSTANCE$1
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r2)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r6, r7)
                goto L7e
            L59:
                if (r7 != 0) goto L5c
                goto L72
            L5c:
                int r6 = r7.intValue()
                if (r6 != 0) goto L72
                java.lang.Integer r6 = new java.lang.Integer
                r7 = 2131954939(0x7f130cfb, float:1.9546391E38)
                r6.<init>(r7)
                kotlin.Pair r2 = new kotlin.Pair
                com.android.systemui.keyguard.shared.quickaffordance.ActivationState$Active r7 = com.android.systemui.keyguard.shared.quickaffordance.ActivationState.Active.INSTANCE
                r2.<init>(r7, r6)
                goto L7e
            L72:
                com.android.systemui.keyguard.shared.quickaffordance.ActivationState$Inactive r6 = com.android.systemui.keyguard.shared.quickaffordance.ActivationState.Inactive.INSTANCE
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r2)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r6, r7)
            L7e:
                java.lang.Object r6 = r2.component1()
                com.android.systemui.keyguard.shared.quickaffordance.ActivationState r6 = (com.android.systemui.keyguard.shared.quickaffordance.ActivationState) r6
                java.lang.Object r7 = r2.component2()
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible r2 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible
                com.android.systemui.common.shared.model.Icon$Resource r4 = new com.android.systemui.common.shared.model.Icon$Resource
                com.android.systemui.common.shared.model.ContentDescription$Resource r5 = new com.android.systemui.common.shared.model.ContentDescription$Resource
                r5.<init>(r7)
                r7 = 2131232988(0x7f0808dc, float:1.80821E38)
                r4.<init>(r7, r5)
                r2.<init>(r4, r6)
                r6 = 0
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r8.emit(r2, r0)
                if (r6 != r1) goto Lb5
                return r1
            Lb5:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceConfig$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = this.$this_unsafeTransform$inlined;
        MuteQuickAffordanceConfig muteQuickAffordanceConfig = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = muteQuickAffordanceConfig;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
