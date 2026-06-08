package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Animatable {
    public final SpringSpec defaultSpringSpec;
    public final AnimationState internalState;
    public final ParcelableSnapshotMutableState isRunning$delegate;
    public Object lowerBound;
    public AnimationVector lowerBoundVector;
    public final MutatorMutex mutatorMutex;
    public final AnimationVector negativeInfinityBounds;
    public final AnimationVector positiveInfinityBounds;
    public final ParcelableSnapshotMutableState targetValue$delegate;
    public final TwoWayConverterImpl typeConverter;
    public Object upperBound;
    public AnimationVector upperBoundVector;
    public final Object visibilityThreshold;

    /* JADX INFO: renamed from: androidx.compose.animation.core.Animatable$runAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Animation $animation;
        final /* synthetic */ Function1 $block;
        final /* synthetic */ Object $initialVelocity;
        final /* synthetic */ long $startTime;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Animation animation, long j, Function1 function1, Continuation continuation) {
            super(1, continuation);
            this.$initialVelocity = obj;
            this.$animation = animation;
            this.$startTime = j;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return Animatable.this.new AnonymousClass2(this.$initialVelocity, this.$animation, this.$startTime, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnimationState animationState;
            Ref$BooleanRef ref$BooleanRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = Animatable.this;
                    animatable.internalState.velocityVector = (AnimationVector) animatable.typeConverter.convertToVector.invoke(this.$initialVelocity);
                    Animatable.this.targetValue$delegate.setValue(this.$animation.getTargetValue());
                    Animatable.this.isRunning$delegate.setValue(Boolean.TRUE);
                    AnimationState animationState2 = Animatable.this.internalState;
                    AnimationState animationState3 = new AnimationState(animationState2.typeConverter, animationState2.value$delegate.getValue(), AnimationVectorsKt.copy(animationState2.velocityVector), animationState2.lastFrameTimeNanos, Long.MIN_VALUE, animationState2.isRunning);
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    Animation animation = this.$animation;
                    long j = this.$startTime;
                    Animatable animatable2 = Animatable.this;
                    Function1 function1 = this.$block;
                    Animatable$runAnimation$2$$ExternalSyntheticLambda0 animatable$runAnimation$2$$ExternalSyntheticLambda0 = new Animatable$runAnimation$2$$ExternalSyntheticLambda0();
                    animatable$runAnimation$2$$ExternalSyntheticLambda0.f$0 = animatable2;
                    animatable$runAnimation$2$$ExternalSyntheticLambda0.f$1 = animationState3;
                    animatable$runAnimation$2$$ExternalSyntheticLambda0.f$2 = function1;
                    animatable$runAnimation$2$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef2;
                    VarHandle.storeStoreFence();
                    this.L$0 = animationState3;
                    this.L$1 = ref$BooleanRef2;
                    this.label = 1;
                    if (SuspendAnimationKt.animate(animationState3, animation, j, animatable$runAnimation$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    animationState = animationState3;
                    ref$BooleanRef = ref$BooleanRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$BooleanRef = (Ref$BooleanRef) this.L$1;
                    animationState = (AnimationState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                AnimationEndReason animationEndReason = ref$BooleanRef.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
                Animatable.access$endAnimation(Animatable.this);
                AnimationResult animationResult = new AnimationResult();
                animationResult.endState = animationState;
                animationResult.endReason = animationEndReason;
                VarHandle.storeStoreFence();
                return animationResult;
            } catch (CancellationException e) {
                Animatable.access$endAnimation(Animatable.this);
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.Animatable$snapTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05202 extends SuspendLambda implements Function1 {
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05202(Object obj, Continuation continuation) {
            super(1, continuation);
            this.$targetValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return Animatable.this.new C05202(this.$targetValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C05202 c05202 = (C05202) create((Continuation) obj);
            Unit unit = Unit.INSTANCE;
            c05202.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Animatable.access$endAnimation(Animatable.this);
            Object objClampToBounds = Animatable.this.clampToBounds(this.$targetValue);
            Animatable.this.internalState.value$delegate.setValue(objClampToBounds);
            Animatable.this.targetValue$delegate.setValue(objClampToBounds);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.Animatable$stop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05212 extends SuspendLambda implements Function1 {
        int label;

        public C05212(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return Animatable.this.new C05212(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C05212 c05212 = (C05212) create((Continuation) obj);
            Unit unit = Unit.INSTANCE;
            c05212.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Animatable.access$endAnimation(Animatable.this);
            return Unit.INSTANCE;
        }
    }

    public Animatable(Object obj, TwoWayConverterImpl twoWayConverterImpl, Object obj2) {
        this.typeConverter = twoWayConverterImpl;
        this.visibilityThreshold = obj2;
        AnimationState animationState = new AnimationState(twoWayConverterImpl, obj, null, 60);
        this.internalState = animationState;
        this.isRunning$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        this.targetValue$delegate = SnapshotStateKt.mutableStateOf$default(obj);
        MutatorMutex mutatorMutex = new MutatorMutex();
        mutatorMutex.currentMutator = new AtomicReference(null);
        mutatorMutex.mutex = MutexKt.Mutex(false);
        VarHandle.storeStoreFence();
        this.mutatorMutex = mutatorMutex;
        this.defaultSpringSpec = new SpringSpec(3, obj2);
        AnimationVector animationVector = animationState.velocityVector;
        boolean z = animationVector instanceof AnimationVector1D;
        AnimationVector animationVector2 = z ? AnimatableKt.negativeInfinityBounds1D : animationVector instanceof AnimationVector2D ? AnimatableKt.negativeInfinityBounds2D : animationVector instanceof AnimationVector3D ? AnimatableKt.negativeInfinityBounds3D : AnimatableKt.negativeInfinityBounds4D;
        this.negativeInfinityBounds = animationVector2;
        AnimationVector animationVector3 = z ? AnimatableKt.positiveInfinityBounds1D : animationVector instanceof AnimationVector2D ? AnimatableKt.positiveInfinityBounds2D : animationVector instanceof AnimationVector3D ? AnimatableKt.positiveInfinityBounds3D : AnimatableKt.positiveInfinityBounds4D;
        this.positiveInfinityBounds = animationVector3;
        this.lowerBoundVector = animationVector2;
        this.upperBoundVector = animationVector3;
    }

    public static final void access$endAnimation(Animatable animatable) {
        AnimationState animationState = animatable.internalState;
        animationState.velocityVector.reset$animation_core_release();
        animationState.lastFrameTimeNanos = Long.MIN_VALUE;
        animatable.isRunning$delegate.setValue(Boolean.FALSE);
    }

    public static Object animateTo$default(Animatable animatable, Object obj, AnimationSpec animationSpec, Object obj2, Function1 function1, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            animationSpec = animatable.defaultSpringSpec;
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i & 4) != 0) {
            obj2 = animatable.typeConverter.convertFromVector.invoke(animatable.internalState.velocityVector);
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        Object value = animatable.internalState.value$delegate.getValue();
        TwoWayConverterImpl twoWayConverterImpl = animatable.typeConverter;
        return animatable.runAnimation(new TargetBasedAnimation(animationSpec2, twoWayConverterImpl, value, obj, (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj2)), obj2, function1, continuation);
    }

    public final Object clampToBounds(Object obj) {
        if (!Intrinsics.areEqual(this.lowerBoundVector, this.negativeInfinityBounds) || !Intrinsics.areEqual(this.upperBoundVector, this.positiveInfinityBounds)) {
            TwoWayConverterImpl twoWayConverterImpl = this.typeConverter;
            AnimationVector animationVector = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
            int size$animation_core_release = animationVector.getSize$animation_core_release();
            boolean z = false;
            for (int i = 0; i < size$animation_core_release; i++) {
                if (animationVector.get$animation_core_release(i) < this.lowerBoundVector.get$animation_core_release(i) || animationVector.get$animation_core_release(i) > this.upperBoundVector.get$animation_core_release(i)) {
                    animationVector.set$animation_core_release(RangesKt.coerceIn(animationVector.get$animation_core_release(i), this.lowerBoundVector.get$animation_core_release(i), this.upperBoundVector.get$animation_core_release(i)), i);
                    z = true;
                }
            }
            if (z) {
                return twoWayConverterImpl.convertFromVector.invoke(animationVector);
            }
        }
        return obj;
    }

    public final boolean isRunning() {
        return ((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }

    public final Object runAnimation(Animation animation, Object obj, Function1 function1, Continuation continuation) {
        return MutatorMutex.mutate$default(this.mutatorMutex, new AnonymousClass2(obj, animation, this.internalState.lastFrameTimeNanos, function1, null), continuation);
    }

    public final Object snapTo(Object obj, Continuation continuation) {
        Object objMutate$default = MutatorMutex.mutate$default(this.mutatorMutex, new C05202(obj, null), continuation);
        return objMutate$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objMutate$default : Unit.INSTANCE;
    }

    public final Object stop(SuspendLambda suspendLambda) {
        Object objMutate$default = MutatorMutex.mutate$default(this.mutatorMutex, new C05212(null), suspendLambda);
        return objMutate$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objMutate$default : Unit.INSTANCE;
    }

    public final void updateBounds(Object obj, Object obj2) {
        TwoWayConverterImpl twoWayConverterImpl = this.typeConverter;
        AnimationVector animationVector = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        if (animationVector == null) {
            animationVector = this.negativeInfinityBounds;
        }
        AnimationVector animationVector2 = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj2);
        if (animationVector2 == null) {
            animationVector2 = this.positiveInfinityBounds;
        }
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            if (animationVector.get$animation_core_release(i) > animationVector2.get$animation_core_release(i)) {
                PreconditionsKt.throwIllegalStateException("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + animationVector + " is greater than upper bound " + animationVector2 + " on index " + i);
            }
        }
        this.lowerBoundVector = animationVector;
        this.upperBoundVector = animationVector2;
        this.upperBound = obj2;
        this.lowerBound = obj;
        if (isRunning()) {
            return;
        }
        AnimationState animationState = this.internalState;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationState.value$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = animationState.value$delegate;
        Object objClampToBounds = clampToBounds(parcelableSnapshotMutableState.getValue());
        if (Intrinsics.areEqual(objClampToBounds, parcelableSnapshotMutableState2.getValue())) {
            return;
        }
        parcelableSnapshotMutableState2.setValue(objClampToBounds);
    }

    public /* synthetic */ Animatable(Object obj, TwoWayConverterImpl twoWayConverterImpl, Object obj2, String str, int i) {
        this(obj, twoWayConverterImpl, (i & 4) != 0 ? null : obj2);
    }
}
