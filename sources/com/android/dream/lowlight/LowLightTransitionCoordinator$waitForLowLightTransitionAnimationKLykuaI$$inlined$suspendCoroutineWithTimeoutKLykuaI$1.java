package com.android.dream.lowlight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.android.app.animation.Interpolators;
import com.android.dream.lowlight.util.TruncatedInterpolator;
import com.android.systemui.dreams.DreamOverlayAnimationsController;
import com.android.systemui.dreams.DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1;
import com.android.systemui.dreams.DreamOverlayContainerViewController;
import com.android.systemui.log.core.Logger;
import com.android.systemui.lowlightclock.LowLightClockDreamService;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.android.dream.lowlight.LowLightTransitionCoordinator$waitForLowLightTransitionAnimation-KLykuaI$$inlined$suspendCoroutineWithTimeout-KLykuaI$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $entering$inlined;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ LowLightTransitionCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(Continuation continuation, boolean z, LowLightTransitionCoordinator lowLightTransitionCoordinator) {
        super(2, continuation);
        this.$entering$inlined = z;
        this.this$0 = lowLightTransitionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(continuation, this.$entering$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CancellableContinuationImpl cancellableContinuationImpl;
        LowLightClockDreamService lowLightClockDreamService;
        final CancellableContinuationImpl cancellableContinuationImpl2;
        DreamOverlayContainerViewController dreamOverlayContainerViewController;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl3 = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl3.initCancellability();
        boolean z = this.$entering$inlined;
        Animator animator = null;
        if (!z || (dreamOverlayContainerViewController = this.this$0.mLowLightEnterListener) == null) {
            cancellableContinuationImpl = cancellableContinuationImpl3;
            if (!z && (lowLightClockDreamService = this.this$0.mLowLightExitListener) != null) {
                Animator animatorProvideAnimationOut = lowLightClockDreamService.mAnimationProvider.provideAnimationOut(lowLightClockDreamService.mTextClock, lowLightClockDreamService.mChargingStatusTextView);
                lowLightClockDreamService.mAnimationOut = animatorProvideAnimationOut;
                animatorProvideAnimationOut.start();
                animator = lowLightClockDreamService.mAnimationOut;
            }
        } else {
            DreamOverlayAnimationsController dreamOverlayAnimationsController = dreamOverlayContainerViewController.mDreamOverlayAnimationsController;
            dreamOverlayAnimationsController.cancelAnimations();
            AnimatorSet animatorSet = new AnimatorSet();
            long j = dreamOverlayAnimationsController.mDreamInComplicationsAnimDurationMs;
            cancellableContinuationImpl = cancellableContinuationImpl3;
            Map map = dreamOverlayAnimationsController.mCurrentAlphaAtPosition;
            Float fValueOf = Float.valueOf(1.0f);
            animatorSet.playTogether(DreamOverlayAnimationsController.translationYAnimator$default(dreamOverlayAnimationsController, 0.0f, -dreamOverlayAnimationsController.mDreamInTranslationYDistance, j, new TruncatedInterpolator(Interpolators.EMPHASIZED, dreamOverlayAnimationsController.mDreamInTranslationYDurationMs, j), 16), DreamOverlayAnimationsController.alphaAnimator$default(dreamOverlayAnimationsController, ((Number) map.getOrDefault(2, fValueOf)).floatValue(), 0.0f, dreamOverlayAnimationsController.mDreamInComplicationsAnimDurationMs, 2, null, 32), DreamOverlayAnimationsController.alphaAnimator$default(dreamOverlayAnimationsController, ((Number) dreamOverlayAnimationsController.mCurrentAlphaAtPosition.getOrDefault(1, fValueOf)).floatValue(), 0.0f, dreamOverlayAnimationsController.mDreamInComplicationsAnimDurationMs, 1, null, 32));
            DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(0);
            dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1.this$0 = dreamOverlayAnimationsController;
            VarHandle.storeStoreFence();
            animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1);
            DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(3);
            dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12.this$0 = dreamOverlayAnimationsController;
            VarHandle.storeStoreFence();
            animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12);
            animatorSet.start();
            Logger.d$default(dreamOverlayAnimationsController.logger, "Dream overlay exit animations started.", null, 2, null);
            dreamOverlayAnimationsController.mAnimator = animatorSet;
            dreamOverlayAnimationsController.mOverlayStateController.modifyState(2, 8);
            animator = (AnimatorSet) dreamOverlayAnimationsController.mAnimator;
        }
        if (animator == null) {
            cancellableContinuationImpl2 = cancellableContinuationImpl;
            cancellableContinuationImpl2.resumeWith(Unit.INSTANCE);
        } else {
            cancellableContinuationImpl2 = cancellableContinuationImpl;
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.dream.lowlight.LowLightTransitionCoordinator$waitForLowLightTransitionAnimation$2$listener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    cancellableContinuationImpl2.cancel(null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    cancellableContinuationImpl2.resumeWith(Unit.INSTANCE);
                }
            });
        }
        Object result = cancellableContinuationImpl2.getResult();
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
