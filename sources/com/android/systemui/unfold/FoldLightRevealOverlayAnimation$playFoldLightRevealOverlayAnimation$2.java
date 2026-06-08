package com.android.systemui.unfold;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.SystemProperties;
import android.view.animation.DecelerateInterpolator;
import com.android.systemui.statusbar.LightRevealScrim;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0.controller;
            if (fullscreenLightRevealAnimationController == null) {
                fullscreenLightRevealAnimationController = null;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LightRevealScrim lightRevealScrim = fullscreenLightRevealAnimationController.scrimView;
            if (lightRevealScrim != null) {
                lightRevealScrim.setRevealAmount(animatedFraction);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(1, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.animation.Animator$AnimatorListener, com.android.systemui.unfold.FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.revealProgressValueAnimator.setDuration(SystemProperties.getLong("persist.fold_animation_duration", 200L));
        this.this$0.revealProgressValueAnimator.setInterpolator(new DecelerateInterpolator());
        FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = this.this$0;
        ValueAnimator valueAnimator = foldLightRevealOverlayAnimation.revealProgressValueAnimator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = foldLightRevealOverlayAnimation;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass1);
        final ValueAnimator valueAnimator2 = this.this$0.revealProgressValueAnimator;
        this.label = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl.initCancellability();
        ?? r6 = new AnimatorListenerAdapter() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                valueAnimator2.removeListener(this);
            }
        };
        valueAnimator2.addListener(r6);
        FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 = new FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1();
        foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1.$this_startAndAwaitCompletion = valueAnimator2;
        foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1.$listener = r6;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1);
        valueAnimator2.start();
        Object result = cancellableContinuationImpl.getResult();
        if (result != coroutineSingletons) {
            result = unit;
        }
        return result == coroutineSingletons ? coroutineSingletons : unit;
    }
}
