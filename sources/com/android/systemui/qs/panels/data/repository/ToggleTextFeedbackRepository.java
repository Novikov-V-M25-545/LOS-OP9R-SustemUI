package com.android.systemui.qs.panels.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToggleTextFeedbackRepository extends ExclusiveActivatable {
    public final StateFlowImpl _textFeedback;
    public final AtomicLong seqNumber;
    public final ToggleTextFeedbackRepository$special$$inlined$map$1 textFeedback;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ToggleTextFeedbackRepository.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ToggleTextFeedbackRepository this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            if (((Number) obj).intValue() == 0) {
                StateFlowImpl stateFlowImpl = this.this$0._textFeedback;
                Pair pair = new Pair(TextFeedbackRequestModel.NoFeedback.INSTANCE, -1L);
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, pair);
            }
            return Unit.INSTANCE;
        }
    }

    public ToggleTextFeedbackRepository() {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new Pair(TextFeedbackRequestModel.NoFeedback.INSTANCE, -1L));
        this._textFeedback = stateFlowImplMutableStateFlow;
        ToggleTextFeedbackRepository$special$$inlined$map$1 toggleTextFeedbackRepository$special$$inlined$map$1 = new ToggleTextFeedbackRepository$special$$inlined$map$1();
        toggleTextFeedbackRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        this.textFeedback = toggleTextFeedbackRepository$special$$inlined$map$1;
        this.seqNumber = new AtomicLong(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1 r0 = (com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1 r0 = new com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.StateFlowImpl r5 = r4._textFeedback
            kotlinx.coroutines.flow.StateFlow r5 = r5.getSubscriptionCount()
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2 r2 = new com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2
            r2.<init>()
            r2.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r3
            kotlinx.coroutines.flow.SharedFlowImpl r5 = (kotlinx.coroutines.flow.SharedFlowImpl) r5
            kotlinx.coroutines.flow.SharedFlowImpl.collect$suspendImpl(r5, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
