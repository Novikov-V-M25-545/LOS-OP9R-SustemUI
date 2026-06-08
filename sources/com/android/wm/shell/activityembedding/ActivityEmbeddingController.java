package com.android.wm.shell.activityembedding;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityEmbeddingController implements Transitions.TransitionHandler {
    ActivityEmbeddingAnimationRunner mAnimationRunner;
    public ArrayMap mTransitionCallbacks;
    Transitions mTransitions;

    public static ActivityEmbeddingController create(Context context, ShellInit shellInit, Transitions transitions) {
        ActivityEmbeddingController activityEmbeddingController = new ActivityEmbeddingController();
        activityEmbeddingController.mTransitionCallbacks = new ArrayMap();
        Objects.requireNonNull(context);
        Objects.requireNonNull(transitions);
        activityEmbeddingController.mTransitions = transitions;
        ActivityEmbeddingAnimationRunner activityEmbeddingAnimationRunner = new ActivityEmbeddingAnimationRunner();
        activityEmbeddingAnimationRunner.mController = activityEmbeddingController;
        ActivityEmbeddingAnimationSpec activityEmbeddingAnimationSpec = new ActivityEmbeddingAnimationSpec();
        activityEmbeddingAnimationSpec.mTransitionAnimation = new TransitionAnimation(context, false, "ActivityEmbeddingAnimSpec");
        activityEmbeddingAnimationSpec.mFastOutExtraSlowInInterpolator = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_extra_slow_in);
        activityEmbeddingAnimationSpec.mLinearInterpolator = new LinearInterpolator();
        VarHandle.storeStoreFence();
        activityEmbeddingAnimationRunner.mAnimationSpec = activityEmbeddingAnimationSpec;
        VarHandle.storeStoreFence();
        activityEmbeddingController.mAnimationRunner = activityEmbeddingAnimationRunner;
        ActivityEmbeddingController$$ExternalSyntheticLambda0 activityEmbeddingController$$ExternalSyntheticLambda0 = new ActivityEmbeddingController$$ExternalSyntheticLambda0();
        activityEmbeddingController$$ExternalSyntheticLambda0.f$0 = activityEmbeddingController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(activityEmbeddingController$$ExternalSyntheticLambda0, activityEmbeddingController);
        VarHandle.storeStoreFence();
        return activityEmbeddingController;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        r8 = r8.getChanges().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        if (r8.hasNext() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ca, code lost:
    
        r0 = ((android.window.TransitionInfo.Change) r8.next()).getAnimationOptions();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d4, code lost:
    
        if (r0 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
    
        if (r0.getType() != 5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00df, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
    
        if (r0.getType() != 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        r0 = r0.getType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ec, code lost:
    
        if (r0 == 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ef, code lost:
    
        if (r0 == 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f2, code lost:
    
        if (r0 == 3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f5, code lost:
    
        if (r0 == 4) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f9, code lost:
    
        if (r0 == 11) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fd, code lost:
    
        if (r0 == 12) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0101, code lost:
    
        if (r0 != 14) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0104, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0106, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0107, code lost:
    
        r0 = !r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0108, code lost:
    
        if (r0 != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean shouldAnimate(android.window.TransitionInfo r8) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.activityembedding.ActivityEmbeddingController.shouldAnimate(android.window.TransitionInfo):boolean");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Animator animator = this.mAnimationRunner.mActiveAnimator;
        if (animator == null) {
            Log.e("ActivityEmbeddingAnimR", "No active ActivityEmbedding animator running but mergeAnimation is trying to cancel one.");
        } else {
            animator.end();
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void setAnimScaleSetting(float f) {
        this.mAnimationRunner.mAnimationSpec.mTransitionAnimationScaleSetting = f;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = 0;
        if (!shouldAnimate(transitionInfo)) {
            return false;
        }
        this.mTransitionCallbacks.put(iBinder, transitionFinishCallback);
        ActivityEmbeddingAnimationRunner activityEmbeddingAnimationRunner = this.mAnimationRunner;
        activityEmbeddingAnimationRunner.getClass();
        ArrayList arrayList = new ArrayList();
        ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda3 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda3 = new ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda3();
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda3.f$0 = activityEmbeddingAnimationRunner;
        activityEmbeddingAnimationRunner$$ExternalSyntheticLambda3.f$1 = iBinder;
        VarHandle.storeStoreFence();
        Animator animatorCreateAnimator = activityEmbeddingAnimationRunner.createAnimator(transitionInfo, transaction, transaction2, activityEmbeddingAnimationRunner$$ExternalSyntheticLambda3, arrayList);
        activityEmbeddingAnimationRunner.mActiveAnimator = animatorCreateAnimator;
        if (arrayList.isEmpty()) {
            transaction.apply();
            animatorCreateAnimator.start();
            return true;
        }
        transaction.apply(true);
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Consumer) obj).accept(transaction3);
        }
        transaction3.apply();
        animatorCreateAnimator.start();
        return true;
    }
}
