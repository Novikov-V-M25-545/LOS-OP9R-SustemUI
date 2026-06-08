package com.android.mechanics;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ReferentialEqualityPolicy;
import com.android.mechanics.haptics.HapticPlayer;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.SegmentData;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionValue implements FloatState {
    public final ObservableComputations impl;

    /* JADX INFO: renamed from: com.android.mechanics.MotionValue$keepRunningWhile$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $continueRunning;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$continueRunning = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MotionValue.this.new AnonymousClass2(this.$continueRunning, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionValue motionValue = MotionValue.this;
                ObservableComputations observableComputations = motionValue.impl;
                Function1 function1 = this.$continueRunning;
                MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0 motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0 = new MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0();
                motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0.f$0 = function1;
                motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0.f$1 = motionValue;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (observableComputations.keepRunning(motionValue$keepRunningWhile$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public MotionValue(Function0 function0, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, PropertyReference0Impl propertyReference0Impl, String str, float f, int i) {
        str = (i & 8) != 0 ? null : str;
        f = (i & 16) != 0 ? 0.01f : f;
        HapticPlayer.Companion.getClass();
        ObservableComputations observableComputations = new ObservableComputations();
        observableComputations.inputProvider = function0;
        observableComputations.gestureContext = mutableDragOffsetGestureContext;
        observableComputations.specProvider = propertyReference0Impl;
        observableComputations.stableThreshold = f;
        observableComputations.label = str;
        observableComputations.hapticPlayer = HapticPlayer.Companion.NoPlayer;
        observableComputations.currentAnimationTimeNanos$delegate = new ParcelableSnapshotMutableLongState(-1L);
        observableComputations.lastHapticsTimeNanos$delegate = new ParcelableSnapshotMutableLongState(-1L);
        SegmentData segmentDataSegmentAtInput = observableComputations.getSpec().segmentAtInput(observableComputations.getCurrentInput(), mutableDragOffsetGestureContext.getDirection());
        ReferentialEqualityPolicy referentialEqualityPolicy = ReferentialEqualityPolicy.INSTANCE;
        observableComputations.lastSegment$delegate = new ParcelableSnapshotMutableState(segmentDataSegmentAtInput, referentialEqualityPolicy);
        observableComputations._lastGuaranteeStatePacked$delegate = new ParcelableSnapshotMutableLongState(GuaranteeState.Inactive);
        observableComputations.lastAnimation$delegate = new ParcelableSnapshotMutableState(DiscontinuityAnimation.None, referentialEqualityPolicy);
        observableComputations._lastSpringStatePacked$delegate = new ParcelableSnapshotMutableLongState(observableComputations.getLastAnimation().springStartState);
        observableComputations.lastFrameTimeNanos$delegate = new ParcelableSnapshotMutableLongState(-1L);
        observableComputations.lastInput$delegate = new ParcelableSnapshotMutableFloatState(observableComputations.getCurrentInput());
        observableComputations.lastGestureDragOffset$delegate = new ParcelableSnapshotMutableFloatState(mutableDragOffsetGestureContext.getDragOffset());
        VarHandle.storeStoreFence();
        this.impl = observableComputations;
        new AtomicInteger(0);
    }

    @Override // androidx.compose.runtime.FloatState
    public final float getFloatValue() {
        return this.impl.getComputedOutput();
    }

    public final Object keepRunningWhile(Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        Object objWithContext = BuildersKt.withContext(new CoroutineName(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("MotionValue(", this.impl.label, ")")), new AnonymousClass2(function1, null), continuationImpl);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
