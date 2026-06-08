package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultFlingBehavior implements FlingBehavior {
    public DecayAnimationSpecImpl flingDecay;
    public final ScrollableKt$DefaultScrollMotionDurationScale$1 motionDurationScale;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ ScrollScope $this_performFling;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DefaultFlingBehavior this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, Continuation continuation) {
            super(2, continuation);
            this.$initialVelocity = f;
            this.this$0 = defaultFlingBehavior;
            this.$this_performFling = scrollScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f;
            Ref$FloatRef ref$FloatRef;
            AnimationState animationState;
            DecayAnimationSpecImpl decayAnimationSpecImpl;
            DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Math.abs(this.$initialVelocity) > 1.0f) {
                    Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                    ref$FloatRef2.element = this.$initialVelocity;
                    Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                    AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(28, 0.0f, this.$initialVelocity);
                    try {
                        DefaultFlingBehavior defaultFlingBehavior = this.this$0;
                        decayAnimationSpecImpl = defaultFlingBehavior.flingDecay;
                        ScrollScope scrollScope = this.$this_performFling;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 = new DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0();
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$0 = ref$FloatRef3;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$1 = scrollScope;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$2 = ref$FloatRef2;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$3 = defaultFlingBehavior;
                        VarHandle.storeStoreFence();
                        this.L$0 = ref$FloatRef2;
                        this.L$1 = animationStateAnimationState$default;
                        this.label = 1;
                    } catch (CancellationException unused) {
                        ref$FloatRef = ref$FloatRef2;
                        animationState = animationStateAnimationState$default;
                        ref$FloatRef.element = ((Number) animationState.getVelocity()).floatValue();
                    }
                    if (SuspendAnimationKt.animateDecay(animationStateAnimationState$default, decayAnimationSpecImpl, false, defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$FloatRef = ref$FloatRef2;
                    f = ref$FloatRef.element;
                } else {
                    f = this.$initialVelocity;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.L$1;
                ref$FloatRef = (Ref$FloatRef) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused2) {
                    ref$FloatRef.element = ((Number) animationState.getVelocity()).floatValue();
                }
                f = ref$FloatRef.element;
            }
            return new Float(f);
        }
    }

    public DefaultFlingBehavior(DecayAnimationSpecImpl decayAnimationSpecImpl) {
        ScrollableKt$DefaultScrollMotionDurationScale$1 scrollableKt$DefaultScrollMotionDurationScale$1 = ScrollableKt.DefaultScrollMotionDurationScale;
        this.flingDecay = decayAnimationSpecImpl;
        this.motionDurationScale = scrollableKt$DefaultScrollMotionDurationScale$1;
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public final Object performFling(ScrollScope scrollScope, float f, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.motionDurationScale, new AnonymousClass2(f, this, scrollScope, null), continuationImpl);
    }
}
