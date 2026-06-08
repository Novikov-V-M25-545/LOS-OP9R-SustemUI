package com.android.systemui.statusbar.dagger;

import android.service.dreams.IDreamManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesDependenciesModule_ProvideDialogTransitionAnimatorFactory implements Provider {
    public static DialogTransitionAnimator provideDialogTransitionAnimator(Executor executor, IDreamManager iDreamManager, KeyguardStateController keyguardStateController, Lazy lazy, InteractionJankMonitor interactionJankMonitor) {
        CentralSurfacesDependenciesModule$1 centralSurfacesDependenciesModule$1 = new CentralSurfacesDependenciesModule$1();
        centralSurfacesDependenciesModule$1.val$dreamManager = iDreamManager;
        centralSurfacesDependenciesModule$1.val$keyguardStateController = keyguardStateController;
        centralSurfacesDependenciesModule$1.val$alternateBouncerInteractor = lazy;
        VarHandle.storeStoreFence();
        TransitionAnimator transitionAnimator = new TransitionAnimator(executor, DialogTransitionAnimator.TIMINGS, DialogTransitionAnimator.INTERPOLATORS, null, 56);
        DialogTransitionAnimator dialogTransitionAnimator = new DialogTransitionAnimator();
        dialogTransitionAnimator.callback = centralSurfacesDependenciesModule$1;
        dialogTransitionAnimator.interactionJankMonitor = interactionJankMonitor;
        dialogTransitionAnimator.transitionAnimator = transitionAnimator;
        dialogTransitionAnimator.openedDialogs = new HashSet();
        VarHandle.storeStoreFence();
        return dialogTransitionAnimator;
    }
}
