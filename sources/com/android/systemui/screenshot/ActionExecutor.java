package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.app.ExitTransitionCoordinator;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import android.window.DesktopExperienceFlags;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionExecutor {
    public static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE = new DesktopExperienceFlags.DesktopExperienceFlag(ActionExecutor$Companion$SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE$1.INSTANCE, true, "com.android.systemui.screenshot_multidisplay_focus_change");
    public CoroutineScope applicationScope;
    public Function0 finishDismiss;
    public ActionIntentExecutor intentExecutor;
    public boolean isPendingSharedTransition;
    public ScreenshotShelfViewProxy viewProxy;
    public Window window;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ActionExecutor$startSharedTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        final /* synthetic */ boolean $overrideTransition;
        final /* synthetic */ UserHandle $user;
        final /* synthetic */ Pair $windowTransition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, UserHandle userHandle, boolean z, Pair pair, Continuation continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$user = userHandle;
            this.$overrideTransition = z;
            this.$windowTransition = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ActionExecutor.this.new AnonymousClass1(this.$intent, this.$user, this.$overrideTransition, this.$windowTransition, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ActionIntentExecutor actionIntentExecutor = ActionExecutor.this.intentExecutor;
                Intent intent = this.$intent;
                UserHandle userHandle = this.$user;
                boolean z = this.$overrideTransition;
                Pair pair = this.$windowTransition;
                ActivityOptions activityOptions = (ActivityOptions) pair.first;
                ExitTransitionCoordinator exitTransitionCoordinator = (ExitTransitionCoordinator) pair.second;
                this.label = 1;
                if (actionIntentExecutor.launchIntent(intent, userHandle, z, activityOptions, exitTransitionCoordinator, this) == coroutineSingletons) {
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

    public final void startSharedTransition(Intent intent, UserHandle userHandle, boolean z) {
        this.isPendingSharedTransition = true;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.viewProxy;
        View viewFindViewById = screenshotShelfViewProxy.view.findViewById(R.id.screenshot_saving_live_region);
        viewFindViewById.setContentDescription("");
        viewFindViewById.setContentDescription("");
        ScreenshotAnimationController screenshotAnimationController = screenshotShelfViewProxy.animationController;
        Animator animator = screenshotAnimationController.animator;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = screenshotAnimationController.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(2);
        screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
        screenshotAnimationController.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        ActionExecutor$createWindowTransition$callbacks$1 actionExecutor$createWindowTransition$callbacks$1 = new ActionExecutor$createWindowTransition$callbacks$1();
        actionExecutor$createWindowTransition$callbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        Pair pairStartSharedElementAnimation = ActivityOptions.startSharedElementAnimation(this.window, actionExecutor$createWindowTransition$callbacks$1, null, new Pair[]{Pair.create(screenshotShelfViewProxy.screenshotPreview, "screenshot_preview_image")});
        if (SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE.isTrue()) {
            ((ActivityOptions) pairStartSharedElementAnimation.first).setLaunchDisplayId(this.window.getContext().getDisplayId());
        }
        pairStartSharedElementAnimation.getClass();
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "ActionExecutor#launchIntentAsync", null, null, new AnonymousClass1(intent, userHandle, z, pairStartSharedElementAnimation, null), 6);
    }
}
