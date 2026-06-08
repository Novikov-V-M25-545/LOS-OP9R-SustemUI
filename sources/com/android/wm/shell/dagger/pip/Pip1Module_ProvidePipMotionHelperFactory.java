package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.graphics.Rect;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.pip.phone.PipMotionHelper;
import com.android.wm.shell.pip.phone.PipMotionHelper$$ExternalSyntheticLambda0;
import com.android.wm.shell.pip.phone.PipMotionHelper$$ExternalSyntheticLambda3;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1Module_ProvidePipMotionHelperFactory implements Provider {
    public static PipMotionHelper providePipMotionHelper(Context context, ShellExecutor shellExecutor, PipBoundsState pipBoundsState, PipTaskOrganizer pipTaskOrganizer, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, PipTransitionController pipTransitionController, FloatingContentCoordinator floatingContentCoordinator, Optional optional) {
        PipMotionHelper pipMotionHelper = new PipMotionHelper();
        pipMotionHelper.mFloatingAllowedArea = new Rect();
        pipMotionHelper.mSpringConfig = new PhysicsAnimator.SpringConfig(700.0f, 1.0f);
        pipMotionHelper.mAnimateToDismissSpringConfig = new PhysicsAnimator.SpringConfig(1500.0f, 1.0f);
        pipMotionHelper.mCatchUpSpringConfig = new PhysicsAnimator.SpringConfig(5000.0f, 1.0f);
        pipMotionHelper.mConflictResolutionSpringConfig = new PhysicsAnimator.SpringConfig(200.0f, 1.0f);
        PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0(1);
        pipMotionHelper$$ExternalSyntheticLambda0.f$0 = pipMotionHelper;
        VarHandle.storeStoreFence();
        pipMotionHelper.mUpdateBoundsCallback = pipMotionHelper$$ExternalSyntheticLambda0;
        pipMotionHelper.mSpringingToTouch = false;
        pipMotionHelper.mDismissalPending = false;
        PipMotionHelper.AnonymousClass1 anonymousClass1 = new PipMotionHelper.AnonymousClass1();
        anonymousClass1.this$0 = pipMotionHelper;
        VarHandle.storeStoreFence();
        pipMotionHelper.mPipTransitionCallback = anonymousClass1;
        pipMotionHelper.mContext = context;
        pipMotionHelper.mPipTaskOrganizer = pipTaskOrganizer;
        pipMotionHelper.mPipBoundsState = pipBoundsState;
        pipMotionHelper.mMenuController = phonePipMenuController;
        pipMotionHelper.mSnapAlgorithm = pipSnapAlgorithm;
        pipMotionHelper.mFloatingContentCoordinator = floatingContentCoordinator;
        pipMotionHelper.mPipPerfHintController = (PipPerfHintController) optional.orElse(null);
        pipTransitionController.mPipTransitionCallbacks.put(anonymousClass1, shellExecutor);
        PipMotionHelper$$ExternalSyntheticLambda3 pipMotionHelper$$ExternalSyntheticLambda3 = new PipMotionHelper$$ExternalSyntheticLambda3();
        pipMotionHelper$$ExternalSyntheticLambda3.f$0 = pipMotionHelper;
        VarHandle.storeStoreFence();
        pipMotionHelper.mResizePipUpdateListener = pipMotionHelper$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        return pipMotionHelper;
    }
}
