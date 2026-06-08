package com.android.systemui.statusbar.dagger;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.wm.shell.shared.ShellTransitions;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesDependenciesModule_ProvideActivityTransitionAnimatorFactory implements Provider {
    public static ActivityTransitionAnimator provideActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions) {
        return new ActivityTransitionAnimator(executor, shellTransitions);
    }
}
