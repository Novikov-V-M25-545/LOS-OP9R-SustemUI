package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Transition {
    public final SnapshotStateList _animations;
    public final SnapshotStateList _transitions;
    public final ParcelableSnapshotMutableState isSeeking$delegate;
    public final String label;
    public final Transition parentTransition;
    public final MutableTransitionState transitionState;
    public final ParcelableSnapshotMutableState updateChildrenNeeded$delegate;
    public final ParcelableSnapshotMutableState targetState$delegate = SnapshotStateKt.mutableStateOf$default(getCurrentState());
    public final ParcelableSnapshotMutableState segment$delegate = SnapshotStateKt.mutableStateOf$default(new SegmentImpl(getCurrentState(), getCurrentState()));
    public final ParcelableSnapshotMutableLongState _playTimeNanos$delegate = new ParcelableSnapshotMutableLongState(0);
    public final ParcelableSnapshotMutableLongState startTimeNanos$delegate = new ParcelableSnapshotMutableLongState(Long.MIN_VALUE);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeferredAnimation {
        public ParcelableSnapshotMutableState data$delegate;
        public String label;
        public /* synthetic */ Transition this$0;
        public TwoWayConverterImpl typeConverter;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DeferredAnimationData implements State {
            public TransitionAnimationState animation;
            public Lambda targetValueByState;
            public /* synthetic */ DeferredAnimation this$0;
            public Function1 transitionSpec;

            @Override // androidx.compose.runtime.State
            public final Object getValue() {
                updateAnimationStates(this.this$0.this$0.getSegment());
                return this.animation.value$delegate.getValue();
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            public final void updateAnimationStates(Segment segment) {
                TransitionAnimationState transitionAnimationState = this.animation;
                Object objInvoke = this.targetValueByState.invoke(segment.getTargetState());
                if (this.this$0.this$0.isSeeking()) {
                    transitionAnimationState.updateInitialAndTargetValue$animation_core_release(this.targetValueByState.invoke(segment.getInitialState()), objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segment));
                } else {
                    transitionAnimationState.updateTargetValue$animation_core_release(objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segment));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final DeferredAnimationData animate(Function1 function1, Function1 function12) {
            TwoWayConverterImpl twoWayConverterImpl = this.typeConverter;
            Transition transition = this.this$0;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.data$delegate;
            DeferredAnimationData deferredAnimationData = (DeferredAnimationData) parcelableSnapshotMutableState.getValue();
            if (deferredAnimationData == null) {
                Object objInvoke = function12.invoke(transition.getCurrentState());
                AnimationVector animationVector = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(function12.invoke(transition.getCurrentState()));
                animationVector.reset$animation_core_release();
                TransitionAnimationState transitionAnimationState = transition.new TransitionAnimationState(objInvoke, animationVector, twoWayConverterImpl);
                deferredAnimationData = new DeferredAnimationData();
                deferredAnimationData.this$0 = this;
                deferredAnimationData.animation = transitionAnimationState;
                deferredAnimationData.transitionSpec = function1;
                deferredAnimationData.targetValueByState = (Lambda) function12;
                VarHandle.storeStoreFence();
                parcelableSnapshotMutableState.setValue(deferredAnimationData);
                transition._animations.add(transitionAnimationState);
            }
            deferredAnimationData.targetValueByState = (Lambda) function12;
            deferredAnimationData.transitionSpec = function1;
            deferredAnimationData.updateAnimationStates(transition.getSegment());
            return deferredAnimationData;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Segment {
        Object getInitialState();

        Object getTargetState();

        default boolean isTransitioningTo(Object obj, Object obj2) {
            return obj.equals(getInitialState()) && obj2.equals(getTargetState());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SegmentImpl implements Segment {
        public final Object initialState;
        public final Object targetState;

        public SegmentImpl(Object obj, Object obj2) {
            this.initialState = obj;
            this.targetState = obj2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) obj;
            return Intrinsics.areEqual(this.initialState, segment.getInitialState()) && Intrinsics.areEqual(this.targetState, segment.getTargetState());
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public final Object getInitialState() {
            return this.initialState;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        public final Object getTargetState() {
            return this.targetState;
        }

        public final int hashCode() {
            Object obj = this.initialState;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            Object obj2 = this.targetState;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionAnimationState implements State {
        public final ParcelableSnapshotMutableState animation$delegate;
        public final ParcelableSnapshotMutableState animationSpec$delegate;
        public final ParcelableSnapshotMutableLongState durationNanos$delegate;
        public final SpringSpec interruptionSpec;
        public final ParcelableSnapshotMutableState isFinished$delegate;
        public boolean isSeeking;
        public final ParcelableSnapshotMutableFloatState resetSnapValue$delegate;
        public final ParcelableSnapshotMutableState targetValue$delegate;
        public final TwoWayConverterImpl typeConverter;
        public boolean useOnlyInitialValue;
        public final ParcelableSnapshotMutableState value$delegate;
        public AnimationVector velocityVector;

        public TransitionAnimationState(Object obj, AnimationVector animationVector, TwoWayConverterImpl twoWayConverterImpl) {
            this.typeConverter = twoWayConverterImpl;
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(obj);
            this.targetValue$delegate = parcelableSnapshotMutableStateMutableStateOf$default;
            Object objInvoke = null;
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7));
            this.animationSpec$delegate = parcelableSnapshotMutableStateMutableStateOf$default2;
            this.animation$delegate = SnapshotStateKt.mutableStateOf$default(new TargetBasedAnimation((FiniteAnimationSpec) parcelableSnapshotMutableStateMutableStateOf$default2.getValue(), twoWayConverterImpl, obj, parcelableSnapshotMutableStateMutableStateOf$default.getValue(), animationVector));
            this.isFinished$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
            this.resetSnapValue$delegate = new ParcelableSnapshotMutableFloatState(-1.0f);
            this.value$delegate = SnapshotStateKt.mutableStateOf$default(obj);
            this.velocityVector = animationVector;
            this.durationNanos$delegate = new ParcelableSnapshotMutableLongState(getAnimation().getDurationNanos());
            Float f = (Float) VisibilityThresholdsKt.VisibilityThresholdMap.get(twoWayConverterImpl);
            if (f != null) {
                float fFloatValue = f.floatValue();
                AnimationVector animationVector2 = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
                int size$animation_core_release = animationVector2.getSize$animation_core_release();
                for (int i = 0; i < size$animation_core_release; i++) {
                    animationVector2.set$animation_core_release(fFloatValue, i);
                }
                objInvoke = this.typeConverter.convertFromVector.invoke(animationVector2);
            }
            this.interruptionSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, objInvoke, 3);
        }

        public final TargetBasedAnimation getAnimation() {
            return (TargetBasedAnimation) this.animation$delegate.getValue();
        }

        @Override // androidx.compose.runtime.State
        public final Object getValue() {
            return this.value$delegate.getValue();
        }

        public final void seekTo$animation_core_release() {
            if (this.resetSnapValue$delegate.getFloatValue() == -1.0f) {
                this.isSeeking = true;
                boolean zAreEqual = Intrinsics.areEqual(getAnimation().mutableTargetValue, getAnimation().mutableInitialValue);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.value$delegate;
                if (zAreEqual) {
                    parcelableSnapshotMutableState.setValue(getAnimation().mutableTargetValue);
                } else {
                    parcelableSnapshotMutableState.setValue(getAnimation().getValueFromNanos(0L));
                    this.velocityVector = getAnimation().getVelocityVectorFromNanos(0L);
                }
            }
        }

        public final String toString() {
            return "current value: " + this.value$delegate.getValue() + ", target: " + this.targetValue$delegate.getValue() + ", spec: " + ((FiniteAnimationSpec) this.animationSpec$delegate.getValue());
        }

        public final void updateAnimation(Object obj, boolean z) {
            AnimationSpec animationSpec;
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.durationNanos$delegate;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.targetValue$delegate;
            boolean zAreEqual = Intrinsics.areEqual((Object) null, parcelableSnapshotMutableState.getValue());
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.animation$delegate;
            FiniteAnimationSpec finiteAnimationSpec = this.interruptionSpec;
            if (zAreEqual) {
                parcelableSnapshotMutableState2.setValue(new TargetBasedAnimation(finiteAnimationSpec, this.typeConverter, obj, obj, this.velocityVector.newVector$animation_core_release()));
                this.useOnlyInitialValue = true;
                parcelableSnapshotMutableLongState.setLongValue(getAnimation().getDurationNanos());
                return;
            }
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.animationSpec$delegate;
            if (!z || this.isSeeking || (((FiniteAnimationSpec) parcelableSnapshotMutableState3.getValue()) instanceof SpringSpec)) {
                finiteAnimationSpec = (FiniteAnimationSpec) parcelableSnapshotMutableState3.getValue();
            }
            Transition transition = Transition.this;
            long playTimeNanos = transition.getPlayTimeNanos();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = transition.updateChildrenNeeded$delegate;
            long jMax = 0;
            if (playTimeNanos <= 0) {
                animationSpec = finiteAnimationSpec;
            } else {
                long playTimeNanos2 = transition.getPlayTimeNanos();
                StartDelayAnimationSpec startDelayAnimationSpec = new StartDelayAnimationSpec();
                startDelayAnimationSpec.animationSpec = finiteAnimationSpec;
                startDelayAnimationSpec.startDelayNanos = playTimeNanos2;
                VarHandle.storeStoreFence();
                animationSpec = startDelayAnimationSpec;
            }
            parcelableSnapshotMutableState2.setValue(new TargetBasedAnimation(animationSpec, this.typeConverter, obj, parcelableSnapshotMutableState.getValue(), this.velocityVector));
            parcelableSnapshotMutableLongState.setLongValue(getAnimation().getDurationNanos());
            this.useOnlyInitialValue = false;
            parcelableSnapshotMutableState4.setValue(Boolean.TRUE);
            if (transition.isSeeking()) {
                SnapshotStateList snapshotStateList = transition._animations;
                int size = snapshotStateList.size();
                for (int i = 0; i < size; i++) {
                    TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList.get(i);
                    jMax = Math.max(jMax, transitionAnimationState.durationNanos$delegate.getLongValue());
                    transitionAnimationState.seekTo$animation_core_release();
                }
                parcelableSnapshotMutableState4.setValue(Boolean.FALSE);
            }
        }

        public final void updateInitialAndTargetValue$animation_core_release(Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec) {
            this.targetValue$delegate.setValue(obj2);
            this.animationSpec$delegate.setValue(finiteAnimationSpec);
            if (Intrinsics.areEqual(getAnimation().mutableInitialValue, obj) && Intrinsics.areEqual(getAnimation().mutableTargetValue, obj2)) {
                return;
            }
            updateAnimation(obj, false);
        }

        public final void updateTargetValue$animation_core_release(Object obj, FiniteAnimationSpec finiteAnimationSpec) {
            if (this.useOnlyInitialValue && Intrinsics.areEqual(obj, (Object) null)) {
                return;
            }
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.targetValue$delegate;
            boolean zAreEqual = Intrinsics.areEqual(parcelableSnapshotMutableState.getValue(), obj);
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.resetSnapValue$delegate;
            if (zAreEqual && parcelableSnapshotMutableFloatState.getFloatValue() == -1.0f) {
                return;
            }
            parcelableSnapshotMutableState.setValue(obj);
            this.animationSpec$delegate.setValue(finiteAnimationSpec);
            float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.value$delegate;
            Object value = floatValue == -3.0f ? obj : parcelableSnapshotMutableState2.getValue();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.isFinished$delegate;
            updateAnimation(value, !((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue());
            parcelableSnapshotMutableState3.setValue(Boolean.valueOf(parcelableSnapshotMutableFloatState.getFloatValue() == -3.0f));
            if (parcelableSnapshotMutableFloatState.getFloatValue() >= 0.0f) {
                parcelableSnapshotMutableState2.setValue(getAnimation().getValueFromNanos((long) (parcelableSnapshotMutableFloatState.getFloatValue() * getAnimation().getDurationNanos())));
            } else if (parcelableSnapshotMutableFloatState.getFloatValue() == -3.0f) {
                parcelableSnapshotMutableState2.setValue(obj);
            }
            this.useOnlyInitialValue = false;
            parcelableSnapshotMutableFloatState.setFloatValue(-1.0f);
        }
    }

    public Transition(MutableTransitionState mutableTransitionState, Transition transition, String str) {
        this.transitionState = mutableTransitionState;
        this.parentTransition = transition;
        this.label = str;
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this._animations = new SnapshotStateList();
        this._transitions = new SnapshotStateList();
        this.isSeeking$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        Transition$$ExternalSyntheticLambda0 transition$$ExternalSyntheticLambda0 = new Transition$$ExternalSyntheticLambda0(1);
        transition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SnapshotStateKt.derivedStateOf(transition$$ExternalSyntheticLambda0);
        mutableTransitionState.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void animateTo$animation_core_release(java.lang.Object r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.Transition.animateTo$animation_core_release(java.lang.Object, androidx.compose.runtime.Composer, int):void");
    }

    public final long calculateTotalDurationNanos() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((TransitionAnimationState) snapshotStateList.get(i)).durationNanos$delegate.getLongValue());
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((Transition) snapshotStateList2.get(i2)).calculateTotalDurationNanos());
        }
        return jMax;
    }

    public final Object getCurrentState() {
        return this.transitionState.currentState$delegate.getValue();
    }

    public final boolean getHasInitialValueAnimations() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((TransitionAnimationState) snapshotStateList.get(i)).getClass();
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((Transition) snapshotStateList2.get(i2)).getHasInitialValueAnimations()) {
                return true;
            }
        }
        return false;
    }

    public final long getPlayTimeNanos() {
        Transition transition = this.parentTransition;
        return transition != null ? transition.getPlayTimeNanos() : this._playTimeNanos$delegate.getLongValue();
    }

    public final Segment getSegment() {
        return (Segment) this.segment$delegate.getValue();
    }

    public final boolean isRunning() {
        return this.startTimeNanos$delegate.getLongValue() != Long.MIN_VALUE;
    }

    public final boolean isSeeking() {
        return ((Boolean) this.isSeeking$delegate.getValue()).booleanValue();
    }

    public final void onFrame$animation_core_release(long j, boolean z) {
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.startTimeNanos$delegate;
        long longValue = parcelableSnapshotMutableLongState.getLongValue();
        MutableTransitionState mutableTransitionState = this.transitionState;
        if (longValue == Long.MIN_VALUE) {
            parcelableSnapshotMutableLongState.setLongValue(j);
            mutableTransitionState.isRunning$delegate.setValue(Boolean.TRUE);
        } else if (!((Boolean) mutableTransitionState.isRunning$delegate.getValue()).booleanValue()) {
            mutableTransitionState.isRunning$delegate.setValue(Boolean.TRUE);
        }
        this.updateChildrenNeeded$delegate.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList.get(i);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transitionAnimationState.isFinished$delegate;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transitionAnimationState.isFinished$delegate;
            if (!((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                long durationNanos = z ? transitionAnimationState.getAnimation().getDurationNanos() : j;
                transitionAnimationState.value$delegate.setValue(transitionAnimationState.getAnimation().getValueFromNanos(durationNanos));
                transitionAnimationState.velocityVector = transitionAnimationState.getAnimation().getVelocityVectorFromNanos(durationNanos);
                if (transitionAnimationState.getAnimation().isFinishedFromNanos(durationNanos)) {
                    parcelableSnapshotMutableState2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition transition = (Transition) snapshotStateList2.get(i2);
            if (!Intrinsics.areEqual(transition.targetState$delegate.getValue(), transition.getCurrentState())) {
                transition.onFrame$animation_core_release(j, z);
            }
            if (!Intrinsics.areEqual(transition.targetState$delegate.getValue(), transition.getCurrentState())) {
                z2 = false;
            }
        }
        if (z2) {
            onTransitionEnd$animation_core_release();
        }
    }

    public final void onTransitionEnd$animation_core_release() {
        this.startTimeNanos$delegate.setLongValue(Long.MIN_VALUE);
        MutableTransitionState mutableTransitionState = this.transitionState;
        if (mutableTransitionState instanceof MutableTransitionState) {
            mutableTransitionState.currentState$delegate.setValue(this.targetState$delegate.getValue());
        }
        if (this.parentTransition == null) {
            this._playTimeNanos$delegate.setLongValue(0L);
        }
        mutableTransitionState.isRunning$delegate.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((Transition) snapshotStateList.get(i)).onTransitionEnd$animation_core_release();
        }
    }

    public final void seek(Object obj, Object obj2) {
        this.startTimeNanos$delegate.setLongValue(Long.MIN_VALUE);
        MutableTransitionState mutableTransitionState = this.transitionState;
        mutableTransitionState.isRunning$delegate.setValue(Boolean.FALSE);
        boolean zIsSeeking = isSeeking();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.targetState$delegate;
        if (!zIsSeeking || !Intrinsics.areEqual(getCurrentState(), obj) || !Intrinsics.areEqual(parcelableSnapshotMutableState.getValue(), obj2)) {
            if (!Intrinsics.areEqual(getCurrentState(), obj) && (mutableTransitionState instanceof MutableTransitionState)) {
                mutableTransitionState.currentState$delegate.setValue(obj);
            }
            parcelableSnapshotMutableState.setValue(obj2);
            this.isSeeking$delegate.setValue(Boolean.TRUE);
            this.segment$delegate.setValue(new SegmentImpl(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) snapshotStateList.get(i);
            if (transition.isSeeking()) {
                transition.seek(transition.getCurrentState(), transition.targetState$delegate.getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this._animations;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((TransitionAnimationState) snapshotStateList2.get(i2)).seekTo$animation_core_release();
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((TransitionAnimationState) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }

    public final void updateTarget$animation_core_release(Object obj) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.targetState$delegate;
        if (Intrinsics.areEqual(parcelableSnapshotMutableState.getValue(), obj)) {
            return;
        }
        this.segment$delegate.setValue(new SegmentImpl(parcelableSnapshotMutableState.getValue(), obj));
        if (!Intrinsics.areEqual(getCurrentState(), parcelableSnapshotMutableState.getValue())) {
            this.transitionState.currentState$delegate.setValue(parcelableSnapshotMutableState.getValue());
        }
        parcelableSnapshotMutableState.setValue(obj);
        if (!isRunning()) {
            this.updateChildrenNeeded$delegate.setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            ((TransitionAnimationState) snapshotStateList.get(i)).resetSnapValue$delegate.setFloatValue(-2.0f);
        }
    }
}
